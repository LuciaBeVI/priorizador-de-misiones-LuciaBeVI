package main;

import java.util.*;

public class MisionPrioritaria {
    public static void main(String[] args) {
        Heroe honeySwamp = new Heroe("HoneySwamp");

        Villano villano1 = new Villano("Operetta", 12, "Capa Fantasma");
        Villano villano2 = new Villano("RiverStyxx", 18, "Bastón de Llama Eterna");
        Villano villano3 = new Villano("Spectra", 15, "Visor Estratégico");
        Villano villano4 = new Villano("Ghoulia", 20, "Amuleto Cerebral");
        Villano villano5 = new Villano("Clawdeen", 22, "Guantes de Garra");

        List<Mision> misiones = new ArrayList<>();
        misiones.add(new Mision("El Robo del Diamante Fantasma", 3, 40, 70, villano1));
        misiones.add(new Mision("Rescate en el Callejón Sombrío", 5, 60, 120, villano2));
        misiones.add(new Mision("Investigar el Portal Oscuro", 3, 45, 80, villano3));
        misiones.add(new Mision("La Trampa del Laboratorio", 2, 30, 50, villano4));
        misiones.add(new Mision("Salvar el Museo Encantado", 4, 50, 90, villano5));

        List<Mision> completadas = new ArrayList<>();
        int nivelAMostrar = 1;
        final int xpPorNivel = 100;


        while (!misiones.isEmpty()) {
            System.out.println("\n--- Orden actual de misiones ---");
            Prioridad.imprimirOrden(misiones, honeySwamp);
            System.out.println("\n--- Nivel " + nivelAMostrar + " ---\n");

            Mision elegida = null;
            double mejorScore = -1;
            for (Mision m : misiones) {
                double score = Prioridad.scoreMision(honeySwamp, m);
                if (score >= 0.5 && score > mejorScore) {
                    mejorScore = score;
                    elegida = m;
                }
            }
            if (elegida == null) elegida = misiones.get(0);

            System.out.println("Misión elegida: " + elegida.getNombre() +
                    " (Villano: " + elegida.getVillano().getNombre() + ")");


            int xpAntes = honeySwamp.getXp();
            System.out.println("XP antes de misión: " + xpAntes + "/" + xpPorNivel);

            honeySwamp.ganarXP(elegida.getRecompensaXP());

            int xpDespues = honeySwamp.getXp();
            int xpGanada = elegida.getRecompensaXP();
            if (xpDespues < xpAntes) {
                int xpSobrante = xpDespues;
                System.out.println("XP ganada: " + xpGanada +
                        " -> Level-up! XP sobrante: " + xpSobrante + "/" + xpPorNivel);
            } else {
                System.out.println("XP ganada: " + xpGanada +
                        " -> XP acumulado: " + xpDespues + "/" + xpPorNivel);
            }

            honeySwamp.adquirirGadget(elegida.getVillano().getDebilidadGadget());

            completadas.add(elegida);
            misiones.remove(elegida);

            nivelAMostrar++;
        }

        System.out.println("\n=== Orden final de misiones completadas ===");
        for (Mision m : completadas) {
            System.out.println(m.getNombre() + " (Villano: " + m.getVillano().getNombre() + ")");
        }

        System.out.println("\n=== Stats finales del héroe ===");
        honeySwamp.mostrarStats();
        System.out.println("Fuerza: " + honeySwamp.getFuerza() +
                ", Astucia: " + honeySwamp.getAstucia() +
                ", Resistencia: " + honeySwamp.getResistencia());
        System.out.println("Sigilo: " + honeySwamp.getSigilo() +
                ", Carisma: " + honeySwamp.getCarisma() +
                ", Precisión: " + honeySwamp.getPrecision());
        System.out.println("Gadgets: " + honeySwamp.getGadgets());
    }
}