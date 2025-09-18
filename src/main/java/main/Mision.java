package main;

class Mision {
    private String nombre;
    private int peligro;
    private int tiempo;
    private int recompensaXP;
    private Villano villano;

    public Mision(String nombre, int peligro, int tiempo, int recompensaXP, Villano villano) {
        this.nombre = nombre;
        this.peligro = peligro;
        this.tiempo = tiempo;
        this.recompensaXP = recompensaXP;
        this.villano = villano;
    }

    public String getNombre() { return nombre; }
    public int getPeligro() { return peligro; }
    public int getTiempo() { return tiempo; }
    public int getRecompensaXP() { return recompensaXP; }
    public Villano getVillano() { return villano; }
}

