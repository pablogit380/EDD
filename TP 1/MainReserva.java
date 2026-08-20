
import java.time.LocalDate;
import java.util.Scanner;

public class MainReserva {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ================= RESERVA 1 =================

        System.out.println("===== RESERVA 1 =====");

        System.out.print("Código de reserva: ");
        String codigo1 = sc.nextLine();

        System.out.print("Nombre del huésped: ");
        String huesped1 = sc.nextLine();

        LocalDate checkIn1 =
                Helper.leerFecha(sc, "Ingrese fecha de Check-In:");

        LocalDate checkOut1 =
                Helper.leerFecha(sc, "Ingrese fecha de Check-Out:");

        Reserva reserva1 =
                new Reserva(codigo1, huesped1, checkIn1, checkOut1);


        // ================= RESERVA 2 =================

        System.out.println("\n===== RESERVA 2 =====");

        System.out.print("Código de reserva: ");
        String codigo2 = sc.nextLine();

        System.out.print("Nombre del huésped: ");
        String huesped2 = sc.nextLine();

        LocalDate checkIn2 =
                Helper.leerFecha(sc, "Ingrese fecha de Check-In:");

        LocalDate checkOut2 =
                Helper.leerFecha(sc, "Ingrese fecha de Check-Out:");

        Reserva reserva2 =
                new Reserva(codigo2, huesped2, checkIn2, checkOut2);


        // ================= FECHA DE CONSULTA =================

        System.out.println("\n===== FECHA DE CONSULTA =====");

        LocalDate fechaConsulta =
                Helper.leerFecha(sc, "Ingrese la fecha de consulta:");


        // ================= RESERVA 1 =================

        System.out.println("\n========== RESERVA 1 ==========");

        System.out.println(reserva1);

        System.out.println("¿Está activa?: "
                + reserva1.estaActiva(fechaConsulta));

        System.out.println("Días restantes/transcurridos: "
                + reserva1.calcularDiasRestantesOTranscurridos(fechaConsulta));

        int diasProrroga =
                Helper.leerEnteroPositivo(
                        sc,
                        "Ingrese días para simular una prórroga: "
                );

        System.out.println("Nuevo Check-Out: "
                + reserva1.simularProrroga(diasProrroga));


        // ================= RESERVA 2 =================

        System.out.println("\n========== RESERVA 2 ==========");

        System.out.println(reserva2);

        System.out.println("¿Está activa?: "
                + reserva2.estaActiva(fechaConsulta));

        System.out.println("Días restantes/transcurridos: "
                + reserva2.calcularDiasRestantesOTranscurridos(fechaConsulta));

        diasProrroga =
                Helper.leerEnteroPositivo(
                        sc,
                        "Ingrese días para simular una prórroga: "
                );

        System.out.println("Nuevo Check-Out: "
                + reserva2.simularProrroga(diasProrroga));
    }
}