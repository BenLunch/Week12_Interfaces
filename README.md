Lab 9 - Interfaces
In this Lab we are introducing 2 interfaces the most prominent being Printable and the optional being Identifiable.
Interfaces are used for a commonality between classes say how both book and invoice both have a displayText feature so
they can both implement our interface Printable which is good because book is a subclass of product but invoice wouldn't
be a subclass of product so this way classes can implement our interface rather than having to be a subclass of product.
It also offers a contract making sure that your class contains the intended feature and throwing an error if you have a
class implementing an interface without its subsequent method.

Questions:
1. What is the difference between extends and implements?
2. Why is Invoice not a subclass of Product? Why can both Book and Invoice implement Printable?
3. Why does Java reject first.calculatePrice() when first is declared as Printable?
4. How does the loop in DisplayService select the correct method for each object?
5. What error did you observe when you removed the interface method from Invoice, and why?
6. Why could you add Customer without modifying DisplayService?

Answers:
1. Extend is used to create inheritance. It allows a subclass to inherit the methods and variable provided by the 
superclass. A class can only extend one superclass. Implements makes it so that a class uses the interface methods
of the interface it is implementing. A class can implement one or more interfaces and the class must use the methods
implemented from the interface. Extend creates and is-a relationship while implements defines a contract that the class 
must follow.
2. Invoice is not a subclass of Product simply because invoice is not a product so it wouldn't make sense. Both book
and invoice implement Printable because they both need to display text. Whether that be book info or invoice info.
3. The declared type of first is Printable. Printable does not contain a calculatePrice method. The compiler checks
method availability using the declared reference type.
4. Although the reference type is printable, at runtime the JVM resolves the getDisplay of the specific class meaning it
will utilise the getDisplayText method that the class overrides the original with printing the correct info and format.
5. The error we get from removing the inter face method from invoice was "Invoice is not abstract and does not override 
abstract method getDisplayText()". The interface is a contract enforced at compile time. A concrete class cannot claim 
to implement Printable without providing the method (or inheriting a suitable implementation).
6. Since customer contains a getDisplayText() method we implement printable and so when the enhanced for loop runs
the reference type is printable but during the runtime the JVM checks the actual class and then uses that classes 
overridden getDisplayDetails to print the correct information

Final Main print out: 
![img_1.png](img_1.png)