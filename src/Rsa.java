import java.math.BigInteger;
import java.security.SecureRandom;

public class Rsa {
    private BigInteger d_priv;
    private BigInteger e_pub;
    private BigInteger n;

    public Rsa() {
        prepare();
    }

    public BigInteger getN() {
        return n;
    }

    public BigInteger getE_pub() {
        return e_pub;
    }

    public void prepare() {
        BigInteger p = BigInteger.probablePrime(512, new SecureRandom());
        BigInteger q = BigInteger.probablePrime(512, new SecureRandom());

        // n = p * q
        n = p.multiply(q);

        // z = (p-1) * (q-1)
        BigInteger pMin1 = p.subtract(BigInteger.ONE);
        BigInteger qMin1 = q.subtract(BigInteger.ONE);
        BigInteger z = pMin1.multiply(qMin1);

        e_pub = new BigInteger("65537");
        d_priv = e_pub.modInverse(z);
    }

    public BigInteger encrypt(BigInteger message) {
        return message.modPow(d_priv, n); // K- perché sto firmando
    }

    public BigInteger decrypt(BigInteger crypted) {
        return crypted.modPow(e_pub, n);
    }
}
