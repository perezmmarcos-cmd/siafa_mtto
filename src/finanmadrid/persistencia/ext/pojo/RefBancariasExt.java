package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.RefBancarias;

public class RefBancariasExt {
	private RefBancarias refBancaria = null;

	public RefBancariasExt(RefBancarias refBancaria)
	{
		this.refBancaria = refBancaria;
	}
	public RefBancarias getRefBancaria() {
		return refBancaria;
	}

	public void setRefBancaria(RefBancarias refBancaria) {
		this.refBancaria = refBancaria;
	}

	public String getBanco()
	{
		if(refBancaria.getCatBancos() == null)
			return "";
		return refBancaria.getCatBancos().getDescripcion();
	}

    public String getNumCuenta() {
    	if(refBancaria.getNumCuenta() == null)
    		return "";
        return refBancaria.getNumCuenta();
    }
    
    public String getDepositoUltMes() {
    	if(refBancaria.getDepositoUltMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getDepositoUltMes());
    }
    
    public String getDepositoPenMes() {
    	if(refBancaria.getDepositoPenMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getDepositoPenMes());
    }
    
    public String getDepositoAntMes() {
    	if(refBancaria.getDepositoAntMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getDepositoAntMes());
    }

    public String getRetiroUltMes() {
    	if(refBancaria.getRetiroUltMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getRetiroUltMes());
    }

    public String getRetiroPenMes() {
    	if(refBancaria.getRetiroPenMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getRetiroPenMes());
    }
    
    public String getRetiroAntMes() {
    	if(refBancaria.getRetiroAntMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getRetiroAntMes());
    }

    public String getPromedioUltMes() {
    	if(refBancaria.getPromedioUltMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getPromedioUltMes());
    }
    
    public String getPromedioPenMes() {
    	if(refBancaria.getPromedioPenMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getPromedioPenMes());
    }
    
    public String getPromedioAntMes() {
    	if(refBancaria.getPromedioAntMes() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(refBancaria.getPromedioAntMes());
    }
}
