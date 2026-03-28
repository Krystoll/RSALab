package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.security.*;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("1 - Генерация ключей");
        System.out.println("2 - Шифрование");
        System.out.println("3 - Дешифрование");

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int choice = Integer.parseInt(reader.readLine());

        if (choice == 1) {
            KeyPair pair = KeyManager.generateKeys();

            var pub = FileManager.saveFile("Сохранить PUBLIC ключ");
            var priv = FileManager.saveFile("Сохранить PRIVATE ключ");

            KeyManager.saveKeyToXML(pair.getPublic(), pub.getAbsolutePath(), "PUBLIC");
            KeyManager.saveKeyToXML(pair.getPrivate(), priv.getAbsolutePath(), "PRIVATE");

            System.out.println("Ключи созданы");

        } else if (choice == 2) {
            var file = FileManager.chooseFile("Файл");
            var keyFile = FileManager.chooseFile("PUBLIC ключ");

            PublicKey key = (PublicKey) KeyManager.loadKeyFromXML(keyFile.getAbsolutePath());

            byte[] encrypted = RSAService.encrypt(FileManager.readFile(file), key);

            var save = FileManager.saveFile("Сохранить");
            FileManager.writeFile(save, encrypted);

            System.out.println("Зашифровано");

        } else if (choice == 3) {
            var file = FileManager.chooseFile("Файл");
            var keyFile = FileManager.chooseFile("PRIVATE ключ");

            PrivateKey key = (PrivateKey) KeyManager.loadKeyFromXML(keyFile.getAbsolutePath());

            byte[] decrypted = RSAService.decrypt(FileManager.readFile(file), key);

            var save = FileManager.saveFile("Сохранить");
            FileManager.writeFile(save, decrypted);

            System.out.println("Расшифровано");
        }
    }
}