package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;

public class ResidenciaMovtosCotizacionExt 
{
	private ResidenciaMovtosCotizacion rsMovtoCot = null;

	public ResidenciaMovtosCotizacionExt( ResidenciaMovtosCotizacion  rsMovtoCot )
	{
		this.rsMovtoCot = rsMovtoCot;
	}
	
	public ResidenciaMovtosCotizacion getRsMovtoCot() 
	{
		return rsMovtoCot;
	}

	public void setRsMovtoCot(ResidenciaMovtosCotizacion rsMovtoCot) 
	{
		this.rsMovtoCot = rsMovtoCot;
	}
	
	public String getAccName()
	{
		if(rsMovtoCot == null || rsMovtoCot.getId() == null || rsMovtoCot.getId().getCatOpcionesAccesorios() ==null ||
				rsMovtoCot.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados()== null)
			return "";
		return rsMovtoCot.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion();
	}

	public String getMonto()
	{
		if(rsMovtoCot==null || rsMovtoCot.getMonto()==null)
			return "$ 0.00";
		return Parser.toFmtMoneda(rsMovtoCot.getMonto());	
	}
	
	public String getMontoSeg()
	{
		if(rsMovtoCot==null || rsMovtoCot.getMonto()==null)
			return "0.00";
		return rsMovtoCot.getMonto().toString();	
	}
	public String getFinan()
	{
		if(rsMovtoCot.getCatFormaLiquidacion() == null || rsMovtoCot.getCatFormaLiquidacion().getIdFormaLiquidacion()== null )
			return "";
		if(rsMovtoCot.getCatFormaLiquidacion().getIdFormaLiquidacion() == 1)
			return "SI";
		return "NO";
	}
}
