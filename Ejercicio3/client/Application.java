package Ejercicio3.client;

import Ejercicio3.decorator.DigitalSignatureDecorator;
import Ejercicio3.decorator.EncryptionDecorator;
import Ejercicio3.decorator.HuffmanCompressionDecorator;
import Ejercicio3.notifier.BasicNotifier;
import Ejercicio3.notifier.Notifier;

public class Application {

    public static void main(String[] args) {

        Notifier notifier = new BasicNotifier();

        notifier = new HuffmanCompressionDecorator(notifier);
        notifier = new EncryptionDecorator(notifier);
        notifier = new DigitalSignatureDecorator(notifier);

        notifier.send("Alerta del mercado bursátil");
    }
}
