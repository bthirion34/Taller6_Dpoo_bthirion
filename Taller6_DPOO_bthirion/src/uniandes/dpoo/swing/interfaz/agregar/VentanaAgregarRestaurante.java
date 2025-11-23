package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import uniandes.dpoo.swing.interfaz.principal.VentanaPrincipal;

@SuppressWarnings("serial")
public class VentanaAgregarRestaurante extends JFrame
{
    
    private PanelEditarRestaurante panelDetalles;

    
    private PanelBotonesAgregar panelBotones;

    
    private PanelMapaAgregar panelMapa;

    
    private VentanaPrincipal ventanaPrincipal;

    public VentanaAgregarRestaurante( VentanaPrincipal principal )
    {
        this.ventanaPrincipal = principal;
        setLayout( new BorderLayout( ) );

        
        panelMapa = new PanelMapaAgregar();
        add( panelMapa, BorderLayout.NORTH );

        
        panelDetalles = new PanelEditarRestaurante();
        add( panelDetalles, BorderLayout.CENTER );
        panelBotones = new PanelBotonesAgregar( this );
        add( panelBotones, BorderLayout.SOUTH );

        
        pack( );
        setLocationRelativeTo( null );
        setDefaultCloseOperation( DISPOSE_ON_CLOSE );
        setResizable( false );
    }

    
    public void agregarRestaurante( )
    {
    	String nombre = panelDetalles.getNombre();
    	
        boolean visitado = panelDetalles.getVisitado();
        int calificacion = panelDetalles.getCalificacion();
        int[] coords = panelMapa.getCoordenadas();
        int x = coords[0];
        int y = coords[1];
        
        ventanaPrincipal.agregarRestaurante( nombre, calificacion, x, y, visitado );
        dispose();
    }

    
    public void cerrarVentana( )
    {
        dispose( );
    }

}