# DCIT 201 Assignment 1

Name: Ativor Godsway Kwabla

Student ID: 22467813

Repository link: https://github.com/Ativor-Godsway/dcit201-assignment1-java-22467813

## How to run

You need Java 16 or above. Open the folder of the question in the terminal and compile with javac \*.java

Then run the test file for that question:

Q1: java WalletTest

Q2: java VehicleTest

Q3: java PayrollTest

Q4: java NotificationTest

## Question 1

Output:

```
Deposits:
Ama deposits 8000 (expect true): true
Ama deposits -50 (expect false): false
Ama deposits 0 (expect false): false
Withdrawals:
Wrong PIN (expect false): false
Amount of 0 (expect false): false
Withdraw 1000 (expect true): true
More than balance (expect false): false
Transfers:
Ama sends Kofi 1500 (expect true): true
Null receiver (expect false): false
Same wallet (expect false): false
Daily limit:
Withdraw 3000 (expect false): false
Transfer 3000 (expect false): false
Withdraw 2500, exactly at limit (expect true): true
PIN change:
Wrong old PIN (expect false): false
New PIN too short (expect false): false
Correct change (expect true): true
Withdraw with old PIN (expect false): false
Withdraw with new PIN (expect true): true
Invalid wallets:
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Final wallets:
Ama Mensah (024****567): GHS 3000.00 | Transactions: 4
Kofi Boateng (020****543): GHS 1300.00 | Transactions: 2
```

I did not add setBalance() because then anybody could change the balance without going through the checks. I did not add getPin() because the PIN is a secret and only the wallet has to check it. If balance was public, another class could just set it to any amount, even a negative one, without a PIN.

## Question 2

Output:

```
Fares for a 20.0 km trip
Reg: GR-1234-24 | Capacity: 15
   Fare: GHS 35.00
Reg: GT-4521-22 | Capacity: 15 | Route: Madina - Circle
   Fare: GHS 19.00
Reg: GE-7788-23 | Capacity: 4 | A/C: Yes
   Fare: GHS 54.00
Reg: AS-3010-21 | Capacity: 50 | Company: STC
   Fare: GHS 70.00
Reg: GN-9009-24 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
   Fare: GHS 135.00
Taxi without A/C:
Reg: GW-1122-20 | Capacity: 4 | A/C: No
   Fare: GHS 45.00
Inherited getters:
GN-5005-24, 32 seats, VIP Jeoun
```

Class hierarchy:

```
Vehicle
    Trotro
    Taxi
    IntercityBus
        VipBus
```

Error when I try to override getRegistrationNumber() in Taxi:

```
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

This happens because the method is final in Vehicle. A subclass can use a final method but it cannot override it.

## Question 3

Output:

```
Staff:
S001 | Abena Owusu | Salaried | GHS 4500.00
S002 | Kwame Asante | Hourly | GHS 3500.00
S003 | Efua Addo | Commission | GHS 3500.00
S004 | Yaw Darko | Intern | GHS 1200.00
Total payroll:
GHS 12700.00
Bonus for Abena Owusu:
Default 10%: GHS 450.00
With 15%: GHS 675.00
Descriptions:
Abena Owusu is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Addo sold goods worth GHS 30000.00
Yaw Darko is on a fixed amount
Hourly worker with no overtime:
S005 | Kojo Mensah | Hourly | GHS 3200.00
```

The compile-time polymorphism is in the two calculateBonus() methods. They have the same name but different parameters, so the compiler knows which one to use.

The run-time polymorphism is in calculatePay() and getRole(). The subclasses override them and Java chooses the right one when the program is running.

Each employee prints the correct role because Java checks the actual object and not the type of the array. The array is Employee[], but the object inside can be an Intern, so the getRole() in Intern is the one that runs.

## Question 4

Output:

```
Long SMS has 209 characters
Sending:
[SMS] To: 0241234567 | Lab starts at 10am | Cost: GHS 0.05
[SMS] To: 0209876543 | Dear student, the DCIT 201 lab... | Cost: GHS 0.10
[Email] To: ama@st.ug.edu.gh | Your assignment has been recei... | Cost: GHS 0.00
[Push] To: tok_abc12345 | New grade posted | Cost: GHS 0.00
FAILED: invalid SMS recipient: 12345
FAILED: invalid Email recipient: ama-at-gmail.com
FAILED: invalid Push recipient: tok_123
Total cost: GHS 0.15
Scheduling:
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

Error when I try new Notification(...) in main:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

This happens because Notification is abstract. Some of its methods have no body, so Java does not allow us to create an object from it.

Notification is an abstract class because all the notifications share the same fields and the same send() method. Schedulable is an interface because it only says that a class can be scheduled. SMS and email can be scheduled but push cannot, so only those two implement it.

## AI use

Yes. I used Claude to understand some concepts and also to debug my code when I get stuck. Everything else was done by me.
