import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- TESTE DE VALIDAÇÕES SPRINT 1 ---");

        validarTrechoInvalido();

        EquipeManutencao equipeAlpha = new EquipeManutencao("Alpha-1");
        List<TrechoRodovia> rodovia = criarTrechos();

        executarSimulacao(rodovia, equipeAlpha);
    }

    private static void validarTrechoInvalido() {
        try {
            new TrechoRodovia("BR-101", 50, 20, false, -5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Sucesso na validação (Erro capturado): " + e.getMessage());
        }
    }

    private static List<TrechoRodovia> criarTrechos() {
        List<TrechoRodovia> rodovia = new ArrayList<>();

        rodovia.add(new TrechoRodovia("BR-116", 10, 15, true, 5.0));
        rodovia.add(new TrechoRodovia("BR-116", 15, 20, false, 28.0));
        rodovia.add(new TrechoRodoviaInteligente("BR-116", 20, 25, true, 14.0));

        return rodovia;
    }

    private static void executarSimulacao(List<TrechoRodovia> rodovia, EquipeManutencao equipeAlpha) {
        System.out.println("\n--- TESTE DE ALOCAÇÃO DE EQUIPE ---");
        rodovia.get(0).alocarEquipe(equipeAlpha);

        System.out.println("\n--- SIMULANDO 5 DIAS DE CRESCIMENTO ---");
        for (TrechoRodovia trecho : rodovia) {
            trecho.simularCrescimentoDias(5);
        }

        ((TrechoRodoviaInteligente) rodovia.get(2)).transmitirDadosSensor();

        rodovia.get(1).alocarEquipe(equipeAlpha);

        GerenciadorDePrioridades gerenciador = new GerenciadorDePrioridades();
        gerenciador.gerarRelatorio(rodovia);
    }
}