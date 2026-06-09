import java.util.List;

public class GerenciadorDePrioridades {

    public void gerarRelatorio(List<TrechoRodovia> trechos) {
        System.out.println("\n=== RELATÓRIO DE PRIORIDADE ===");

        for (TrechoRodovia trecho : trechos) {
            tratarTrecho(trecho);
        }

        System.out.println("===============================\n");
    }

    private void tratarTrecho(TrechoRodovia trecho) {
        double altura = trecho.getNivelVegetacao();

        if (trecho.isCritico()) {
            IntervencaoOperacional acao = new RocadaMecanizada();
            acao.executarServico(trecho);
            return;
        }

        if (altura >= 15.0 && altura < 30.0) {
            IntervencaoOperacional acao = new Pulverizacao();
            acao.executarServico(trecho);
            return;
        }

        System.out.println("[OK] Vegetação controlada em " + trecho.getIdentificacao() + ". Nenhuma ação.");
    }
}