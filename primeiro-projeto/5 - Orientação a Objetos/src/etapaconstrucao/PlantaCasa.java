package etapaconstrucao;

public class PlantaCasa implements Construcao {
    //Atributos
    public int metragem;
    public int numeroQuartos;
    public int numeroBanheiros;
    public String cor;
    public String material;

    public void construir() {
        System.out.println("A casa foi construída e as características são:");
        System.out.println("Metragem da casa " + metragem);
        System.out.println("Números de quartos da casa " + numeroQuartos);
        System.out.println("Números de banheiros da casa " + numeroBanheiros);
        System.out.println("Material da casa " + material);
    }

    @Override
    public void pintar(String cor) {
        System.out.println("Pintando a casa com a cor " + cor);
    }

    @Override
    public int calcularCustoConstrucao(int custoPorMetro) {
        return metragem + custoPorMetro;
    }

    public void pintar() {
        System.out.println("A casa foi pintada e as características são:");
        System.out.println("A cor da casa é " + cor);
    }

    public void mudarCorParede(String novaCor) {
        cor = novaCor;
        pintar();
    }

    public int somarMetragem() {

        return metragem * numeroQuartos * numeroBanheiros;
    }

    public void alterarCaracteristicas(int metros, int quartos, int banheiro, String mat) {
        metragem = metros;
        numeroQuartos = quartos;
        numeroBanheiros = banheiro;
        material = mat;
        construir();

    }


}
