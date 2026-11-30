import java.util.Scanner;

public class InputUtils {

    // Fent la variable estàtica, assegurem que només es fa servir un Scanner
    // i que, a més, tothom fa servir el mateix.
    private static Scanner scan = new Scanner(System.in);

    // La lectura d'un String mai pot donar un error
    public static String readLine() {
        return scan.nextLine();
    }

    // Revisa si el llegit és un nombre enter
    public static int readInt() {
        int resultat;
        // Ho demanarà tantes vegades com calgui fins que s'entri un valor vàlid
        while (!scan.hasNextInt()) {
            scan.next();
            System.out.println("El valor ha de ser numèric, torna a intentar-ho.\n");
        }
        resultat = scan.nextInt();
        scan.nextLine();
        return resultat;
    }

    // Revisa si el llegit és un nombre enter i està comprès dins d'un rang.
    public static int readInt(int valorMinim, int valorMaxim) {
        int resultat;
        do {
            resultat = readInt();
            if (resultat < valorMinim || resultat > valorMaxim)
                System.out.println("El valor introduït és fora de rang, torna a intentar-ho.\n");
        } while (resultat < valorMinim || resultat > valorMaxim);

        return resultat;
    }

    public static double readReal() {
        double resultat;
        // Ho demanarà tantes vegades com calgui fins que s'entri un valor vàlid
        while (!scan.hasNextDouble()) {
            scan.next();
            System.out.println("El valor ha de ser numèric, torna a intentar-ho.\n");
        }
        resultat = scan.nextDouble();
        scan.nextLine();
        return resultat;
    }

    // Revisa si el llegit és un nombre enter i està comprès dins d'un rang.
    public static double readReal(double valorMinim, double valorMaxim) {
        //
        double resultat;
        do {
            resultat = readReal();
            if (resultat < valorMinim || resultat > valorMaxim)
                System.out.println("El valor introduït és fora de rang, torna a intentar-ho.\n");
        } while (resultat < valorMinim || resultat > valorMaxim);

        return resultat;

    }

    // Cal definir un mètode per tancar l'Scanner
    public static void close() {
        scan.close();
    }
}
