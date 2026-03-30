void main(){

        for (int i = 1; i <= 3; i++){
            IO.println(i + " - Opção " + i);

        }
        IO.println("4 - Sair");
        IO.print("Digite uma opção:");
        int opcao = Integer.parseInt(IO.readln());

        String condicao;

        if (opcao == 1) {
            condicao = "a opção 1";
        }
        else if (opcao == 2 ) {
            condicao = "a opção 2";
        }
        else if (opcao == 3 ){
            condicao = "a opção 3";
        }
        else if (opcao == 4 ) {
            condicao = "sair";
        }
        else {
            condicao = "Opção invalida";
        }

        IO.println("Você selecionou "+ condicao);

    }
