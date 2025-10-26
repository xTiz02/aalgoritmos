package ejercicios;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ParentesisValidos {
    public static void main(String[] args) {
        String cadena = "(){}{}{}";
        System.out.println(validar(cadena));
        Stack<Character> pila = new Stack<>();
        pila.push('a');
        pila.push('b');
        pila.push('c');
    }


    public static boolean validar(String cadena){
        if(cadena.length()%2!=0){
            return false;
        }
        Stack<Character> pila = new Stack<>();
        Map<Character,Character> map = new HashMap<>();
        map.put('(',')');
        map.put('{','}');
        map.put('[',']');

        if(!map.containsKey(cadena.charAt(0))){
            return false;
        }

        for(char a: cadena.toCharArray()){
            if(map.containsKey(a)){
                pila.push(a);
                continue;
            }
            if (pila.isEmpty()){
                return false;
            }
            if(map.get(pila.lastElement()) != a){
                return false;
            }
            pila.pop();
        }
        return pila.isEmpty();
    }
}