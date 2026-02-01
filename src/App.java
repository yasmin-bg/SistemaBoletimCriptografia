import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.security.KeyPair;
import java.util.Base64;

public class App {

    public static void main(String[] args) throws Exception {

        String boletim = "Aluno: Pedro\nNota: 9.0\nSituação: Aprovado";

        SecretKey chaveSimples = SimplesAES.gerarChave();
        IvParameterSpec vetor = SimplesAES.gerarVetor();

        byte[] boletimProtegido = SimplesAES.fecharTexto(boletim, chaveSimples, vetor);

        KeyPair chavesPais = ChaveDupla.gerarPar();
        KeyPair chavesEscola = Confirmacao.gerarPar();

        String chaveTexto = Base64.getEncoder().encodeToString(chaveSimples.getEncoded());
        byte[] chaveProtegida = ChaveDupla.fecharTexto(chaveTexto, chavesPais.getPublic());

        byte[] confirmacao = Confirmacao.gerar(boletimProtegido, chavesEscola.getPrivate());

        String chaveAberta = ChaveDupla.abrirTexto(chaveProtegida, chavesPais.getPrivate());
        byte[] chaveBytes = Base64.getDecoder().decode(chaveAberta);
        SecretKey chaveFinal = new SecretKeySpec(chaveBytes, "AES");

        String boletimAberto = SimplesAES.abrirTexto(boletimProtegido, chaveFinal, vetor);

        boolean valido = Confirmacao.validar(boletimProtegido, confirmacao, chavesEscola.getPublic());

        System.out.println(boletimAberto);
        System.out.println(valido);
    }
}
