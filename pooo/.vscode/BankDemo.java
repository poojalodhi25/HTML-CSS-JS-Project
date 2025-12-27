class BankAccount {
    double balance;
    
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}

class SavingsAccount extends BankAccount {
    void calculateInterest() {
        double interest = balance * 0.04; // 4% interest
        System.out.println("Interest: " + interest);
    }
}

class CurrentAccount extends BankAccount {
    void calculateOverdraft() {
        double overdraft = balance * 0.02; // 2% overdraft
        System.out.println("Overdraft fee: " + overdraft);
    }
}

public class BankDemo {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount();
        savings.deposit(5000);
        savings.calculateInterest();
        
        CurrentAccount current = new CurrentAccount();
        current.deposit(1000);
        current.calculateOverdraft();
    }
}
//Concept | Where it is used | What it shows
//Inheritance | SavingsAccount extends BankAccountCurrentAccount extends BankAccount | Child classes are inheriting all methods from the parent class.
//Reusability | savings.deposit(5000)current.deposit(1000) | Same deposit() method is used by different account types without rewriting it.
//Specialization | calculateInterest() in SavingsAccountcalculateOverdraft() in CurrentAccount | Child classes add their own features along with inherited features.
//Why Reusability in Inheritance is Important:
//Avoids Redundancy: You don't have to write the same code again and again in different classes.

//Maintains Consistency: If a common method is updated in the parent class, all child classes automatically get the updated functionality.

//Improves Maintainability: Changes are easier to implement because they are centralized in the parent class.
//Feature | Java Support
//Multiple Inheritance (classes) | ❌ Not supported
//Multiple Interfaces | ✅ Supported
//Reason for No Multiple Classes | To avoid ambiguity and diamond problem
//Inheritance Type | Supported in Java | Notes
Single Inheritance | ✅ Yes | One class inherits another
Multilevel Inheritance | ✅ Yes | Inheritance in chain
Hierarchical Inheritance | ✅ Yes | One parent, many children
Multiple Inheritance (class) | ❌ No | Not allowed with classes (ambiguity)
Multiple Inheritance (interface) | ✅ Yes | Allowed using interfaces (no ambiguity)//
interface A {
    void methodA();
}

interface B {
    void methodB();
}

class C implements A, B {
    public void methodA() {
        System.out.println("Method A");
    }

    public void methodB() {
        System.out.println("Method B");
    }
}
