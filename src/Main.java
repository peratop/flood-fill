import java.awt.Color;
import java.io.File;

public class Main {
    public static void main(String[] args) {

        FloodFillEngine engine = new FloodFillEngine();

        String pastaSaida = "src/frames/";
        File imagemOriginal = new File("src/imagem_teste.png");

        int xInicial = 5;
        int yInicial = 5;

        Color novaCor = Color.YELLOW;
        engine.aplicarHibrido(imagemOriginal, xInicial, yInicial, novaCor, pastaSaida);
        System.out.println("concluido");
    }
}