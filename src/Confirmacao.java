import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;

public class Confirmacao {

    public static KeyPair gerarPar() throws Exception {
        KeyPairGenerator gerador = KeyPairGenerator.getInstance("RSA");
        gerador.initialize(2048);
        return gerador.generateKeyPair();
    }

    public static byte[] gerar(byte[] dados, PrivateKey chave) throws Exception {
        Signature assinatura = Signature.getInstance("SHA256withRSA");
        assinatura.initSign(chave);
        assinatura.update(dados);
        return assinatura.sign();
    }

    public static boolean validar(byte[] dados, byte[] recebido, PublicKey chave) throws Exception {
        Signature assinatura = Signature.getInstance("SHA256withRSA");
        assinatura.initVerify(chave);
        assinatura.update(dados);
        return assinatura.verify(recebido);
    }
}
