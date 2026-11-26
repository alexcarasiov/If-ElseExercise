//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    int temperature = 31;

    if (temperature >= 30) {
        System.out.println("Heiß");
    } else if (temperature >= 20) {
        System.out.println("Warm");
    } else  if (temperature >= 10) {
        System.out.println("Kühl");
    } else {
        System.out.println("Kalt");
    }

    int number = 224;
    String parity = number % 2 == 0 ? "Gerade" : "Ungerade";
    System.out.println(parity);
//-------------------------------------------------------------------------------

//    Scanner inputObj = new Scanner(System.in);
//
//    System.out.println("Geben Sie Ihre Name ein: ");
//    String name = inputObj.nextLine();
//
//    if (name.isBlank() || name.isEmpty()) {
//        System.out.println("Ungültiger Name");
//    } else {
//        System.out.println("Hello " + name);
//    }
//
//    inputObj.close();
//-------------------------------------------------------------------------------

    double a = 0.12 + 0.2;
    double b = 0.3;

    final double EPSILON = 1e-9; // 0.000000001

    if (Math.abs(a - b) < EPSILON) {
        System.out.println("Fast 0.3");
    } else {
        System.out.println("Nicht gleich 0.3");
    }
//-------------------------------------------------------------------------------

    Scanner inputObj1 = new Scanner(System.in);

    System.out.println("Geben Sie Ihre Name ein: ");
    String userName = inputObj1.nextLine();

    if (userName == null || userName.isBlank()) {
        inputObj1.close();
        System.exit(1);
    }

    System.out.println("Geben Sie Ihre Alter ein: ");
    int userAge = Integer.parseInt(inputObj1.nextLine());

    if (userAge < 18) {
        System.exit(1);
        inputObj1.close();
    }

    System.out.println("Registrierung erfolgreich");
    inputObj1.close();

}
