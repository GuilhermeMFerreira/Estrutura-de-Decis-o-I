void main(){

IO.print("Informe a sua altura: ");
    double altura = Double.parseDouble(IO.readln());

    IO.print("Informe o seu peso: ");
    double peso = Double.parseDouble(IO.readln());

    double imc = peso / (altura*altura);

    String classificacao;
    if (imc < 16) classificacao = "Magreza grave";
    else if (imc < 17) classificacao = "Magreza moderada";
    else if (imc < 18.5) classificacao = "Magreza leve";
    else if (imc < 25) classificacao = "Saudável";
    else if (imc < 30) classificacao = "Sobrepeso";
    else if (imc < 35) classificacao = "Obesididade grau I";
    else if (imc < 40) classificacao = "Obesidade grau II (severa)";
    else classificacao = "Obesidade grau III (mórbida)";


    IO.print("imc: "+ imc);
    IO.print("classificacao = " + classificacao);

  }