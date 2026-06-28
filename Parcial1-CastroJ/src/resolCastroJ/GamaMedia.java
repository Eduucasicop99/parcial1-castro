package resolCastroJ;

import java.time.LocalDate;

//gama baja 
public class GamaMedia extends Celular {

    private static final double PORC_EXTENSION = 0.12;
    private static final int GARANTIA_MESES = 12;

    public GamaMedia(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        //con el super usamos los stributos de la clase padre 
        super(nombre, precioBase, GARANTIA_MESES, PORC_EXTENSION, fechaLanzamiento);
    }
}