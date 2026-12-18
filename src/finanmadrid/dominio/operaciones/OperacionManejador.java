package finanmadrid.dominio.operaciones;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class OperacionManejador extends SiafaManejador implements OperacionService {
	
	/*
	 * 	(non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.OperacionService#obtenerOperacion(java.lang.String)
	 */
	@Override
	public Long obtenerOperacion(String referencia) throws ValidationException,FinanMadridException {
		try {
			if (StringUtils.isEmpty(referencia)) {
				throw new ValidationException("error.validacion","Referancia vacia");
			}
			
			Long conteo = (Long) findUniqueByProperty(UniqueOperation.count(), "referenciaUnica", referencia, Operaciones.class);
//			List<Operaciones> lstOpe = (List<Operaciones>) findByProperty("referenciaUnica", referencia, Operaciones.class);
			if (conteo == null || conteo <= 0){
				throw new ValidationException("error.validacion","La referencia no tiene coincidencias en la BD");
			}
			if (conteo > 1) {
				throw new ValidationException("error.validacion","La referencia tiene mas de una coincidencia");
			}
			
			Long idOper = (Long) findUniqueByProperty(UniqueOperation.max("idOper"), "referenciaUnica", referencia, Operaciones.class);
			
			return idOper;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener operacion por referencia bancaria");
		}
	}
	
	
	
}
