# dcit201-assignment1-java-22471465
My dcit201 assignment 1 repo


Name: Wayo Seini Mbiganso Munkaila  
ID: 22471465
Link: https://github.com/mmwayo17/dcit201-assignment1-java-22471465

HOW TO RUN EACH QUESTION
1) If using vs code enter into the question folder Eg.q1-encapsulation. Click on the file containing the main function and run it using the run java button found at the top right corner. Note you must have the java extention installed.
2) If using intellij, I do not know how to run it I use vs code.
3) Follow this for all questions.

Alternative:
1) You can run each file by first cd into the question directory eg. cd q2-inheritance.
2) You can then compile your main file into a .class file using the command javac <filename>.java and then running it using the command java <filename>.
NOTE: For this to work you must have a java compiler installed on your pc.

COPY OF EACH OUTPUT:
1) Valid Deposit:
Deposit Successfull
________________________________

Invalid Deposit:
Deposit Unsuccessfull
________________________________

Withdrawal With wrong pin: 
false
________________________________

Successful Withdrawal: 
true
________________________________

Withdrawal Larger Than Balance: 
false
________________________________

Withdrawal That Breaks Daily Limit: 
false
________________________________

Pin Change: 
true
________________________________

Invalid Phone Number: 
Phone number must be 10 digits and start with 0.
________________________________

Elizabeth Sey (05***765): GHS 9800.00
James Ohene (02***924): GHS 0.00


2) Vehicle Details And Fares: 
Details: Reg: TR-1234-56 | Capacity12 | Route: Madina
Fare: 21.0
------------------------------

Details: Reg: TA-5694-46 | Capacity4 | Has air condition: true
Fare: 43.2
------------------------------

Details: Reg: TR-1234-56 | Capacity20 | Company: Wayo Buses
Fare: 34.0
------------------------------

Details: Reg: VB-4395-27 | Capacity25 | Company: Greyhound | Wifi Available: true
Fare: 38.0
------------------------------

3) ID: HE-200 | Name: Kofi Someguy | Role: Hourly | Pay: 2000.0
----------------------------------
ID: CE-360 | Name: Issah Tairu | Role: Commission | Pay: 5002.5
----------------------------------
ID: IE-003 | Name: Ama Isagirl | Role: intern | Pay: 1500.0
----------------------------------
Total Payroll: 8502.5
Bonus 1: 150.0
Bonus 2: 300.0

Kofi Someguy: 20
Issah Tairu: 10
Ama Isagirl: Is on a fixed salary



README ANSWERS:
1) The class has no setBalance in order to not buy pass some transactional constraits like being to deposit money or reduce balance without having the pin. It has no getPin() since we want the pin to remain private without anyone being able to access it easily and know the value.
If balance where made public, it would directly accessable and this would enable enable changing the balance whilst buy passing certain constraints put in place for the application to run smoothly.

2) Diagram:
         Vehicle
        /   |   \
    Trotro Taxi IntercityBus 
                    \
                    VipBus

- Error:
Exception in thread "main" java.lang.IncompatibleClassChangeError: class Taxi overrides final method Vehicle.getRegistrationNumber()Ljava/lang/String;
        at java.base/java.lang.ClassLoader.defineClass1(Native Method)
        at java.base/java.lang.ClassLoader.defineClass(Unknown Source)
        at java.base/java.security.SecureClassLoader.defineClass(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(Unknown Source)
        at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(Unknown Source)
        at java.base/java.lang.ClassLoader.loadClass(Unknown Source)
        at VehicleTest.main(VehicleTest.java:4)

There error occured because we tried to override a final method which are constants hence cannot be changed anywhere in the code after they have been defined.


3) - The calculateBonus() methods in Payroll show compile-time polymorphism.
- Overrinding the getRole() method in each of the sub-classes showed runtime polymorphism along with overriding calculatePay() in CommissionEmployee and HourlyEmployee.
- Since each employee ovarrides the getRole() method in Employee with thier respective Role each employee ends up printing the correct role.

AI USAGE:

