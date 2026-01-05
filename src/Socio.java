package club;
import java.util.ArrayList;

/**
 * Clase que modela un socio.
 */
public class Socio
{
    // -----------------------------------------------------------------
    // Enumeraciones
    // -----------------------------------------------------------------

    /**
     * Enumeraciones para los tipos de suscripción.
     */
    public enum Tipo
    {
        VIP,
        REGULAR
    }

    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    public final static double FONDOS_INICIALES_REGULARES = 50;
    public final static double FONDOS_INICIALES_VIP = 100;

    public final static double MONTO_MAXIMO_REGULARES = 1000;
    public final static double MONTO_MAXIMO_VIP = 5000;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    public Socio( String pCedula, String pNombre, Tipo pTipo )
    {
        cedula = pCedula;
        nombre = pNombre;
        tipoSubscripcion = pTipo;

        switch( tipoSubscripcion )
        {
            case VIP:
                fondos = FONDOS_INICIALES_VIP;
                break;
            default:
                fondos = FONDOS_INICIALES_REGULARES;
        }

        facturas = new ArrayList<Factura>( );
        autorizados = new ArrayList<String>( );
    }

    // -----------------------------------------------------------------
    // Métodos
    // -----------------------------------------------------------------

    public String darNombre( )
    {
        return nombre;
    }

    public String darCedula( )
    {
        return cedula;
    }

    public double darFondos( )
    {
        return fondos;
    }

    public Tipo darTipo( )
    {
        return tipoSubscripcion;
    }

    public ArrayList<Factura> darFacturas( )
    {
        return facturas;
    }

    public ArrayList<String> darAutorizados( )
    {
        return autorizados;
    }

    // ----------------- Métodos privados de apoyo -----------------

    private boolean existeAutorizado( String pNombreAutorizado )
    {
        boolean encontro = false;

        for( int i = 0; i < autorizados.size( ) && !encontro; i++ )
        {
            String a = autorizados.get( i );
            if( a.equals( pNombreAutorizado ) )
            {
                encontro = true;
            }
        }
        return encontro;
    }

    private boolean tieneFacturaAsociada( String pNombreAutorizado)
    {
        boolean tiene = false;
        for( int i = 0; i < facturas.size( ) && !tiene; i++ )
        {
            Factura factura = facturas.get( i );
            if( factura.darNombre( ).equals( pNombreAutorizado ) )
            {
                tiene = true;
            }
        }

        return tiene;
    }

    // ----------------- Métodos con excepciones -----------------

    public void aumentarFondos( double pFondos )
    {
        if (pFondos <= 0) {
            throw new ClubException("El valor a aumentar debe ser mayor que 0");
        }

        if( tipoSubscripcion == Tipo.VIP && pFondos + fondos > MONTO_MAXIMO_VIP )
        {
            throw new ClubException("Con este monto se excederían los fondos máximos de un socio VIP");
        }
        else if( tipoSubscripcion == Tipo.REGULAR && pFondos + fondos > MONTO_MAXIMO_REGULARES )
        {
            throw new ClubException("Con este monto se excederían los fondos máximos de un socio regular");
        }
        else
        {
            fondos = fondos + pFondos;
        }
    }

    public void registrarConsumo( String pNombre, String pConcepto, double pValor )
    {
        if (pNombre == null || pNombre.equals("")) {
            throw new ClubException("Nombre inválido para registrar consumo");
        }
        if (pConcepto == null || pConcepto.equals("")) {
            throw new ClubException("Concepto inválido para registrar consumo");
        }
        if (pValor < 0) {
            throw new ClubException("El valor del consumo no puede ser negativo");
        }

        if( pValor > fondos )
        {
            throw new ClubException("El socio no posee fondos suficientes para este consumo");
        }
        else
        {
            Factura nuevaFactura = new Factura( pNombre, pConcepto, pValor );
            facturas.add( nuevaFactura );
        }
    }

    public void agregarAutorizado( String pNombreAutorizado )
    {
        if (pNombreAutorizado == null || pNombreAutorizado.equals("")) {
            throw new ClubException("Nombre de autorizado inválido");
        }

        if( pNombreAutorizado.equals( darNombre( ) ) )
        {
            throw new ClubException("No puede agregar el socio como autorizado");
        }

        if( fondos == 0 )
        {
            throw new ClubException("El socio no tiene fondos para financiar un nuevo autorizado");
        }

        if( !existeAutorizado( pNombreAutorizado ) )
        {
            autorizados.add( pNombreAutorizado );
        }
        else
        {
            throw new ClubException("El autorizado ya existe");
        }
    }

    public void eliminarAutorizado( String pNombreAutorizado )
    {
        if (pNombreAutorizado == null || pNombreAutorizado.equals("")) {
            throw new ClubException("Nombre de autorizado inválido");
        }

        if(tieneFacturaAsociada( pNombreAutorizado )){
            throw new ClubException(pNombreAutorizado + " tiene una factura sin pagar");
        }

        boolean encontro = false;
        int numAutorizados = autorizados.size( );

        for( int i = 0; i < numAutorizados && !encontro; i++ )
        {
            String a = autorizados.get( i );
            if( a.equals( pNombreAutorizado ) )
            {
                encontro = true;
                autorizados.remove( i );
            }
        }

        if (!encontro) {
            throw new ClubException("No existe el autorizado");
        }
    }

    public void pagarFactura( int pIndiceFactura )
    {
        if (pIndiceFactura < 0 || pIndiceFactura >= facturas.size()) {
            throw new ClubException("Índice de factura inválido");
        }

        Factura factura = facturas.get( pIndiceFactura );
        if( factura.darValor( ) > fondos )
        {
            throw new ClubException("El socio no posee fondos suficientes para pagar esta factura");
        }
        else
        {
            fondos = fondos - factura.darValor( );
            facturas.remove( pIndiceFactura );
        }
    }

    public String toString( )
    {
        String socio = cedula + " - " + nombre;
        return socio;
    }
}
