package chat;

import java.util.Base64;

public class Main {
    public static void main(String[] args) {
        Message base = new SimpleMessage("  Привіт,   як  справи?   Це тестове   повідомлення.  ");

        System.out.println("1) Початкове повідомлення:");
        System.out.println(base.getText());
        System.out.println();

        Message compressed = new CompressionDecorator(base);
        System.out.println("2) Після стиснення:");
        System.out.println(compressed.getText());
        System.out.println();

        Message encrypted = new EncryptionDecorator(compressed);
        System.out.println("3) Після шифрування (Base64):");
        System.out.println(encrypted.getText());
        System.out.println();

        String decoded = new String(Base64.getDecoder().decode(encrypted.getText()));
        System.out.println("   (Розшифровано назад):");
        System.out.println(decoded);
        System.out.println();

        Message withTimestamp = new TimestampDecorator(encrypted);
        System.out.println("4) Після додавання дати й часу:");
        System.out.println(withTimestamp.getText());
        System.out.println();

        String myName = "Мусієнко Владислав";
        Message withAuthor = new AuthorDecorator(withTimestamp, myName);
        System.out.println("5) Після додавання автора:");
        System.out.println(withAuthor.getText());
        System.out.println();
    }
}
