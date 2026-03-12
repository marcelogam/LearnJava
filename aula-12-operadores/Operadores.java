public class Operadores {
    public static void main(String[] args) {
        //Curto circuito

        boolean verdadeiro = true;
        boolean falso = false;

        boolean resultado1 = falso & verdadeiro; //Quando usamos apenas um & ele verifica tambem o resultado da segunda condicao
        boolean resultado2 = falso && verdadeiro; //Quando usamos 2 & ele nao verfica o resultado da segunda condicao, se a primeira for false ele ja pula pro proximo

        System.out.println(resultado1);
        System.out.println(resultado2);
    }
}
