public class SensorManager {
    // Matriz 2D: 4 regiões x 3 sensores
    private Double[][] malhaRegional;

    // Matriz 3D: 2 Prédios x 3 Andares x 5 Sensores
    private Double[][][] malhaEspacial;

    public SensorManager() {
        // Inicialização explícita para evitar erros de contexto
        this.malhaRegional = new Double[4][3];
        this.malhaEspacial = new Double[2][3][5];
    }

    public void registrarLeitura(int regiao, int sensor, Double valor) {
        try {
            this.malhaRegional[regiao][sensor] = valor;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Falha ao registrar: Índice inválido.");
        }
    }
}