package br.edu.fiec.encrypt_project.util;

import java.io.InputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;

public class KeyStoreUtil {

    private static final String KEYSTORE_PATH = "/keys/usuario-keystore.jks";
    private static final String KEYSTORE_PASSWORD = "fiec@2025";
    private static final String KEY_ALIAS = "usuario-keypair";
    private static final String KEY_PASSWORD = "fiec@2025";

    public static PrivateKey loadPrivateKey() throws Exception {
        KeyStore keyStore = KeyStore.getInstance("JKS");

        try (InputStream inputStream = KeyStoreUtil.class.getResourceAsStream(KEYSTORE_PATH)) {
            keyStore.load(inputStream, KEYSTORE_PASSWORD.toCharArray());
        }

        return (PrivateKey)  keyStore.getKey(KEY_ALIAS, KEY_PASSWORD.toCharArray());
    }

    public static PublicKey loadPublicKey() throws  Exception {
        KeyStore keyStore = KeyStore.getInstance("JKS");

        try(InputStream inputStream = KeyStoreUtil.class.getResourceAsStream(KEYSTORE_PATH)) {
            keyStore.load(inputStream, KEYSTORE_PASSWORD.toCharArray());
        }

        Certificate certificate = keyStore.getCertificate(KEY_ALIAS);
        return certificate.getPublicKey();
    }

    public static void main(String[] args) throws Exception {
        PrivateKey privateKey = loadPrivateKey();
        PublicKey publicKey = loadPublicKey();

        System.out.println("🔐 Chave privada carregada: " + privateKey);
        System.out.println("🔓 Chave pública carregada: " + publicKey);
    }


}
