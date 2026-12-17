
package week4;

// Student class
class Student {

    // Private variables (Data Hiding)
    private int sid;
    private String sname;

    // Getter method to access sid
    public int getSid() {
        return sid;
    }

    // Setter method to modify sid
    public void setSid(int sid) {
        this.sid = sid;
    }

    // Getter method to access sname
    public String getSname() {
        return sname;
    }

    // Setter method to modify sname
    public void setSname(String sname) {
        this.sname = sname;
    }
}

// Main class
public class EncapsulationEx {

    public static void main(String[] args) {

        // Creating Student class object
        Student obj = new Student();

        // Setting values using setter methods
        obj.setSid(101);
        obj.setSname("Rahul");

        // Accessing values using getter methods
        System.out.println(obj.getSid());
        System.out.println(obj.getSname());

        // Direct access is not possible because variables are private
        // System.out.println(obj.sid); // Compilation Error
    }
}

/*
    ENCAPSULATION:

    1. Binding data (variables) and methods together
       into a single unit (class).

    2. It is used to achieve Data Hiding.

    3. Declare variables as private.

    4. Access private variables through public methods.

    5. Getter methods are used to read/access data.

    6. Setter methods are used to modify/update data.

    ADVANTAGES:

    1. Data Security
    2. Data Hiding
    3. Controlled Access
    4. Validation can be performed before modifying data

    NOTE:
    Private variables cannot be accessed directly
    outside their class.
*/
