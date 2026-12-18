/**
 * 
 */
package finanmadrid.dominio.regulatorios.eprc.carga;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.reportes.CargaEPRCComercialBean;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * @author AMARROQUIN
 *
 * @param <T>
 */
public class EPRCValidadorComercial<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private Propietario propietario;
	

	public EPRCValidadorComercial(SiafaDAO siafaDAO, Propietario propietario) {
		super();
		this.siafaDAO = siafaDAO;
		this.propietario = propietario;
	}

	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			CargaEPRCComercialBean bean = (CargaEPRCComercialBean) objetoAValidar;

			Long idOper = bean.getIdOper();

			if(idOper == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + bean.getIdOper() + " Invalido");
			}
			
			Long idPropietario = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatPropietario.idPropietario"), "idOper = ? ", idOper);
			if (!propietario.getId().equals(idPropietario)) {
				throw new ValidationException("CONTRATO"+ SEPARADOR+bean.getIdOper()+" no pertenece a "+propietario.name());
			}
			
			Long idTipoCartera = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatTiposCartera.idTipoCartera"), "idOper = ? ", idOper);
			if (!TipoCartera.COMERCIAL.getId().equals(idTipoCartera)) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + idOper +" no pertenece a cartera "+TipoCartera.COMERCIAL.name());
			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR +"Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	
}
