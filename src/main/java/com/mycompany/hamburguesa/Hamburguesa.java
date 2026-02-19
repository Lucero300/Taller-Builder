
package com.mycompany.hamburguesa;

public class Hamburguesa {

    private final String tipoPan;
    private final String tipoCarne;
    private final String queso;
    private final String ingredientesAdicionales;

    private Hamburguesa(Builder builder) {
        this.tipoPan = builder.tipoPan;
        this.tipoCarne = builder.tipoCarne;
        this.queso = builder.queso;
        this.ingredientesAdicionales = builder.ingredientesAdicionales;
    }

    public String getTipoPan() { return tipoPan; }
    public String getTipoCarne() { return tipoCarne; }
    public String getQueso() { return queso; }
    public String getIngredientesAdicionales() { return ingredientesAdicionales; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Hamburguesa ===\n");
        sb.append("Pan    : ").append(tipoPan).append("\n");
        sb.append("Carne  : ").append(tipoCarne).append("\n");
        if (queso != null)
            sb.append("Queso  : ").append(queso).append("\n");
        if (ingredientesAdicionales != null)
            sb.append("Extras : ").append(ingredientesAdicionales).append("\n");
        return sb.toString();
    }

    public static class Builder {

        final String tipoPan;
        final String tipoCarne;
        String queso;
        String ingredientesAdicionales;

        public Builder(String tipoPan, String tipoCarne) {
            this.tipoPan = tipoPan;
            this.tipoCarne = tipoCarne;
        }

        public Builder conQueso(String queso) {
            this.queso = queso;
            return this;
        }

        public Builder conIngredientes(String ingredientes) {
            this.ingredientesAdicionales = ingredientes;
            return this;
        }

        public Hamburguesa build() {
            return new Hamburguesa(this);
        }
    }
}