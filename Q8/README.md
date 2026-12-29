# Q8 – Introduce Abstraction and Interfaces (4 marks)

Patient is abstract because a generic patient should not be instantiated; a concrete category is required. It stores shared state and declares `calculatePriority()`.

- `Notifiable` defines the notification contract; Patient implements it.
- `Payable` defines the bill calculation contract; Bill implements it.
- A class can implement multiple interfaces, allowing independent capabilities without multiple class inheritance.
- `Notifiable.notificationChannel()` is a default method providing reusable behaviour.
- `Payable.isValidAmount(...)` is a static utility called through the interface name.

The executable implementations are in `../src/model/Models.java`.
