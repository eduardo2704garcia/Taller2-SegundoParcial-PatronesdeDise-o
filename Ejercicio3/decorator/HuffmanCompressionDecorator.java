package Ejercicio3.decorator;
import Ejercicio3.notifier.Notifier;
import Ejercicio3.notifier.NotifierDecorator;

public class HuffmanCompressionDecorator extends NotifierDecorator {

    public HuffmanCompressionDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        String compressed = "[Huffman] " + message;
        super.send(compressed);
    }
}
