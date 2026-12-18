/**
 * 
 */
package finanmadrid.forms.procesos.wfSeguimiento;

import java.util.List;
import java.util.regex.Matcher;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.CargaSeguimientoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTBitacoraSeguimOper;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author mperez
 *
 * @param <T>
 */
public class CargaSeguimientoValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private FilterService filterService;
	

	public CargaSeguimientoValidador(SiafaDAO siafaDAO, FilterService filterService) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
	}

	
	@SuppressWarnings("unchecked")
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			CargaSeguimientoBean bean = (CargaSeguimientoBean) objetoAValidar;

			String contrato = "";
			contrato = Parser.lpad(bean.getContrato().trim(), '0', 13);

			Long idOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("idOper"), "numeroContrato = ? ", contrato);
			

			if(idOper == null) {
				throw new ValidationException("CONTRATO - "+bean.getContrato().trim()+" Invalido");
			}

			Long idProsOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25) ", idOper);
			
			if(idProsOper == null){
				throw new ValidationException("CONTRATO - "+bean.getContrato().trim()+ " No pertenece a la cartera viva");
			}
						
			List<FmatfTBitacoraSeguimOper> fmatfTBitacoraSeguimOper = (List<FmatfTBitacoraSeguimOper>) siafaDAO.findByProperties(FmatfTBitacoraSeguimOper.class, "NUMERO_CONTRATO = ?", bean.getContrato().trim());
			
			if(!fmatfTBitacoraSeguimOper.isEmpty()) {
				throw new ValidationException("CONTRATO - "+bean.getContrato()+" ya fue registrado en sistema "+ idOper);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL - Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	/**
	 * en caso de true el formato es correcto [dd/mm/yyyy] de lo contrario false
	 * @param dato
	 * @return
	 */
	private boolean validaFormatoFecha(String dato){
	      boolean resultado= false;
	      java.util.regex.Pattern p = java.util.regex.Pattern.compile("[0-9]{2}/[0-9]{2}/[0-9]{4}");
	      Matcher m = p.matcher(dato);
	      if (m.find())
	        resultado = true;
	      return resultado; 
	}
	
	
}
