public class SistemaSensores {

    // Tarefa B: Metodo que lança a exceção verificada
    public static void validarLeitura(Double temperatura) throws TemperaturaForaDoLimiteException {
        if (temperatura == null) {
            System.out.println("Sensor Offline.");
            return;
        }
        if (temperatura < -50.0 || temperatura > 100.0) {
            throw new TemperaturaForaDoLimiteException("Alerta! Temperatura de " + temperatura + "°C está fora dos limites de segurança!");
        }
        System.out.println("Leitura válida: " + temperatura + "°C");
    }

    public static void main(String[] args) {
        // Tarefa C: Demonstração do tratamento
        Double[] testes = {25.5, 150.0, -60.0, null};

        for (Double t : testes) {
            try {
                validarLeitura(t);
            } catch (TemperaturaForaDoLimiteException e) {
                // Mensagem amigável para o usuário
                System.out.println("Atenção: O sistema detectou uma inconsistência. " + e.getMessage());
            }
        }
    }
}