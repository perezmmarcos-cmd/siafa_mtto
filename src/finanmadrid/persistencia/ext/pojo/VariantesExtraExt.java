package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.VariantesExtra;

public class VariantesExtraExt {
	public VariantesExtra varExt = null;
	
	public VariantesExtraExt(VariantesExtra varExt)
	{
		this.varExt = varExt;
	}
	
	public String getImportePago() 
	{
		if(varExt.getImportePago() == null)
			return "$ 0.00";
        return Parser.toFmtMoneda(varExt.getImportePago());
    }
    public String getFechaPago() 
    {
    	return Parser.shDate(AmortizaDeco.getExige(varExt));
    }
    public Long getMensualidad()
    {
    	return varExt.getId().getNumeroPago() + 1;
    }
}
