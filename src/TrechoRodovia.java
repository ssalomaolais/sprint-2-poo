public class TrechoRodovia {

    protected String nomeRodovia;
    protected int quilometroInicial;
    protected int quilometroFinal;
    protected boolean isUmido;

    private double nivelVegetacao;
    private EquipeManutencao equipeResponsavel;

    public TrechoRodovia(String nomeRodovia, int kmInicial, int kmFinal, boolean isUmido, double nivelVegetacao) {
        validarNomeRodovia(nomeRodovia);
        validarQuilometragem(kmInicial, kmFinal);
        validarNivelVegetacao(nivelVegetacao);

        this.nomeRodovia = nomeRodovia;
        this.quilometroInicial = kmInicial;
        this.quilometroFinal = kmFinal;
        this.isUmido = isUmido;
        this.nivelVegetacao = nivelVegetacao;
    }

    private void validarNomeRodovia(String nomeRodovia) {
        if (nomeRodovia == null || nomeRodovia.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da rodovia não pode ser vazio.");
        }
    }

    private void validarQuilometragem(int kmInicial, int kmFinal) {
        if (kmInicial >= kmFinal) {
            throw new IllegalArgumentException("O KM inicial deve ser menor que o KM final.");
        }
    }

    private void validarNivelVegetacao(double nivelVegetacao) {
        if (nivelVegetacao < 0) {
            throw new IllegalArgumentException("O nível de vegetação não pode ser negativo.");
        }
    }

    public void registrarCrescimento(double taxa) {
        validarTaxaCrescimento(taxa);
        this.nivelVegetacao += taxa;
    }

    private void validarTaxaCrescimento(double taxa) {
        if (taxa < 0) {
            throw new IllegalArgumentException("A taxa de crescimento não pode ser negativa.");
        }
    }

    public void simularCrescimentoDias(int dias) {
        double taxaCrescimento = this.isUmido ? 5.0 : 2.0;
        registrarCrescimento(taxaCrescimento * dias);
    }

    public boolean isCritico() {
        return this.nivelVegetacao >= 30.0;
    }

    public void alocarEquipe(EquipeManutencao equipe) {
        if (isCritico()) {
            this.equipeResponsavel = equipe;
            System.out.println("[ALOCAÇÃO] Equipe " + equipe.getNome() + " alocada ao trecho " + this.nomeRodovia);
            return;
        }

        System.out.println("[RECUSADO] O trecho " + this.nomeRodovia + " não está crítico. Equipe não alocada.");
    }

    public double getNivelVegetacao() {
        return nivelVegetacao;
    }

    public void setNivelVegetacao(double nivelVegetacao) {
        validarNivelVegetacao(nivelVegetacao);
        this.nivelVegetacao = nivelVegetacao;
    }

    public String getIdentificacao() {
        return nomeRodovia + " (KM " + quilometroInicial + " ao " + quilometroFinal + ")";
    }
}