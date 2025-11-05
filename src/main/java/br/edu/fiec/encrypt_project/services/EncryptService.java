package br.edu.fiec.encrypt_project.services;

import br.edu.fiec.encrypt_project.util.KeyStoreUtil;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

@Service
public class EncryptService {

    public String encrypt(String text) throws Exception {
        PublicKey publicKey = KeyStoreUtil.loadPublicKey();

        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);

        byte[] encryptBytes = cipher.doFinal(text.getBytes());
        return Base64.getEncoder().encodeToString(encryptBytes);
    }

    public String decrypt(String encryptedText) throws Exception{
        PrivateKey privateKey = KeyStoreUtil.loadPrivateKey();

        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);

        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
        return new String(decryptedBytes);
    }

    //teste da criptografia no terminal
//    public static void main(String[] args) throws Exception {
//        EncryptService service = new EncryptService();
//
//        String senha = "minhaSenha123";
//        String criptografada = service.encrypt(senha);
//        String decriptografada = service.decrypt(criptografada);
//
//        System.out.println("Senha original: " + senha);
//        System.out.println("Senha criptografada: " + criptografada);
//        System.out.println("Senha decriptografada: " + decriptografada);
//    }
}
