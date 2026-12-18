/**
 * 
 */
package finanmadrid.dominio.regulatorios.eprc.carga;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;

/**
 * @author AMARROQUIN
 *
 * @param <T>
 */
public class EPRCValidadorConsumo<T> extends Validador<T> {

	
	
	private SiafaDAO siafaDAO;
	private Propietario propietario;
	

	public EPRCValidadorConsumo(SiafaDAO siafaDAO, Propietario propietario) {
		super();
		this.siafaDAO = siafaDAO;
		this.propietario = propietario;
	}

	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			FmatfTEstReservPrev bean = (FmatfTEstReservPrev) objetoAValidar;

			Long contrato = bean.getNumContrato();

			if(contrato == null) {
				throw new ValidationException("CONTRATO"+SEPARADOR + contrato + " Invalido");
			}
			
//			Long idPropietario = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatPropietario.idPropietario"), "to_number(numeroContrato) = ? ", contrato);
//			if (!propietario.getId().equals(idPropietario)) {
//				throw new ValidationException("CONTRATO"+ SEPARADOR +contrato+" no pertenece a "+propietario.name());
//			}
//			
			Long idTipoCartera = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatTiposCartera.idTipoCartera"), "to_number(numeroContrato) = ? ", contrato);
			if (!TipoCartera.CONSUMO.getId().equals(idTipoCartera)) {
				throw new ValidationException("CONTRATO"+SEPARADOR+ contrato +" no pertenece a cartera "+TipoCartera.CONSUMO.name());
			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+SEPARADOR+"Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	
}
