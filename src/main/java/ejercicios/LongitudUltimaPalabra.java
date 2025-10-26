package ejercicios;

public class LongitudUltimaPalabra {
    public static void main(String[] args) {
        System.out.println(lengthOfLastWord2("Hola mundo"));
    }
    public static int lengthOfLastWord(String s) {
        String[] palabras = s.trim().split("\\s+");
        return palabras[palabras.length-1].length();
    }

    public static int lengthOfLastWord2(String s) {
        s = s.trim();
        String a = s.substring(s.lastIndexOf(" ")+1);
        return a.length();
    }
}