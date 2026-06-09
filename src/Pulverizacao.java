public class Pulverizacao extends IntervencaoOperacional {

    public void executarServico(TrechoRodovia trecho) {
        System.out.println("[PULVERIZAÇÃO] Aplicando herbicida no trecho: " + trecho.getIdentificacao());
    }
}
 