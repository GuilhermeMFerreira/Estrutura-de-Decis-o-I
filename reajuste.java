void main() {

            IO.print("Por favor, informe o sálario:");
            double salario = Double.parseDouble(IO.readln());


            double percentual;

            if (salario <= 1000){
                percentual = 20.0;
            }
            else if (salario <= 1700) {
                percentual = 15.0;

            } else if (salario <= 2300) {
                percentual = 10.0;

            }
            else {
                percentual = 5.0;
            }

            double resajuste = salario * (percentual/100.0);
            double salario_com_reajuste = salario + resajuste;

            IO.println("Salario antes do reajuste: "+ salario);
            IO.println("Percentual aplicado: " + percentual);
            IO.println("Reajuste: "+ resajuste);
            IO.println("Sálario com reajuste: "+ salario_com_reajuste);

    }
