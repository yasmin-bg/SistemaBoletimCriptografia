import javax.crypto.Cipher;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;

public class ChaveDupla {

    public static KeyPair gerarPar() throws Exception {
        KeyPairGenerator gerador = KeyPairGenerator.getInstance("RSA");
        gerador.initialize(2048);
        return gerador.generateKeyPair();
    }

    public static byte[] fecharTexto(String texto, PublicKey chave) throws Exception {
        Cipher cifra = Cipher.getInstance("RSA");
        cifra.init(Cipher.ENCRYPT_MODE, chave);
        return cifra.doFinal(texto.getBytes());
    }

    public static String abrirTexto(byte[] dados, PrivateKey chave) throws Exception {
        Cipher cifra = Cipher.getInstance("RSA");
        cifra.init(Cipher.DECRYPT_MODE, chave);
        return new String(cifra.doFinal(dados));
    }
}
