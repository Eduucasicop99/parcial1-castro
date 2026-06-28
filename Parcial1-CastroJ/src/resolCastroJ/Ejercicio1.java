package resolCastroJ;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio1 {

    public static void ejecutar() {

        //aca van a cargarse los datos
        ArrayList<Celular> catalogo = new ArrayList<>();

        //cargamos el array 
        catalogo.add(new GamaAlta("Iphone Pro 17", 1500000.0, LocalDate.of(2025, 9, 15)));

        catalogo.add(new GamaMedia("Xiaomi Redmi Note 12", 710000.0, LocalDate.of(2023, 9, 15)));

        catalogo.add(new GamaBaja("Motorola g42", 214000.0, LocalDate.of(2021, 9, 15)));


        //recorremos el array
        for (int i = 0; i < catalogo.size(); i++) {

            Celular celular = catalogo.get(i);

            System.out.println("\ncelular: " + celular);

            //calcular el costo de la garantia extendida
            double recargoGarantia = celular.getPrecioBase() * celular.getPorcExt();

            System.out.println("se aplica garantía extendida de "
                    + celular.getGarantia()
                    + " meses. rcargo: "
                    + recargoGarantia);

            try {
                double efectivo = celular.calcularPrecioFinal("efectivo", 0, true);

                System.out.println("precio final en efectivo : $" + efectivo);

                double cuotas = celular.calcularPrecioFinal("cuotas", 6, false);

                System.out.println("precio final en 6 coutas: " + cuotas);

                System.out.print("Simulando error 0 cuotas ");

                celular.calcularPrecioFinal("cuotas", 0, false);

            } catch (CuotasInvalidasException e) {

                //meustra el error 
                System.out.println("error al calcular el precio final: "
                        + e.getMessage());
            }
        }

        //con este array vamos a eliminar los celulares viejos 
        Iterator<Celular> iterator = catalogo.iterator();

        while (iterator.hasNext()) {

            Celular celular = iterator.next();

            //calculamos la antiguedad del celular 
            int antiguedad = Period.between(
                    celular.getFechaLanzamiento(),
                    LocalDate.now()
            ).getYears();

            //si tiene mas de 2 anios se debe eliminar
            if (antiguedad > 2) {
                iterator.remove();
            }
        }

        //mostramos nuestra lista 
        System.out.println("\nlista final");

        for (Celular celular : catalogo) {
            System.out.println("celular: " + celular.getNombre()
                    + " ($" + celular.getPrecioBase() + ")");
        }
    }
}

