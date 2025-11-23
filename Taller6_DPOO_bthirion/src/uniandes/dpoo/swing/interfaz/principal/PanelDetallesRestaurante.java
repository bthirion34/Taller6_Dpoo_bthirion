package uniandes.dpoo.swing.interfaz.principal;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelDetallesRestaurante extends JPanel
{
    
    private JLabel labNombre;

    
    private JLabel labCalificacion;

    
    private JCheckBox chkVisitado;

    public PanelDetallesRestaurante( )
    {
    	setLayout( new GridLayout( 3, 1, 5, 3) );
        
    	JPanel lineaNombre = new JPanel(new FlowLayout(FlowLayout.LEFT));
    	lineaNombre.add(new JLabel("Nombre : "));
        labNombre = new JLabel();
        lineaNombre.add(labNombre);
        add(lineaNombre);
        
        
        JPanel lineaCalif = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lineaCalif.add(new JLabel("Calification : "));
        labCalificacion = new JLabel();
        lineaCalif.add(labCalificacion);
        add(lineaCalif);

        
        JPanel lineaVisitado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lineaVisitado.add(new JLabel("Visitado : "));
        chkVisitado = new JCheckBox();
        chkVisitado.setEnabled( false );
        lineaVisitado.add( chkVisitado );
        add(lineaVisitado);

    }

    
    private void actualizarRestaurante( String nombre, int calificacion, boolean visitado )
    {
    	labNombre.setText( nombre );
        labCalificacion.setIcon( buscarIconoCalificacion( calificacion ) );
        chkVisitado.setSelected( visitado );
    }

    
    public void actualizarRestaurante( Restaurante r )
    {
        this.actualizarRestaurante( r.getNombre( ), r.getCalificacion( ), r.isVisitado( ) );
    }

    
    private ImageIcon buscarIconoCalificacion( int calificacion )
    {
        String imagen = "./imagenes/stars" + calificacion + ".png";
        return new ImageIcon( imagen );
    }
}