import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class FloodFillEngine {

    private boolean corDentroDaTolerancia(int rgb1, int rgb2, int tolerancia) {
        int r1 = (rgb1 >> 16) & 0xFF;
        int g1 = (rgb1 >> 8) & 0xFF;
        int b1 = rgb1 & 0xFF;

        int r2 = (rgb2 >> 16) & 0xFF;
        int g2 = (rgb2 >> 8) & 0xFF;
        int b2 = rgb2 & 0xFF;

        int diffTotal = Math.abs(r1 - r2) + Math.abs(g1 - g2) + Math.abs(b1 - b2);

        return diffTotal <= tolerancia;
    }

    public void aplicarHibrido(File arquivoOriginal, int startX, int startY, Color novaCor, String pastaSaida) {
        try {
            BufferedImage img = ImageIO.read(arquivoOriginal);

            int largura = img.getWidth();
            int altura = img.getHeight();

            int corOriginal = img.getRGB(startX, startY);
            int corNovaRGB = novaCor.getRGB();

            if (corOriginal == corNovaRGB) return;

            Estrutura<Ponto> estrutura = new MinhaPilha<>();
            boolean usandoPilha = true;

            estrutura.inserir(new Ponto(startX, startY));

            int pixelsPintados = 0;
            int frameCount = 0;
            int tolerancia = 40;

            while (!estrutura.vazia()) {

                Ponto atual = estrutura.remover();
                int x = atual.x;
                int y = atual.y;

                if (x >= 0 && x < largura && y >= 0 && y < altura) {

                    int corAtual = img.getRGB(x, y);

                    if (corDentroDaTolerancia(corAtual, corOriginal, tolerancia)) {

                        img.setRGB(x, y, corNovaRGB);
                        pixelsPintados++;

                        if (pixelsPintados % 500 == 0) {

                            Estrutura<Ponto> novaEstrutura;

                            if (usandoPilha) {
                                novaEstrutura = new MinhaFila<>();
                            } else {
                                novaEstrutura = new MinhaPilha<>();
                            }

                            while (!estrutura.vazia()) {
                                novaEstrutura.inserir(estrutura.remover());
                            }

                            estrutura = novaEstrutura;
                            usandoPilha = !usandoPilha;

                            System.out.println("Alternando para: " + (usandoPilha ? "Pilha (DFS)" : "Fila (BFS)"));
                        }

                        estrutura.inserir(new Ponto(x + 1, y));
                        estrutura.inserir(new Ponto(x - 1, y));
                        estrutura.inserir(new Ponto(x, y + 1));
                        estrutura.inserir(new Ponto(x, y - 1));

                        if (pixelsPintados % 300 == 0) {
                            salvarFrame(img, pastaSaida, frameCount++);
                        }
                    }
                }
            }

            salvarFrame(img, pastaSaida, frameCount);

            System.out.println("Total de pixels pintados: " + pixelsPintados);

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void salvarFrame(BufferedImage img, String pastaSaida, int frameCount) throws IOException {
        String nomeFrame = String.format("frame_%04d.png", frameCount);
        File output = new File(pastaSaida, nomeFrame);
        ImageIO.write(img, "png", output);
    }
}