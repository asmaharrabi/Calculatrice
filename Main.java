public class Main {
    public static void main(String[] args) {
        int a = 5;

        // Test 1 : b différent de 0
        int b1 = 3;
        System.out.println("Bienvenue");
        double resultDiv1 = Operation.division(a, b1);
        System.out.println(a + " / " + b1 + " = " + resultDiv1);

        // Test 2 : b = 0 pour vérifier la protection
        int b2 = 0;
        double resultDiv2 = Operation.division(a, b2);
        System.out.println(a + " / " + b2 + " = " + resultDiv2);

        System.out.println("Au revoir");
        System.out.println("Bonsoir");  // ← ajouté
    }
}

