import etapaContrucao.PlantaCasa;

public class Casa {
    public static void main(String[] args) {
        //Criando o objeto casa
        PlantaCasa nossaCasa = new PlantaCasa();

        //Inicializando os atributos (variáveis) (características) casa
        nossaCasa.numeroBanheiros = 2;
        nossaCasa.numeroQuartos = 3;
        nossaCasa.metragem = 70;
        nossaCasa.material = "Tijolo";
        nossaCasa.cor = "Azul";

        //Chamada da função (método) da ordem:
        nossaCasa.construir();
        nossaCasa.pintar();

        int resultado = nossaCasa.somarMetragem();
        System.out.println("a soma da metragem é de " + resultado + " m²");

        nossaCasa.mudarCorParede("Verde");

        System.out.println("=======================================");
        nossaCasa.alterarCaracteristicas(100, 2, 2, "Madeira");

        System.out.println("=======================================");

        System.out.println("A casa do vizinho\n");

        PlantaCasa casaVizinho = new PlantaCasa();
        casaVizinho.metragem = 200;
        casaVizinho.material = "Alvaneria";
        casaVizinho.numeroBanheiros = 2;
        casaVizinho.numeroQuartos = 3;
        casaVizinho.cor = "Amarelo";

        casaVizinho.construir();
        casaVizinho.pintar();


    }
}
