void main() {

            System.out.print("Informe o seu salario: ");
            double salario = Double.parseDouble(IO.readln());

            double valor_inss;
            double valor_irrf;

            if (salario < 1621){
                valor_inss = salario * (7.5/100);
            }

            else if (salario < 2902.84) {
                valor_inss = salario * (9.0/100);

            } else if (salario < 4354.27) {
                valor_inss = salario * (12.0/100);

            }
            else {
                valor_inss = salario * (14.0/100);
            }

            double base_irrf = salario - valor_inss;

            if (base_irrf < 2428){
                valor_irrf = 0;
            } else if (base_irrf < 2826.65) {

                valor_irrf = base_irrf * (7.5/100) - 182.16;

            } else if (base_irrf < 3751.05) {
                valor_irrf = base_irrf * (15.0/100) - 394.16;

            } else if (base_irrf < 4664.68) {
                valor_irrf = base_irrf * (22.5/100) - 675.49;

            }

            else {
                valor_irrf = base_irrf * (27.5/100) - 908.73;
            }

            IO.println("O seu INNS é : " + valor_inss);
            IO.println("O seu IRRF é : " + valor_irrf);

        }

