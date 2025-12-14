package Ejercicio3.decorator;

import Ejercicio3.notifier.Notifier;
import Ejercicio3.notifier.NotifierDecorator;

public class EncryptionDecorator extends NotifierDecorator {

    public EncryptionDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        String encrypted = "[Encrypted] " + message;
        super.send(encrypted);
    }
}
