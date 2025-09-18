package main;

import java.util.List;
import java.util.Random;

class Prioridad {
    private static Random rnd = new Random();

    public static double probabilidadExito(Heroe h, Mision m) {
        double base = (h.getNivel() + h.getFuerza() + h.getAstucia()) / (double)(m.getVillano().getAstucia() + 1);
        if (h.getGadgets().contains(m.getVillano().getDebilidadGadget())) base += 2;
        base += rnd.nextDouble() * 0.3;
        return Math.min(1.0, base / 10.0);
    }

    public static double scoreMision(Heroe h, Mision m) {
        double exito = probabilidadExito(h, m);
        double xpPorTiempo = (double) m.getRecompensaXP() / m.getTiempo();
        xpPorTiempo += rnd.nextDouble() * 0.2;
        return 0.6 * exito + 0.4 * (xpPorTiempo / 10.0);
    }

    public static void imprimirOrden(List<Mision> misiones, Heroe h) {
        misiones.sort((m1, m2) -> Double.compare(scoreMision(h, m2), scoreMision(h, m1)));
        for (Mision m : misiones) {
            double score = scoreMision(h, m);
            System.out.printf("%s (Villano: %s) - Peligro: %d, Tiempo: %d min, Recompensa XP: %d, Score: %.2f%n",
                    m.getNombre(), m.getVillano().getNombre(), m.getPeligro(),
                    m.getTiempo(), m.getRecompensaXP(), score);
        }
    }
}


