package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;

public class InfEconomicaFisicaExt 
{
	InfEconomicaFisica infEconFis = null;
	public InfEconomicaFisicaExt (InfEconomicaFisica infEconFis)
	{
		this.infEconFis = infEconFis;
	}
	public InfEconomicaFisica getInfEconFis() {
		return infEconFis;
	}
	public void setInfEconFis(InfEconomicaFisica infEconFis) {
		this.infEconFis = infEconFis;
	}	
	
    public String getEgresoBienRaiz() {
    	if(infEconFis.getEgresoBienRaiz() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(infEconFis.getEgresoBienRaiz());
    }

    public String getEgresoFijo() {
    	if(infEconFis.getEgresoFijo() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(infEconFis.getEgresoFijo());
    }

    public String getIngresoFijo() {
    	if(infEconFis.getIngresoFijo() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(infEconFis.getIngresoFijo());
    }
    
    public String getIngresoBienRaiz() {
    	if(infEconFis.getIngresoBienRaiz() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(infEconFis.getIngresoBienRaiz());
    }
    
    public String getOtroIngreso() {
    	if(infEconFis.getOtroIngreso() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(infEconFis.getOtroIngreso());
    }
    
    public String getIngresoOtroConcepto() {
    	if(infEconFis.getIngresoOtroConcepto() == null)
    		return "";
        return infEconFis.getIngresoOtroConcepto();
    }
    

    public String getIngresoBienRaizConcepto() {
    	if(infEconFis.getIngresoBienRaizConcepto() == null)
    		return "";
        return infEconFis.getIngresoBienRaizConcepto();
    }
    

    public String getPatrimonio() {
    	if(infEconFis.getPatrimonio() == null)
    		return "$ 0.00";
        return Parser.toFmtMoneda(infEconFis.getPatrimonio());
    }
    

    public String getPatrimonioConcepto() {
    	if(infEconFis.getPatrimonioConcepto() == null)
    		return "";
        return infEconFis.getPatrimonioConcepto();
    }
    

    public String getVehiculoSn() {
    	if(infEconFis.getVehiculoSn() == null)
    		return "";
    	if(infEconFis.getVehiculoSn().equals("S"))
    		return "SI";
    	return "NO";
    }
    

    public String getVehiculoModelo() {
    	if(infEconFis.getVehiculoModelo() == null)
    		return "";
        return infEconFis.getVehiculoModelo();
    }

    public String getTotalIngresos() {
    	Double totalIngresos = 0.0;
    	if(infEconFis.getIngresoFijo()!=null){
    		totalIngresos+=infEconFis.getIngresoFijo();
    	}
    	if(infEconFis.getOtroIngreso()!=null){
    		totalIngresos+=infEconFis.getOtroIngreso();
    	}
    	if(infEconFis.getIngresoBienRaiz()!=null){
    		totalIngresos+=infEconFis.getIngresoBienRaiz();
    	}
    	  return Parser.toFmtMoneda(totalIngresos);
    }
    
    
    public String getTotalEngresos() {
    	Double totalEngresos = 0.0;
    	if(infEconFis.getEgresoFijo()!=null){
    		totalEngresos+=infEconFis.getEgresoFijo();
    	}
    	if(infEconFis.getEgresoBienRaiz()!=null){
    		totalEngresos+=infEconFis.getEgresoBienRaiz();
    	}
    	  return Parser.toFmtMoneda(totalEngresos);
    }
    


    
}
