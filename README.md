# dcit201-assignment1-java-22475184

# DCIT 201 Assignment 1 — OOP in Java

- **Name:** Erica
- **Student ID:** 22475184
- **Repository:** https://github.com/AtiemoErica/dcit201-assignment1-java-22475184

## How to Run
Run inside each question folder using OpenJDK 21 (no `package` statements):
```cmd
"C:\Users\Admin\.jdks\openjdk-21.0.2\bin\javac.exe" *.java
"C:\Users\Admin\.jdks\openjdk-21.0.2\bin\java.exe" <TestClass>


q1-encapsulation → WalletTest

q2-inheritance → VehicleTest

q3-polymorphism → PayrollTest

q4-abstraction → NotificationTest

Outputs
Q1
Valid deposit: true
Invalid deposit (-50): false
Invalid deposit (0): false
Wrong PIN withdraw: false
Valid withdraw (500): true
Transfer (1000): true
Over-balance withdraw: false
Daily limit breach withdraw (4000): false
Change PIN (valid): true
Withdraw with new PIN (200): true
Caught invalid phone: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 4300.00
Kwame Boateng (020****543): GHS 1000.00
Wallet 1 tx count: 4
Wallet 2 tx count: 1

Q2
Reg: GW-1001-24 | Capacity: 5 | 20 km Fare: GHS 40.00
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20 km Fare: GHS 21.00
Reg: GT-4410-24 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 45.60
Reg: GC-8820-24 | Capacity: 49 | Company: STC | 20 km Fare: GHS 55.00
Reg: GV-9001-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km Fare: GHS 97.50

Q3
STF-001 | Ama Mensah | Role: Salaried | Pay: GHS 4500.00
STF-002 | Kofi Boateng | Role: Hourly | Pay: GHS 4562.50
STF-003 | Efua Osei | Role: Commission | Pay: GHS 3200.00
INT-004 | Yaw Owusu | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 13462.50
Default Bonus (10%) for Ama Mensah: GHS 450.00
Custom Bonus (15%) for Ama Mensah: GHS 675.00

Ama Mensah is on a fixed amount.
Kofi Boateng worked 175.0 hours.
Efua Osei sold GHS 15000.00 in sales.
Yaw Owusu is on a fixed amount.

Q4
[SMS] Sent to 0241234567 | Msg: "Lab starts at 9:00 AM." | Cost: GHS 0.05
[SMS] Sent to 0559876543 | Msg: "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.10
[Email] Sent to erica@ug.edu.gh | Msg: "Timetable update attached." | Cost: GHS 0.00
[Push] Sent to tok_98a7b6c5d4e3 | Msg: "New announcement posted." | Cost: GHS 0.00
[Email] Failed to send to 'invalid-email': invalid recipient.

Total Cost: GHS 0.15

SMS scheduled for 2026-12-28 08:00 to 0241234567
SMS scheduled for 2026-12-28 08:00 to 0559876543
Email scheduled for 2026-12-28 08:00 to erica@ug.edu.gh

Answers:
Q1 (Encapsulation): No setBalance() or getPin() ensures balance changes are validated (deposit, withdraw, transfer) and PINs stay private. If balance were public, external code could set negative amounts or bypass PIN checks, daily limits, and transaction counts.

Q2 (Inheritance):
Vehicle
 ├── Trotro
 ├── Taxi
 └── IntercityBus
      └── VipBus

Overriding getRegistrationNumber() in Taxi fails to compile: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle; overridden method is final. Marking it final protects the vehicle's registration number from being altered by subclasses.

Q3 (Polymorphism): Payroll.calculateBonus overloading shows compile-time polymorphism. Overriding calculatePay(), getRole(), and toString() shows run-time polymorphism. Employee[] prints each employee's correct role because Java uses dynamic dispatch to call the actual subclass's method at run time.

Q4 (Abstraction): Calling new Notification(...) fails to compile: Notification is abstract; cannot be instantiated. Notification is an abstract class because it holds shared fields (recipient, message) and a concrete final send() method. Schedulable is an interface because scheduling is an optional capability (PushNotification does not implement it).

AI Usage Statement
An AI tool was used to help troubleshoot Windows/OpenJDK paths, diagnose filename/compiler errors, guide Git commands.

