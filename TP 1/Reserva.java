import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    String codigoReserva;
    String nombreHuesped;
    LocalDate fechaCheckIn;
    LocalDate fechaCheckOut;
    
    public Reserva (){
        codigoReserva="000";
        nombreHuesped="Por confirmar";
        fechaCheckIn=LocalDate.now();
        fechaCheckOut=fechaCheckIn.plusDays(1);

    }

    public Reserva (String codigoReserva,String nombreHuesped,LocalDate fechaCheckIn,LocalDate fechaCheckOut){
        this.codigoReserva=codigoReserva;
        this.nombreHuesped=nombreHuesped;
        this.fechaCheckIn=fechaCheckIn;
        this.fechaCheckOut=fechaCheckOut;
        validarFechas();


    }

    public void validarFechas(){
        if (!fechaCheckIn.isBefore(fechaCheckOut)) {
            fechaCheckIn=LocalDate.now();
            fechaCheckOut=fechaCheckIn.plusDays(1);
        }
    }

    public boolean estaActiva(LocalDate fechaConsulta){
        return !fechaConsulta.isAfter(fechaCheckIn)&&fechaConsulta.isBefore(fechaCheckOut);
    }


    public long calcularDiasRestantesOTranscurridos(LocalDate fechaConsulta){
        if (fechaConsulta.isBefore(fechaCheckIn)) {
            return ChronoUnit.DAYS.between(fechaConsulta, fechaCheckIn);
        }else if (fechaConsulta.isBefore(fechaCheckOut)) {
            return 0;
        }else{return -ChronoUnit.DAYS.between(
                    fechaCheckOut,
                    fechaConsulta);
                }
        
    }

    // Simular prórroga
    public LocalDate simularProrroga(int cantidadDias) {

        return fechaCheckOut.plusDays(cantidadDias);
    }




    @Override

    public String toString(){
        return "codigo de reserva: "+codigoReserva+
        "nombre del huesped: "+nombreHuesped+
        "fecha de ingreso: "+fechaCheckIn+
        "fecha de egreso: "+fechaCheckOut;

    }

}
