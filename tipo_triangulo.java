void main(){

        double[] lados = new double[3];

        for (int i = 0; i < 3; i++) {
            IO.print("Informe o lado " + (i + 1) + ": ");
            lados[i] = Double.parseDouble(IO.readln());
        }

        double a = lados[0];
        double b = lados[1];
        double c = lados[2];

        String classificacao;

        if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c) {
                classificacao = "Equilátero";
            } else if (a == b || b == c || a == c) {
                classificacao = "Isósceles";

            } else {
                classificacao = "Escaleno";
            }

            IO.println("Esse triangulo é: " + classificacao);

        }
        else {
            IO.println("Esse triangulo não existi");
        }
    }
