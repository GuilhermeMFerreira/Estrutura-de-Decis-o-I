void main() {

            double[] valores = new double[4];
            for (int i = 0; i < 4; i++) {
            IO.print("informe a nota do bimestre " + (i + 1) + ":");
                valores[i] = Double.parseDouble(IO.readln());
            }

            double nota1 = valores[0];
            double nota2 = valores[1];
            double nota3 = valores[2];
            double nota4 = valores[3];

            double media = (nota1 + nota2 + nota3 + nota4) / 4;
            String conceito;
            String situacao;

            if (media >= 9 && media <= 10) {
                conceito = "A";
                situacao = "Aprovado";
            } else if (media >= 7.5 && media <= 8.9) {
                conceito = "B";
                situacao = "Aprovado";

            } else if (media >= 6.0 && media <= 7.4) {
                conceito = "C";
                situacao = "Aprovado";

            }
            else if (media >= 4.0 && media <= 5.9) {
                conceito = "D";
                situacao = "Reprovado";
            }
            else  {
                conceito = "E";
                situacao = "Reprovado";
            }

            IO.println("As notas foram: " + nota1 + ", " + nota2 + ", " + nota3 + ", " + nota4);
            IO.println("Média final: " + media);
            IO.println("Conceito: " + conceito);
            IO.println("Situação: " + situacao);
        }

