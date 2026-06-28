package resolCastroJ;
import java.time.LocalDate;

//gama alta 
public class GamaAlta extends Celular {

    private static final double PORC_EXTENSION = 0.20;
    private static final int GARANTIA_MESES = 12;

    //constructor 
    public GamaAlta(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, GARANTIA_MESES, PORC_EXTENSION, fechaLanzamiento);
    }
}