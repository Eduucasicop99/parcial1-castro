package resolCastroJ;

import java.time.LocalDate;

//nestra clase padre y molde 
public abstract class Celular implements PrecioFinal {

    private String nombre;
    private double precioBase;
    private int garantia;
    private double porcExt;
    private LocalDate fechaLanzamiento;

    //constructor 
    public Celular(String nombre, double precioBase, int garantia,
                   double porcExt, LocalDate fechaLanzamiento) {

        this.nombre = nombre;
        this.precioBase = precioBase;
        this.garantia = garantia;
        this.porcExt = porcExt;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    //get para ver ek contenido 
    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getGarantia() {
        return garantia;
    }

    public double getPorcExt() {
        return porcExt;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    
    @Override
    public double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida)
            throws CuotasInvalidasException {

        //trabajamos con el precio base 
        double subtotal = precioBase;


        if (garantiaExtendida) {
            subtotal = subtotal + subtotal * porcExt;
        }

        if (metodo.equalsIgnoreCase("efectivo")) {

            subtotal = subtotal - subtotal * 0.30;


        } else if (metodo.equalsIgnoreCase("cuotas")) {

            if (cuotas < 1 || cuotas > 12) {
                throw new CuotasInvalidasException("cuotas inválidas");
            }

            
            subtotal = subtotal + subtotal * (0.10 * cuotas);
        }

        return subtotal;
    }


    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " nombre" + nombre
                + " precio base : " + precioBase
                + " porcentaje: " + (int)(porcExt * 100)
                + " fecha lanzamiento: " + fechaLanzamiento;
    }
}