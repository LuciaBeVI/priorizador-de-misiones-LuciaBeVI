package main;

abstract class Entidad implements Personaje {
    protected String nombre;
    protected int astucia;

    public Entidad(String nombre, int astucia) {
        this.nombre = nombre;
        this.astucia = astucia;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getAstucia() {
        return astucia;
    }
}
