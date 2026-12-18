package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;

public class InfEconomicaMoralExt  
{
      private InfEconomicaMoral infEcon = null;
      
      public InfEconomicaMoralExt(InfEconomicaMoral infEcon)
      {
            this.infEcon = infEcon;
      }
          
    public String getNumEmpleados() {
            if(infEcon.getNumEmpleados() == null)
                  return "0";
            return infEcon.getNumEmpleados().toString();
    }
    
    public String getActivo() {
            if(infEcon.getActivo() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getActivo());
    }
    
    public String getPasivo() {
            if(infEcon.getPasivo() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getPasivo());
    }

    public String getDeudores() {
            if(infEcon.getDeudores() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getDeudores());
    }
    
    public String getAcredores() {
            if(infEcon.getAcredores() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getAcredores());
    }
    
    public String getCapitalSocial() {
            if(infEcon.getCapitalSocial() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getCapitalSocial());
    }

    public String getCapitalContable() {
            if(infEcon.getCapitalContable() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getCapitalContable());
    }

    public String getFacturacionUltimoMes() {
            if(infEcon.getFacturacionUltimoMes() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getFacturacionUltimoMes());
    }

    public String getFacturacionUltimoEjercicio() {
            if(infEcon == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getFacturacionUltimoEjercicio());
    }

    public String getUtilidadUltimoEjercicio() {
            if(infEcon.getUtilidadUltimoEjercicio() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getUtilidadUltimoEjercicio());
    }
    
    public String getGiro()
    {
      if(infEcon == null || infEcon.getCatClavesBanxico() == null || 
            infEcon.getCatClavesBanxico().getNombreBanxico() == null)
            return "";
      return infEcon.getCatClavesBanxico().getNombreBanxico();   
    }
    
    
    public String getActivoCirculanteExt() {
            if(infEcon.getActivoCirculante() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getActivoCirculante());
    }
    
    public String getFijoExt() {
            if(infEcon.getActivoFijo() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getActivoFijo());
    }
    
    public String getPasivoLargoPlazoExt() {
            if(infEcon.getPasivoLargoPlazo() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getPasivoLargoPlazo());
    }
    
    public String getPasivoCortoPlazoExt() {
            if(infEcon.getPasivoCortoPlazo() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getPasivoCortoPlazo());
    }
    
    public String getProveedoresExt() {
            if(infEcon.getProveedores() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getProveedores());
    }
    
    public String getOtrosPasivosExt() {
            if(infEcon.getOtrosPasivos() == null)
                  return "$ 0.00";
            return Parser.toFmtMoneda(infEcon.getOtrosPasivos());
    }
    
    public String getTotalEngresos() {
    	Double totalEngresos = 0.0;
    	if(infEcon.getActivoFijo()!=null){
    		totalEngresos+=infEcon.getActivoFijo();
    	}
    	if(infEcon.getOtrosPasivos()!=null){
    		totalEngresos+=infEcon.getOtrosPasivos();
    	}
    	  return Parser.toFmtMoneda(totalEngresos);
    }
    
    public String getTotalActivo() {
    	double total=0.0; 
        if(infEcon.getActivoFijo() != null){
        	total += infEcon.getActivoFijo();
        }
        if(infEcon.getActivoCirculante() != null){
        	total += infEcon.getActivoCirculante();
        }
        return Parser.toFmtMoneda(total);
    }
    
    
    public String getTotalPasivo() {
    	double total=0.0; 
        if(infEcon.getPasivoCortoPlazo() != null){
        	total += infEcon.getPasivoCortoPlazo();
        }
        if(infEcon.getPasivoLargoPlazo() != null){
        	total += infEcon.getPasivoLargoPlazo();
        }
        return Parser.toFmtMoneda(total);
    }

	public InfEconomicaMoral getInfEcon() {
		return infEcon;
	}

	public void setInfEcon(InfEconomicaMoral infEcon) {
		this.infEcon = infEcon;
	}
    
  
    
}
