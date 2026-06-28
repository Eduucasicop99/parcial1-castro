package resolCastroJ;

import java.time.LocalDate;

//Celular de gama baja.
public class GamaBaja extends Celular {

    //Constantes obligatorias de esta gama.
    private static final double PORC_EXTENSION = 0.06;
    private static final int GARANTIA_MESES = 12;

    public GamaBaja(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, GARANTIA_MESES, PORC_EXTENSION, fechaLanzamiento);
    }
}