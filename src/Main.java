public class Main {
    public static void main(String[] args){
    /*Operadores de atribuição "=" e comparação "==".
    Basicamente, o "=" serve para criar as famosas
    variáveis e o "==" serve para comparar a igualdade entre
    2 valores - devolvendo sempre um booleano - true ou false.
    Siga o exemplo Abaixo!

    Começando pela atribuição:
     */

        /*
        var name = "João";
        var age = 12;
        var dream = "Jogador de futebol";
        System.out.println("Uma pessoa chamada " + name +
                " que tem " + age + " anos quer se torna um "
                + dream + " profissional!");
         */

         /*
         Comparação "==". 1 Exemplo de false, um true e um com if,
         else if e else:
         */


        var name = "João";
        var dream = "Jogador de futebol";
        var isEqual = name == dream;
        System.out.println(isEqual);

        var number1 = 12;
        var number2 = 12;
        var numbers = number1 == number2;
        System.out.println(numbers);

        var firstEstate = "São Paulo";
        var secondEstate = "Belo Horizonte";
        int firstNumber = 21;
        double secondNumber = 20.12;

        if (firstEstate != secondEstate){
            System.out.println("São estados diferentes!");
        } else{
            System.out.println("São os mesmos estados!");
        }

        if (firstNumber > secondNumber) {
            System.out.println("o primeiro número é maior que o segundo" +
                    " números!");
        } else if(firstNumber < secondNumber){
        System.out.println("O primeiro número é menor que o " +
                "segundo número!");
        }else{
            System.out.println("Os números são iguais!");
        }
    }
}