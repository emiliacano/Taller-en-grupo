package club;
import java.util.ArrayList;
import club.Socio.Tipo;

/**
 * Clase que modela un club.
 */
public class Club
{
    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    public final static int MAXIMO_VIP = 3;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------

    private ArrayList<Socio> socios;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    public Club( )
    {
        socios = new ArrayList<Socio>( );
    }

    // -----------------------------------------------------------------
    // Métodos
    // -----------------------------------------------------------------

    public ArrayList<Socio> darSocios( )
    {
        return socios;
    }

    public void afiliarSocio( String pCedula, String pNombre, Tipo pTipo )
    {
        Socio s = buscarSocio( pCedula );

        if( pTipo == Tipo.VIP && contarSociosVIP( ) == MAXIMO_VIP )
        {
            throw new ClubException("El club en el momento no acepta más socios VIP");
        }

        if( s == null )
        {
            Socio nuevoSocio = new Socio( pCedula, pNombre, pTipo );
            socios.add( nuevoSocio );
        }
        else
        {
            throw new ClubException("El socio ya existe");
        }
    }

    public Socio buscarSocio( String pCedulaSocio )
    {
        Socio elSocio = null;

        boolean encontre = false;
        int numSocios = socios.size( );
        for( int i = 0; i < numSocios && !encontre; i++ )
        {
            Socio s = socios.get( i );
            if( s.darCedula( ).equals( pCedulaSocio ) )
            {
                elSocio = s;
                encontre = true;
            }
        }

        return elSocio;
    }

    public int contarSociosVIP( )
    {
        int conteo = 0;
        for( Socio socio : socios )
        {
            if( socio.darTipo( ) == Tipo.VIP )
            {
                conteo++;
            }
        }
        return conteo;
    }

    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) {
            throw new ClubException("No existe socio");
        }

        ArrayList<String> autorizados = new ArrayList<String>( );
        autorizados.add( s.darNombre( ) );
        autorizados.addAll( s.darAutorizados( ) );

        return autorizados;
    }

    public void agregarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) {
            throw new ClubException("No existe socio");
        }
        s.agregarAutorizado( pNombreAutorizado );
    }

    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) {
            throw new ClubException("No existe socio");
        }
        s.eliminarAutorizado( pNombreAutorizado );
    }

    public void registrarConsumo( String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) {
            throw new ClubException("No existe socio");
        }
        s.registrarConsumo( pNombreCliente, pConcepto, pValor );
    }

    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("No existe socio");
        }
        return s.darFacturas( );
    }

    public void pagarFacturaSocio( String pCedulaSocio, int pFacturaIndice )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) {
            throw new ClubException("No existe socio");
        }
        s.pagarFactura( pFacturaIndice );
    }

    public void aumentarFondosSocio( String pCedulaSocio, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) {
            throw new ClubException("No existe socio");
        }
        s.aumentarFondos( pValor );
    }

    // -----------------------------------------------------------------
    // Métodos de Extensión
    // -----------------------------------------------------------------

    /**
     * Extensión 1:
     * Total de consumos (suma valores de facturas) del socio por cédula.
     */
    public double metodo1( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new ClubException("No existe socio");
        }

        double total = 0;
        ArrayList<Factura> facturas = s.darFacturas( );

        for( int i = 0; i < facturas.size( ); i++ )
        {
            total += facturas.get(i).darValor();
        }

        return total; // si no tiene consumos, queda 0
    }

    /**
     * Extensión 2:
     * Verifica si se puede eliminar el socio según las reglas.
     */
    public String metodo2( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );

        if( s == null )
        {
            return "No existe socio";
        }

        if( s.darTipo( ) == Tipo.VIP )
        {
            return "No se puede eliminar: socio VIP";
        }

        if( s.darFacturas( ).size( ) > 0 )
        {
            return "No se puede eliminar: tiene facturas pendientes";
        }

        if( s.darAutorizados( ).size( ) > 1 )
        {
            return "No se puede eliminar: tiene más de un autorizado";
        }

        return "Se puede eliminar";
    }
}
