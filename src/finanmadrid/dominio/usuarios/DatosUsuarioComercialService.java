package finanmadrid.dominio.usuarios;

import java.util.List;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.comercial.DatosUsuarioComercialForm;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * 
 * @author amarroqu
 *
 */
public interface DatosUsuarioComercialService {
	
	public void cargaDatosUsuario(Object obj, boolean guarda) throws FinanMadridException ;
	public void asignaCombosEC(Object obj);
	public void asignaComboDependencia(Object obj) throws FinanMadridException ;
	public void asignaTarifas(Object obj);
	public void cargaCombos(DatosUsuarioComercialForm forma) throws FinanMadridException ;
	public void mkLevels(Nivelable bean, DatosPerNiveles dpn) throws FinanMadridException ;
	public void cargaRamosAsignado(DatosUsuarioComercialForm forma) throws FinanMadridException ;
	public void cargaRamosDisponibles(DatosUsuarioComercialForm forma) throws FinanMadridException;
	public void llenaDatosPerNivel(DatosUsuarioComercialForm  obj)throws FinanMadridException;
	public List<ClaveDescripcion> consultarCatalogoNivelTodos(final NivelesVentas nivelesVentas, final Long... idNivel) throws FinanMadridException ;
	public void guardaDatos (DatosUsuarioComercialForm  obj)throws FinanMadridException;
}
