/**
 * 
 */
package finanmadrid.dominio.credito;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.constantes.SiafaConstantes.Propietario;

/**
 * @author AMARROQUIN
 *
 * @param <T>
 */
public class CobranzaValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private Propietario propietario;
	

	public CobranzaValidador(SiafaDAO siafaDAO, Propietario propietario) {
		super();
		this.siafaDAO = siafaDAO;
		this.propietario = propietario;
	}

	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			RptCobranzaBean bean = (RptCobranzaBean) objetoAValidar;

			Long contrato = bean.getContrato();

			if(contrato == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR +bean.getContrato() + " Invalido");
			}
			
//			Long idProsOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25) ", idOper);
//			
//			if(idProsOper == null) {
//				throw new ValidationException("CONTRATO -  No pertenece a la cartera viva");
//			}
			
//			Long idPropietario = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatPropietario.idPropietario"), "to_number(numeroContrato) = ? ", contrato);
//			
//			List<Long> ids = Arrays.asList(propietario.getClavesCatalogo());
//			if (!ids.contains(idPropietario)) {
//				throw new ValidationException("CONTRATO"+ SEPARADOR +bean.getContrato()+" no pertenece a "+propietario.name());
//			}

			
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR +"Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	
}
