package stackHandler.handler;

import pilas.StackLinked;

public class SymbolValidator {

    // Este metodo revisa si la expresion esta balanceada
    public boolean isBalanced(String expression) {
        // 1. Creamos una pila de Caracteres usando TU libreria
        StackLinked<Character> stack = new StackLinked<>();

        // 2. Recorremos la frase letra por letra
        for (char c : expression.toCharArray()) {
            
            // Si es apertura, lo guardamos
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } 
            // Si es cierre, verificamos
            else if (c == ')' || c == ']' || c == '}') {
                
                // Si la pila esta vacia y queremos cerrar, es error: e.g. "())"
                if (stack.isEmpty()) {
                    return false;
                }

                // Sacamos el ultimo abierto
                char lastOpen = stack.pop();

                // Verificamos si coinciden (pareja perfecta)
                if (!isPair(lastOpen, c)) {
                    return false;
                }
            }
        }

        // 3. Al final, la pila debe estar vacia. Si queda algo, falto cerrar.
        return stack.isEmpty();
    }

    // Ayudante para ver si hacen pareja
    private boolean isPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }
}