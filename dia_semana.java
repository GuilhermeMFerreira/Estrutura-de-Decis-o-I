void main() {

            IO.print("Por favor, informe um número de 1 a 7 que está respectivo aos dias da semana: ");
            int valor = Integer.parseInt(IO.readln());

            String[] dias = {
                    "Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado"
            };

            String situacao;

            if (valor >=1 && valor <=7){
                situacao = dias[valor - 1];

            }
            else {
                situacao = "Um valor invalido";
            }
    IO.println("Você escolheu "+ situacao);
        }

