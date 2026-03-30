void main() {

            double[] valores = new double[2];
            for (int i = 0; i < 2; i++){
                IO.print("Informe o valor " + (i + 1) + ":");
                valores[i] = Double.parseDouble(IO.readln());
            }

            double num1 = valores[0];
            double num2 = valores[1];


            IO.println("""
Escolha uma operação:

1 - Adição
2 - Subtração
3 - Multiplicação
4 - Divisão
5 - Potência
6 - Raiz quadrada
 """);

            int opcao = Integer.parseInt(IO.readln());
            double numero_calculado = 0;

            if (opcao == 1){
                numero_calculado = num1 + num2;
            }
            else if (opcao == 2) {
                numero_calculado = num1 - num2;

            }
            else if (opcao == 3) {
                numero_calculado = num1 * num2;
            }
            else if (opcao == 4) {
                numero_calculado = num1 / num2;
            }
            else if (opcao == 5) {
                numero_calculado = Math.pow(num1,num2);
            }
            else if (opcao == 6) {
                numero_calculado = Math.pow(num1, 1.0 / num2); // num1^1/num2
            }
            else {

                IO.println("Número Inválido ou Não Existente");
            }

            IO.println("Resultado: " + numero_calculado);

}