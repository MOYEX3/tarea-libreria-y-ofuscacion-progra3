package stackHandler.handler;

public class Main {
    
    public static void main(String[] args) {
        SymbolValidator validator = new SymbolValidator();

        // CASOS DE PRUEBA DEL EXAMEN
        String caso1 = "(a+b) * (c-d)";     // Deberia ser CORRECTO
        String caso2 = "([)]";              // Deberia ser INCORRECTO
        String caso3 = "{ [ a * ( b + c ) ] }"; // Deberia ser CORRECTO
        String caso4 = "((a+b)";            // Deberia ser INCORRECTO

        System.out.println("--- INICIO DE PRUEBAS DE VALIDACION ---");

        System.out.println("Analizando: " + caso1);
        System.out.println("Resultado: " + (validator.isBalanced(caso1) ? "CORRECTO" : "INCORRECTO"));
        System.out.println("-------------------------");

        System.out.println("Analizando: " + caso2);
        System.out.println("Resultado: " + (validator.isBalanced(caso2) ? "CORRECTO" : "INCORRECTO"));
        System.out.println("-------------------------");

        System.out.println("Analizando: " + caso3);
        System.out.println("Resultado: " + (validator.isBalanced(caso3) ? "CORRECTO" : "INCORRECTO"));
        System.out.println("-------------------------");

        System.out.println("Analizando: " + caso4);
        System.out.println("Resultado: " + (validator.isBalanced(caso4) ? "CORRECTO" : "INCORRECTO"));
        
        System.out.println("--- FIN DE PRUEBAS ---");
    }
}