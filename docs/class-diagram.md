# Class Diagram — Cafe POS OOP

> Sinkron dengan scaffold `src/com/cafepos/` (hasil audit Blueprint v1.0).
> Perbaikan utama: `Order.calculateTotal(long, double)` bebas dari *cyclic dependency* ke `DiscountRule`.

```mermaid
classDiagram
    %% === ENUMS ===
    class DrinkSize {
        <<enumeration>>
        REGULAR
        LARGE
        -long extraPrice
        +getExtraPrice() long
    }
    class Temperature {
        <<enumeration>>
        HOT
        ICED
    }
    class UserRole {
        <<enumeration>>
        CASHIER
        MANAGER
    }
    class OrderStatus {
        <<enumeration>>
        DRAFT
        PAID
        PREPARING
        COMPLETED
        CANCELLED
    }

    %% === EXCEPTIONS ===
    class CafePosException
    class InsufficientStockException
    class PaymentFailedException
    class UnauthorizedAccessException
    CafePosException <|-- InsufficientStockException
    CafePosException <|-- PaymentFailedException
    CafePosException <|-- UnauthorizedAccessException

    %% === MENU DOMAIN ===
    class MenuItem {
        <<abstract>>
        -String id
        -String name
        -long basePrice
        -int stock
        -boolean active
        +calculateFinalPrice()* long
        +reduceStock(int qty) void
        +restock(int qty) void
        +isAvailable(int qty) boolean
        +copy()* MenuItem
    }
    class DrinkItem {
        -DrinkSize size
        -Temperature temperature
        -String sugarLevel
        -List~AddOn~ addOns
        +calculateFinalPrice() long
        +addAddOn(AddOn addOn) void
        +copy() MenuItem
    }
    class FoodItem {
        -boolean heated
        -String servingNote
        +calculateFinalPrice() long
        +copy() MenuItem
    }
    class AddOn {
        -String id
        -String name
        -long extraPrice
    }
    MenuItem <|-- DrinkItem
    MenuItem <|-- FoodItem
    DrinkItem --> DrinkSize
    DrinkItem --> Temperature
    DrinkItem o-- AddOn

    %% === ORDER DOMAIN ===
    class Order {
        -String orderId
        -LocalDateTime createdAt
        -String cashierId
        -OrderStatus status
        -List~OrderItem~ items
        -long subtotal
        -String discountRuleName
        -long discountAmount
        -double taxRate
        -long taxAmount
        -long totalAmount
        +addItem(MenuItem item) void
        +addItem(MenuItem item, int qty) void
        +addItem(MenuItem item, int qty, String notes) void
        +getSubtotal() long
        +calculateTotal(long discountAmount, double taxRate) long
    }
    class OrderItem {
        -MenuItem menuItem
        -String itemNameSnapshot
        -long unitPriceSnapshot
        -String customizationSummary
        -int quantity
        -String notes
        +getLineTotal() long
    }
    Order *-- OrderItem
    Order --> OrderStatus
    OrderItem --> MenuItem

    %% === USER DOMAIN ===
    class User {
        <<abstract>>
        -String id
        -String name
        -String username
        -String passwordHash
        -UserRole role
        +canManageMenu()* boolean
        +canViewReports()* boolean
    }
    class Cashier {
        +canManageMenu() boolean
        +canViewReports() boolean
    }
    class Manager {
        +canManageMenu() boolean
        +canViewReports() boolean
    }
    User <|-- Cashier
    User <|-- Manager
    User --> UserRole

    %% === PAYMENT STRATEGY ===
    class PaymentMethod {
        <<interface>>
        +processPayment(long amountDue) PaymentResult
        +getMethodName() String
    }
    class PaymentResult {
        -boolean success
        -String methodName
        -long amountDue
        -long amountPaid
        -long changeAmount
        -String referenceCode
        -String message
    }
    class CashPayment {
        -long cashReceived
    }
    class QrisPayment
    class DebitCardPayment {
        -String lastFourDigits
    }
    PaymentMethod <|.. CashPayment
    PaymentMethod <|.. QrisPayment
    PaymentMethod <|.. DebitCardPayment
    PaymentMethod ..> PaymentResult

    %% === DISCOUNT STRATEGY ===
    class DiscountRule {
        <<interface>>
        +calculateDiscount(Order order) long
        +getRuleName() String
    }
    class NoDiscount
    class PercentageDiscount {
        -String name
        -double percentage
    }
    class FixedAmountDiscount {
        -String name
        -long amount
    }
    DiscountRule <|.. NoDiscount
    DiscountRule <|.. PercentageDiscount
    DiscountRule <|.. FixedAmountDiscount
    DiscountRule ..> Order

    %% === REPOSITORY ===
    class MenuRepository {
        <<interface>>
    }
    class OrderRepository {
        <<interface>>
    }
    class UserRepository {
        <<interface>>
    }
    class InMemoryMenuRepository
    class InMemoryOrderRepository
    class InMemoryUserRepository
    class FileStorageHelper
    MenuRepository <|.. InMemoryMenuRepository
    OrderRepository <|.. InMemoryOrderRepository
    UserRepository <|.. InMemoryUserRepository
    InMemoryMenuRepository --> FileStorageHelper
    InMemoryOrderRepository --> FileStorageHelper
    InMemoryUserRepository --> FileStorageHelper

    %% === SERVICES ===
    class AuthService
    class MenuService
    class OrderService
    class ReceiptService
    class ReportService
    AuthService --> UserRepository
    MenuService --> MenuRepository
    MenuService --> AuthService
    OrderService --> MenuRepository
    OrderService --> OrderRepository
    OrderService --> ReceiptService
    OrderService ..> DiscountRule
    OrderService ..> PaymentMethod
    ReportService --> OrderRepository
    ReportService --> AuthService

    %% === UI LAYER ===
    class LoginView
    class CashierView
    class ManagerView
    class InputHelper
    LoginView --> AuthService
    CashierView --> MenuService
    CashierView --> OrderService
    CashierView --> ReceiptService
    ManagerView --> MenuService
    ManagerView --> ReportService
    LoginView ..> InputHelper
    CashierView ..> InputHelper
    ManagerView ..> InputHelper
```

## Arah Dependensi Layer
- `ui/` → `service/` (+ `model/`, `payment/`, `discount/`, `exception/`) — **dilarang** mengakses `repository/` langsung.
- `service/` → `model/`, `payment/`, `discount/`, `repository/`, `exception/`.
- `model/` → **bebas** dari dependensi ke `ui/`, `service/`, `repository/`, maupun `discount/`.
- `discount/` → `model/order/Order` (satu arah; tidak ada siklus balik).
