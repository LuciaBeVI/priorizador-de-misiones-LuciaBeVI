package main;

class Villano extends Entidad {
    private String debilidadGadget;

    public Villano(String nombre, int astucia, String debilidadGadget) {
        super(nombre, astucia);
        this.debilidadGadget = debilidadGadget;
    }

    public String getDebilidadGadget() {
        return debilidadGadget;
    }

    @Override
    public void mostrarStats() {
        System.out.println("Villano " + nombre + " (Astucia: " + astucia + ")");
    }
}

