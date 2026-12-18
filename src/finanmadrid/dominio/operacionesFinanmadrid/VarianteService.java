package finanmadrid.dominio.operacionesFinanmadrid;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.apertura.cotizador.VariantesForm;

/**
 * 
 * @author mchavez
 * @version 1.0.0, 12-02-2014
 */
public interface VarianteService {

	/**
	 * 
	 * @param vo
	 * @return
	 */
	public boolean chgVarias(ValueObject vo);
	
	public void iniVExtra(VariantesForm bean);
	
	public void iniVConfia(VariantesForm bean);
	
}
