public class ConversorXML {

    public static String converter(Pessoa pessoa) {

        return "<Pessoa>\n" +
                "    <nome>" + pessoa.getNome() + "</nome>\n" +
                "    <idade>" + pessoa.getIdade() + "</idade>\n" +
                "</Pessoa>";
    }
}