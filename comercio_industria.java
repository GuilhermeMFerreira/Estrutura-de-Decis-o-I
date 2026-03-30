void main() {
            IO.print("Por favor, informe o valor do consumo: ");
            double consumo = Double.parseDouble(IO.readln());

            double apagar;
            if (consumo <= 10){
                apagar = 44.95;
            } else if (consumo <=20 ) {
                apagar = 8.75 * consumo;

            } else if (consumo <=50 ) {
                apagar = 16.76 * consumo;

            }
            else {
                apagar = 17.46 * consumo;
            }
            System.out.printf("Esse é o valor que você tem pagar: R$ %.2f%n", apagar);
        }

