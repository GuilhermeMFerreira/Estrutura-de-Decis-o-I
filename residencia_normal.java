void main() {
            IO.print("Informe o consume de água: ");
            double consumo = Double.parseDouble(IO.readln());

            double apagar;

            if (consumo <= 10){
                apagar = 7.59;
            }
            else if (consumo <=20 ) {
                apagar = 1.31 * consumo;

            }
            else if (consumo <=30 ) {
                apagar = 4.64 * consumo;
            }

            else if (consumo <=50 ) {
                apagar = 6.62 * consumo;
            }
            else {
                apagar = 7.31 * consumo;

            }

            //printF para menssagem com formatação
            System.out.printf("Esse é o valor que você tem pagar: R$ %.2f%n", apagar);



        }

