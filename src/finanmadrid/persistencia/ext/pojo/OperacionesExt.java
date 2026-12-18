package finanmadrid.persistencia.ext.pojo;

import java.text.SimpleDateFormat;

import finanmadrid.persistencia.pojo.Operaciones;

public class OperacionesExt 
{
	private Operaciones oper = null;
	private SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	public OperacionesExt(Operaciones oper)
	{
		this.oper = oper;
	}	
	public String getIdProsOper() {
		if(oper.getProspectoOperaciones().getIdProsOper() == null)
			return "";
		return oper.getProspectoOperaciones().getIdProsOper().toString();
	}

	public String getNumeroContrato() {
		if(oper.getNumeroContrato() == null)
			return "";
		return oper.getNumeroContrato();
	}

	public String getPolizaAuto() 
	{
		if(oper.getPoliza() == null)
			return "";
		return oper.getPoliza();
	}

	public String getPolizaVida() 
	{	
		return "";
	}
	public String getFechaActivacion() {
		if(oper.getFechaActivacion() == null)
			return "";
		return sFormat.format(oper.getFechaActivacion());
	}
	public String getFechaFirma() {
		if(oper.getFechaFirma() == null)
			return "";
		return sFormat.format(oper.getFechaFirma());
	}
	public String getFechaPago() {
		if(oper.getFechaPago() == null)
			return "";
		return sFormat.format(oper.getFechaPago());
	}

	public String getReferenciaUnica() {
		if(oper.getReferenciaUnica() == null)
			return "";
		return oper.getReferenciaUnica();
	}
}
