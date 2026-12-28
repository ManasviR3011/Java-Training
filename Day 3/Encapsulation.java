
class User {
    private String email;
    private String password;

    User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Setter methods
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Getter methods
    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    void displayCredentials() {
        System.out.println("Email : " + email);
        System.out.println("Password : " + password);
    }
}

public class Encapsulation {
    public static void main(String[] args) {

        User u1 = new User("abc@gmail.com", "abc");

        u1.displayCredentials();

        u1.setEmail("xyz@gmail.com");
        u1.setPassword("xyz");

        System.out.println("Email : " + u1.getEmail());
        System.out.println("Password : " + u1.getPassword());
    }
}


class Encapsulation {
    public static void main(String[] args) {
        User u1 = new User("abc@gmail.com","abc");
        u1.displayCredentials();

        u1.setEmail("xyz@gmail.com");
        u1.setPassword("xyz");

        System.out.println("Email : "+u1.getEmail()+"\nPassword : "+u1.getPassword());

        // we can set value at the time of object initalization 
        // with the help of constructor

        // but if we want to change it further there is a need of
        // special method named as getter and setter

        // getter : for getting the value
        // setter : for setting the value

        // u1.displayCredentials();
    }
}
    

