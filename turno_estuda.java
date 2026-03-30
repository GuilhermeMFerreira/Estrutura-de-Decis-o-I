void main() {

            IO.println("""
                Em que turno você estuda?
                
                M - Manhã
                T - Tarde 
                N - Noite
                """);

            char resposta = IO.readln().charAt(0);
            String mensagem;

            if (resposta == 'M') {
                mensagem = "Bom dia!";
            }
            else if (resposta == 'T') {
                mensagem = "Boa Tarde!";

            } else if (resposta == 'N') {
                mensagem = "Boa noite!";

            }
            else {
                mensagem = "Valor Inválido!";
            }

            IO.println(mensagem);
        }

