package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class PanelEditarRestaurante extends JPanel
{
    
    private JTextField txtNombre;

    
    private JComboBox<String> cbbCalificacion;

    
    private JComboBox<String> cbbVisitado;

    public PanelEditarRestaurante( )
    {
    	setLayout(new GridLayout(3, 1, 5, 5));
    	
        
    	JPanel lineaNombre = new JPanel(new FlowLayout(FlowLayout.LEFT));
    	lineaNombre.add(new JLabel("Nombre : "));
    	txtNombre = new JTextField(15);
        lineaNombre.add(txtNombre);
        

        
        JPanel lineaCalif = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lineaCalif.add(new JLabel("Calificación : "));
    	cbbCalificacion = new JComboBox<>( new String[]{ "1", "2", "3", "4", "5" } );
    	cbbCalificacion.setPrototypeDisplayValue("  5  ");
    	lineaCalif.add(cbbCalificacion);
        

        
        JPanel lineaVisitado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lineaVisitado.add(new JLabel("Visitado : "));
        cbbVisitado = new JComboBox<>( new String[]{ "Sí", "No" } );
        cbbVisitado.setPrototypeDisplayValue("  No  ");
        lineaVisitado.add(cbbVisitado);
        


        
        add(lineaNombre);
        add(lineaCalif);
        add(lineaVisitado);

    }

    
    public boolean getVisitado( )
    {
    	String visi = (String) cbbVisitado.getSelectedItem();
        return "Sí".equals( visi );
    }

    
    public int getCalificacion( )
    {
        String calif = ( String )cbbCalificacion.getSelectedItem( );
        return Integer.parseInt( calif );
    }

    
    public String getNombre( )
    {
    	return txtNombre.getText().trim();
    }
}