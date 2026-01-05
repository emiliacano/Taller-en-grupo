package club;

/**
 * Clase que modela una factura en el club.
 */
public class Factura
{
    /**
     * Es la descripción del consumo que generó esta factura.
     */
    private String concepto;

    /**
     * Es el valor del consumo que generó la factura.
     */
    private double valor;

    /**
     * Nombre de la persona que hizo el consumo que generó la factura.
     */
    private String nombre;

    /**
     * Construye un objeto factura asociado a un consumo de un socio o de un autorizado.
     * @param pNombre Nombre de la persona que hizo el consumo.
     * @param pConcepto Concepto del consumo.
     * @param pValor Valor del consumo.
     */
    public Factura( String pNombre, String pConcepto, double pValor )
    {
        nombre = pNombre;
        concepto = pConcepto;
        valor = pValor;
    }

    public String darConcepto( )
    {
        return concepto;
    }

    public double darValor( )
    {
        return valor;
    }

    public String darNombre( )
    {
        return nombre;
    }

    public String toString( )
    {
        String factura = concepto + "    $" + valor + "    (" + nombre + ")";
        return factura;
    }
}

