//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Car Toyota_Camry = new Car("Toyota", "Camry", "707DDD04", 2026, "Sedan", 21_000_000);

        Toyota_Camry.setActive(false);

        System.out.println(Toyota_Camry.isActive());

        System.out.println(Toyota_Camry.toString());

    }
}