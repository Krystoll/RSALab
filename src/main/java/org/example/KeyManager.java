package org.example;

import java.io.File;
import java.nio.file.Files;
import java.security.*;
import java.security.spec.*;
import java.util.Base64;

public class KeyManager {


    // Генерация ключей
    public static KeyPair generateKeys() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        return generator.generateKeyPair();
    }


    // Сохранение ключей в XML
    public static void saveKeyToXML(Key key, String path, String type) throws Exception {
        String base64 = Base64.getEncoder().encodeToString(key.getEncoded());

        String xml = "<RSAKey>\n" +
                "<Type>" + type + "</Type>\n" +
                "<Key>" + base64 + "</Key>\n" +
                "</RSAKey>";

        Files.write(new File(path).toPath(), xml.getBytes());
    }


    // Загрузка ключей из XML
    public static Key loadKeyFromXML(String path) throws Exception {
        String xml = new String(Files.readAllBytes(new File(path).toPath()));

        String base64 = xml.substring(
                xml.indexOf("<Key>") + 5,
                xml.indexOf("</Key>")
        ).trim();

        byte[] keyBytes = Base64.getDecoder().decode(base64);

        if (xml.contains("PUBLIC")) {
            return KeyFactory.getInstance("RSA")
                    .generatePublic(new X509EncodedKeySpec(keyBytes));
        } else {
            return KeyFactory.getInstance("RSA")
                    .generatePrivate(new PKCS8EncodedKeySpec(keyBytes));
        }
    }
}
