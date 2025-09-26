package dbz_game;

import java.util.Random;
import java.util.Scanner;


public class MainDbzFight {
    public static void main(String[] args) {
        Scanner sb = new Scanner(System.in);

        Luchador goku = new Luchador("Goku",100,100);
        Luchador vegeta = new Luchador("Vegeta",100,100);

        System.out.println("===============================");
        System.out.println("    DRAGON BALL Z - FIGHT   ");
        System.out.println("===============================");

        System.out.println("Jugador 1 elija su personaje: ");
        System.out.println("1.Goku");
        System.out.println("2.Vegeta");
        System.out.println("Opcion: ");
        int eleccion1 = Integer.parseInt(sb.nextLine());

        System.out.println("Jugador 2 elija su personaje: ");
        System.out.println("1.Goku");
        System.out.println("2.Vegeta");
        System.out.println("Opcion: ");
        int eleccion2 = Integer.parseInt(sb.nextLine());

        Luchador jugador1 = (eleccion1 == 1)? goku : vegeta;
        Luchador jugador2 = (eleccion2 == 1)? goku : vegeta;

        if(eleccion1 == eleccion2){
            jugador2 = new Luchador(jugador1.getNombre()+" 2",100,100 );
        }

        System.out.println();
        System.out.println("¡COMIENZA EL COMBATE!");
        System.out.println(jugador1.getNombre() + " VS " + jugador2.getNombre());
        System.out.println();

        boolean juegoTerminado = false;
        boolean turnoJugador1 = true;

        while(!juegoTerminado){

            mostrarEstado(jugador1,jugador2);

            Luchador atacante = turnoJugador1? jugador1 : jugador2;
            Luchador defensor = turnoJugador1? jugador2 : jugador1;

            int numeroJugador = turnoJugador1? 1 : 2;

            System.out.println("Turno del jugador "+numeroJugador+" : "+atacante.getNombre());
            System.out.println("¿Que quieres hacer?");
            System.out.println("1.Ataque basico");
            System.out.println("2.Ataque especial (30 de ki)");
            System.out.println("3.Recuperar ki");
            System.out.println();
            int opcion = Integer.parseInt(sb.nextLine());

            switch (opcion){
                case 1 :
                    ataqueBasico(atacante,defensor,new Random());
                    break;

                case 2 :
                    ataqueEspecial(atacante,defensor,new Random());
                    break;

                case 3 :
                    recuperarKi(atacante);
                    break;

                default :
                    System.out.println("Opcion no valida. Pierdes el turno");
            }

            if(defensor.getNivelVida() <= 0){
                juegoTerminado = true;
                System.out.println();
                System.out.println("=================================");
                System.out.println("   ¡" + atacante.getNombre().toUpperCase() + " ES EL GANADOR!");
                System.out.println("=================================");
            }

            //Cambiar de turno
            turnoJugador1 = !turnoJugador1;

            System.out.println("Presiona Enter para continuar...");

            sb.nextLine(); // Limpiar buffer
            sb.nextLine(); // Esperar Enter
            limpiarPantalla();

        }

        sb.close();












    }


    //Metodos de ataque.

    public static void ataqueBasico(Luchador atacante, Luchador defensa, Random random){
        int danio = (15+random.nextInt(11)); //Este ataque va a realizar entre 15 y 25 de daño.
        int nivelDeVidaDefensa = defensa.getNivelVida() - danio;
        if(nivelDeVidaDefensa < 0) {
            nivelDeVidaDefensa = 0;
        }
        defensa.setNivelVida(nivelDeVidaDefensa);

        if(nivelDeVidaDefensa < 0 ){
            nivelDeVidaDefensa = 0;
        }


        System.out.println("¡"+atacante.getNombre()+" ataco a "+defensa.getNombre()+"!");
        System.out.println("¡"+atacante.getNombre()+" realizo "+danio+" puntos de daño!");

    }

    public static void ataqueEspecial(Luchador atacante, Luchador defensa, Random random){
        int nivelKi = atacante.getKi() - 30;
        atacante.setKi(nivelKi);
        if(nivelKi < 30){
            System.out.println("No tienes suficiente ki");
            System.out.println("Vas a realizar un ataque basico en su lugar");
            ataqueBasico(atacante,defensa,random);
        }

        nivelKi -= 30;

        int danio = (30 + random.nextInt(21));
        int nivelDeVidaDefensa = defensa.getNivelVida();
        nivelDeVidaDefensa -= danio;
        defensa.setNivelVida(nivelDeVidaDefensa);

        if(nivelDeVidaDefensa < 0){
            nivelDeVidaDefensa = 0;
        }

        String ataqueEspecial = atacante.getNombre().equals("Goku") ? "KAMEHAMEHA" : "FINAL FLASH";

        System.out.println("¡"+atacante.getNombre()+" realizo el ataque "+ataqueEspecial+"!");
        System.out.println("¡"+atacante.getNombre()+" realizo "+danio+" puntos de daño!");

    }

    public static void recuperarKi(Luchador luchador){
        int kiRecuperado = 40;

        int nivelKi = luchador.getKi()+kiRecuperado;

        if(nivelKi > 100){
            nivelKi = 100;
        }
        luchador.setKi(nivelKi);

        System.out.println(luchador.getNombre() + " se concentra y recupera " + kiRecuperado + " puntos de Ki!");
    }

    // Método para mostrar el estado de ambos luchadores
    public static void mostrarEstado(Luchador jugador1, Luchador jugador2) {
        System.out.println("=== ESTADO DEL COMBATE ===");
        System.out.println(jugador1.getNombre() + " - Vida: " + jugador1.getNivelVida() + "/100 | Ki: " + jugador1.getKi() + "/100");
        System.out.println(jugador2.getNombre() + " - Vida: " + jugador2.getNivelVida() + "/100 | Ki: " + jugador2.getKi() + "/100");
        System.out.println();
    }

    // Método para limpiar la pantalla (simulado)
    public static void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }



}