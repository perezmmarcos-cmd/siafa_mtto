/**
 * 
 */
package finanmadrid.dominio.regulatorios.calificacion.carga;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.regulatorios.CalificacionCarteraBean;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * @author AMARROQUIN
 *
 * @param <T>
 */
public class CalificacionCarteraValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private TipoCartera tipoCartera;
	

	public CalificacionCarteraValidador(SiafaDAO siafaDAO, TipoCartera tipoCartera) {
		super();
		this.siafaDAO = siafaDAO;
		this.tipoCartera = tipoCartera;
	}

	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			CalificacionCarteraBean bean = (CalificacionCarteraBean) objetoAValidar;

			Long idOper = bean.getIdOper();

			if(idOper == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + bean.getIdOper() + " Invalido");
			}
			
			Long idTipoCartera = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatTiposCartera.idTipoCartera"), "idOper = ? ", idOper);
			if (!tipoCartera.getId().equals(idTipoCartera)) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + idOper +" no pertenece a cartera "+tipoCartera.name());
			}


//			Long idProsOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25) ", idOper);
//			
//			if(idProsOper == null) {
//				throw new ValidationException("CONTRATO"+ SEPARADOR + "No pertenece a la cartera viva");
//			}
			
//			Long idPropietario = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatPropietario.idPropietario"), "idOper = ? ", idOper);
//			if (Propietario.FINANMADRID.getId().equals(idPropietario)) {
//				throw new ValidationException("CONTRATO"+ SEPARADOR + "+bean.getContrato().trim()+" no pertenece a FINANMADRID");
//			}

			
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	
}
