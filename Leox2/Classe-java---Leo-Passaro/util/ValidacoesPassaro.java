package util;

/**
 * Classe utilitária para validação de dados de pássaros.
 */
public class ValidacoesPassaro {

    private ValidacoesPassaro() {
        // Construtor privado para evitar instância
    }

    /**
     * Valida a espécie do pássaro.
     */
    public static boolean especieValida(String especie) {
        return !(especie == null || 
                 especie.trim().isEmpty() || 
                 especie.matches(".*\\d+.*"));
    }

    public static String mensagemErroEspecie(String especie) {
        if (especie == null || especie.trim().isEmpty()) {
            return "Erro: a espécie não pode ser vazia";
        } else if (especie.matches(".*\\d+.*")) {
            return "Erro: a espécie não pode conter números";
        }
        return "";
    }

    /**
     * Valida a envergadura da asa (em metros).
     * Mínimo de 0.05m (beija-flor) e máximo de 3.5m (albatroz).
     */
    public static boolean envergaduraValida(double envergadura) {
        return envergadura >= 0.05 && envergadura <= 3.5;
    }

    public static String mensagemErroEnvergadura(double envergadura) {
        if (envergadura < 0.05) {
            return "Erro: envergadura muito pequena";
        } else if (envergadura > 3.5) {
            return "Erro: envergadura excede o limite biológico";
        }
        return "";
    }

    /**
     * Valida o peso (em gramas).
     * Evita valores negativos ou absurdos para aves voadoras comuns.
     */
    public static boolean pesoValido(double peso) {
        return peso > 0 && peso <= 20000; // Até 20kg (ex: Cisne ou Abetarda)
    }

    public static String mensagemErroPeso(double peso) {
        if (peso <= 0) {
            return "Erro: o peso deve ser maior que zero";
        } else if (peso > 20000) {
            return "Erro: peso inválido para esta categoria";
        }
        return "";
    }
}