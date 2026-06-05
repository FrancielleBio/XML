import java.io.BufferedReader;
import java.io.FileReader;

public class Main {

    public static void main(String[] args) {

        try {

            BufferedReader leitor =
                    new BufferedReader(
                            new FileReader("pessoas.txt"));

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split(";");

                String nome = dados[0];
                int idade = Integer.parseInt(dados[1]);

                Pessoa pessoa =
                        new Pessoa(nome, idade);

                String xml =
                        ConversorXML.converter(pessoa);

                System.out.println(xml);
                System.out.println();
            }

            leitor.close();

        } catch (Exception e) {

            System.out.println(
                    "Erro: " + e.getMessage()
            );
        }
    }
}