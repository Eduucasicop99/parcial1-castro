package resolCastroJ;

//clase contrato 
public interface PrecioFinal {

    //nuestro metodo debe calcular el precio final 
    double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida)
            throws CuotasInvalidasException;
}