package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.VariantesConfianza;

public class VariantesConfianzaExt {
	public VariantesConfianza varConfia;
	
	public VariantesConfianzaExt(VariantesConfianza varConfia)
	{
		this.varConfia = varConfia;
	}
	
    public String getReferenciaUnica() {
    	if(varConfia.getReferenciaUnica() == null)
    		return "";
        return varConfia.getReferenciaUnica();
    }
    
    public String getFechaEmision() 
    {
    	return Parser.shDate(varConfia.getFechaEmision());
    }
    
    public String getFechaPago() {
    	return Parser.shDate(varConfia.getFechaPago());
    }
    
    public String getImporteEmision() {
    	if(varConfia.getImporteEmision() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(varConfia.getImporteEmision());
    }
    
    public String getImportePago() {
    	if(varConfia.getImportePago() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(varConfia.getImportePago());
    }
    
    public String getInvRfc() {
    	if(varConfia.getInvRfc() == null)
    		return "";
        return varConfia.getInvRfc();
    }
    
    public String getImporteInvestigacion() {
    	if(varConfia.getImporteInvestigacion() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(varConfia.getImporteInvestigacion());
    }
    
    public String getFechaInvestigacion() {
    	return Parser.shDate(varConfia.getFechaInvestigacion());
    }

}
