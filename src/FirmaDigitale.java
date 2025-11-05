import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class FirmaDigitale {
    public final static String ALGORITHM = "SHA256";

    public static BigInteger getHash(String messaggio, String algoritmo) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algoritmo);
            byte[] hash = digest.digest(messaggio.getBytes("UTF-8"));

            return new BigInteger(1, hash);
        }
        catch (NoSuchAlgorithmException e) {
            System.out.println(e.getMessage());
            return null;
        }
        catch (UnsupportedEncodingException e)  {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static String firma(Rsa rsa, String messaggio) {
        BigInteger hashMessaggio = getHash(messaggio, ALGORITHM);
        BigInteger firma = rsa.encrypt(hashMessaggio);

        return firma.toString();
    }

    public static boolean isValida(Rsa rsa, String firma, String messaggio) {
        // Ottenere il digest "non autenticato" dalla firma
        BigInteger hashFirma = rsa.decrypt(new BigInteger(firma));

        // Ottenere il digest dal messaggio
        BigInteger hashMessaggio = getHash(messaggio, ALGORITHM);

        return hashMessaggio.equals(hashFirma);
    }
}
