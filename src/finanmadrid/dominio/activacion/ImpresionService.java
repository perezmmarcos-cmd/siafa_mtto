package finanmadrid.dominio.activacion;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.forms.activacion.SegRepreForm;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public interface ImpresionService extends ActivacionBaseService {

	public abstract void validate(SegRepreForm bean);

	/**
	 * bean
	 */
	public abstract void center(ActivacionForm bean)throws Exception;

	/**
	 * 
	 * @param bean
	 * @throws UserException 
	 */
//	public abstract void actOper(ActivacionForm bean) throws FinanMadridException ;

	public abstract List<VwMenuActiva> mkListOperAct(ActivacionForm bean);

	public abstract void mkDateSign(ActivacionForm bean);

	/**
	 * Valida esatus permitido para generar contrato
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarEstatus(Long idProsOper) throws FinanMadridException, ValidationException;
	
	/**
	 * Valida rango permitido en fecha firma
	 * 
	 * @param date
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void validarRangoFechaFirma(Date date) throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @param date
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public String validarRangoFechaFirmaImpresion(Date date) throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarCarteraFisicosActividadEmpresarial(final Long idProsOper) throws FinanMadridException;

	public void generarReferencia(Long idOper);
}