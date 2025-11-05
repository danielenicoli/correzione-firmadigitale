public class Main {
    public static void main(String[] args) {
        Rsa rsa = new Rsa();

        String messaggio = "Questo è un contratto da 100000 euro";
        String messaggioRicevuto = "Questo è un contratto da 1000000 euro";

        String firmaMessaggio = FirmaDigitale.firma(rsa, messaggio);
        System.out.println("Firma: " + firmaMessaggio);

        String esito = FirmaDigitale.isValida(rsa, firmaMessaggio, messaggioRicevuto) ? "valida" : "non valida";
        System.out.println("La firma è: " + esito);
    }
}