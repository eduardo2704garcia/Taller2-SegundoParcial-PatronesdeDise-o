package Ejercicio3.decorator;

import Ejercicio3.notifier.Notifier;
import Ejercicio3.notifier.NotifierDecorator;

public class LempelZivCompressionDecorator extends NotifierDecorator {

    public LempelZivCompressionDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        String compressed = "[Lempel-Ziv] " + message;
        super.send(compressed);
    }
}    

