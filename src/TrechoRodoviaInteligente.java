public class TrechoRodoviaInteligente extends TrechoRodovia implements MonitoravelViaIoT {

    public TrechoRodoviaInteligente(String nomeRodovia, int kmInicial, int kmFinal, boolean isUmido, double nivelVegetacao) {
        super(nomeRodovia, kmInicial, kmFinal, isUmido, nivelVegetacao);
    }

    @Override
    public double transmitirDadosSensor() {
        System.out.println("[SENSOR IoT] Lendo dados do trecho " + getIdentificacao() + "...");
        return getNivelVegetacao();
    }
}