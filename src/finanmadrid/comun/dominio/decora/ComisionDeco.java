package finanmadrid.comun.dominio.decora;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.comision.PagoComisionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.VwPagoComisiones;

public class ComisionDeco 
{	
	public String getContrato(VwPagoComisiones pago)
	{
		if(pago.getPagoComisiones() == null || pago.getPagoComisiones().getRelComisionistaOperaciones() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getOperaciones() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getOperaciones().getNumeroContrato() == null)
			return "";
		return pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getOperaciones().getNumeroContrato();
	}
	
	public double getImportePago(VwPagoComisiones pago)
	{
		if(pago.getPagoComisiones()== null)
			return 0;
		PagoComisionBean bean = new PagoComisionBean();
		bean.setPagoComisiones(pago.getPagoComisiones());
		return bean.getImporte();
	}
	
	public String getNumCuenta(VwPagoComisiones pago)
	{
		if(pago.getPagoComisiones() == null || pago.getPagoComisiones().getRelComisionistaOperaciones() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getNumCuenta() == null)
			return "";
		return pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getNumCuenta();
	}
	
	public String getCveBanco(VwPagoComisiones pago)
	{
		if(pago.getPagoComisiones() == null || pago.getPagoComisiones().getRelComisionistaOperaciones() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getCatBancos() == null || 
			pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getCatBancos().getCveBanco() == null)
			return "";
		return pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getCatBancos().getCveBanco();
	}
	
	public String register(VwPagoComisiones pago, Long bank)
	{
		return 
//			DataHard.getParamStr("PAGO_PROV_FINAN") + 
				ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN) +
			Parser.lpad(getNumCuenta(pago), ' ', 18) + 
			(bank.equals(DataHard.BANCOMER) ? "" : getCveBanco(pago)) + 
			Parser.lpad(Parser.toInt(getImportePago(pago)) + "",'0',13) + "." + 
			Parser.rpad(Parser.getDecimal(getImportePago(pago)) + "",'0',2) +
			Parser.strQuitaCarac(Parser.fitSubstring("OP" + getContrato(pago) + 
			Decora.getFullName(pago.getVwClientesProspecto()), 30)) + 
			(bank.equals(DataHard.BANCOMER) ? "" : "40");
	}
}
