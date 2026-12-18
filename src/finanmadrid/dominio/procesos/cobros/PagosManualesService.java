package finanmadrid.dominio.procesos.cobros;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.cobros.PagosManualesForm;

public interface PagosManualesService {

	public void cargarArchivoCobros(String nombreArchivo, InputStream contenido, Long idUsuario,PagosManualesForm forma) 
	throws FinanMadridException, ValidationException;
	
}
