package Abstract.bank;

public class Client extends Person {
    private String bank;

    Client(String name, String bank) {
        super(name);
        this.bank = bank;
    }

    public void display() {
        System.out.println("Name of Client: " + super.getName() + "\nBank of name: " + bank);
    }
}
