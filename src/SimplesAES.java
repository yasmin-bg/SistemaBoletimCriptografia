import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;

public class SimplesAES {

    public static SecretKey gerarChave() throws Exception {
        KeyGenerator gerador = KeyGenerator.getInstance("AES");
        gerador.init(128);
        return gerador.generateKey();
    }

    public static IvParameterSpec gerarVetor() {
        byte[] dados = new byte[16];
        new SecureRandom().nextBytes(dados);
        return new IvParameterSpec(dados);
    }

    public static byte[] fecharTexto(String texto, SecretKey chave, IvParameterSpec vetor) throws Exception {
        Cipher cifra = Cipher.getInstance("AES/CFB8/NoPadding");
        cifra.init(Cipher.ENCRYPT_MODE, chave, vetor);
        return cifra.doFinal(texto.getBytes());
    }

    public static String abrirTexto(byte[] dados, SecretKey chave, IvParameterSpec vetor) throws Exception {
        Cipher cifra = Cipher.getInstance("AES/CFB8/NoPadding");
        cifra.init(Cipher.DECRYPT_MODE, chave, vetor);
        return new String(cifra.doFinal(dados));
    }
}
