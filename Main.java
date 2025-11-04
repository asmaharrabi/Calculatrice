public class Main {
    public static void main(String[] args) {
        int a = 2;
        int b = 3;

        // Affichage d'un message de bienvenue
        System.out.println("Bienvenue");

        // Appel des méthodes de Operation
        int resultMult = Operation.multiplication(a, b);
        int resultSub = Operation.soustraction(a, b);
        int resultAdd = Operation.addition(a, b);

        // Affichage des résultats
        System.out.println(a + " * " + b + " = " + resultMult);
        System.out.println(a + " - " + b + " = " + resultSub);
        System.out.println(a + " + " + b + " = " + resultAdd);

        // Affichage d'un message de fin
        System.out.println("Au revoir");
    }
}

