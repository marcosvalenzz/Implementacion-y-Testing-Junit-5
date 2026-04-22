package org.asserts;

public class TaxConfig {

//Singleton

    private static TaxConfig taxConfig = null;

    private String mensaje;

    private TaxConfig() {}

    public static TaxConfig getInstance() {

        if (TaxConfig.taxConfig == null) {
            TaxConfig.taxConfig = new TaxConfig();
            TaxConfig.taxConfig.mensaje = "Inicializado";
        }

        return taxConfig;
    }
}