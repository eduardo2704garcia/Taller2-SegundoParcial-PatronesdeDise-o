package Ejercicio3.decorator;

import Ejercicio3.notifier.Notifier;
import Ejercicio3.notifier.NotifierDecorator;

public class DigitalSignatureDecorator extends NotifierDecorator {

    public DigitalSignatureDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        String signed = "[Signed] " + message;
        super.send(signed);
    }
}
