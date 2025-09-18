package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Heroe extends Entidad {
    private int nivel;
    private int xp;
    private int fuerza;
    private int resistencia;
    private int sigilo;
    private int carisma;
    private int precision;
    private List<String> gadgets;

    public Heroe(String nombre) {
        super(nombre, 10); 
        this.nivel = 1;
        this.xp = 0;
        this.fuerza = 10;
        this.resistencia = 10;
        this.sigilo = 10;
        this.carisma = 10;
        this.precision = 10;
        this.gadgets = new ArrayList<>();
    }

    public int getNivel() { return nivel; }
    public int getXp() { return xp; }
    public int getFuerza() { return fuerza; }
    public int getResistencia() { return resistencia; }
    public int getSigilo() { return sigilo; }
    public int getCarisma() { return carisma; }
    public int getPrecision() { return precision; }
    public List<String> getGadgets() { return gadgets; }


    public void ganarXP(int cantidad) {
        this.xp += cantidad;
        boolean subio = false;
        while (xp >= 100) {
            xp -= 100;
            nivel++;
            fuerza += 2 + new Random().nextInt(2);
            astucia += 2 + new Random().nextInt(2);
            resistencia += 1 + new Random().nextInt(2);
            sigilo += 1 + new Random().nextInt(2);
            carisma += 1 + new Random().nextInt(2);
            precision += 1 + new Random().nextInt(2);
            subio = true;
        }
        if (subio) {
            System.out.println(nombre + " subió a nivel " + nivel + "! Stats mejorados.");
        }
    }

    public void adquirirGadget(String gadget) {
        if (!gadgets.contains(gadget)) {
            gadgets.add(gadget);
            fuerza += 1 + new Random().nextInt(2);
            astucia += 1 + new Random().nextInt(2);
            System.out.println(nombre + " adquirió el gadget " + gadget + "! Stats mejorados.");
        }
    }

    @Override
    public void mostrarStats() {
        System.out.println("Héroe " + nombre + " (Nivel: " + nivel + ", XP: " + xp + ")");
    }
}
