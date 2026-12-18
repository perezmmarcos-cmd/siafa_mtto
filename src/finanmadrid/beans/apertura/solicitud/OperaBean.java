package finanmadrid.beans.apertura.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.pojo.CotizacionesExt;
import finanmadrid.persistencia.ext.pojo.ProspectoOperacionesExt;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.ext.pojo.VariantesConfianzaExt;
import finanmadrid.persistencia.ext.pojo.VariantesExtraExt;
import finanmadrid.persistencia.ext.pojo.VehiculosExt;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.FmatfTCatFacturar;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.Vehiculos;

public class OperaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private ProspectoOperacionesExt prosOper = new ProspectoOperacionesExt(new ProspectoOperaciones());
	private CotizacionesExt cot;
	private VehiculosExt vehi = new VehiculosExt(new Vehiculos());
	private VariantesConfianzaExt varConfia = null;
	private FmatfTCatFacturar factura;
	private List<ResidenciaMovtosCotizacionExt> accs = new ArrayList<ResidenciaMovtosCotizacionExt>();
	private List<VariantesExtraExt> extPays = new ArrayList<VariantesExtraExt>();
	private List<RelPagoProveedor> pgsProveedor = new ArrayList<RelPagoProveedor>();
	private List<FmatfTRefPolizas> refsProveedor = new ArrayList<FmatfTRefPolizas>();
	
	public String getFacturado()
	{
		if(factura == null || factura.getDescripcion().equals("N"))
			return "";
		return Mensajes.messages.getMessage("facturado");
	}
	
	public String getDatosNivel(int nivel)
	{
		if(prosOper.getProsOper() == null || prosOper.getProsOper().getDatosPerNiveles() == null)
			return "";
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		return dpnDAO.getDNivel(prosOper.getProsOper().getDatosPerNiveles(), nivel);
	}
	
	public String getAsesor()
	{
		if(prosOper.getProsOper() == null || prosOper.getProsOper().getDatosPerNiveles() == null)
			return "";
		String asesor = getDatosNivel(5);
		if(Parser.isCad(asesor))
			return asesor;
		return getDatosNivel(4);
	}
	
	public String getNomProvAcc(int idAccesorioFinanciado)
	{
		String name = "";
		if(pgsProveedor == null)
			return name;
		try{
			CatProveedores prov = getCatProvAcc(idAccesorioFinanciado);
			if(prov == null || prov.getNombre() == null)
				return name;
			return prov.getNombre();	
		} catch(Exception e) {
			return "";
		}
	}
	
	public String getRfcProvAcc(int idAccesorioFinanciado)
	{
		String name = "";
		if(pgsProveedor == null)
			return name;
		try{
			CatProveedores prov = getCatProvAcc(idAccesorioFinanciado);
			if(prov == null || prov.getProvRfc() == null)
				return name;
			return prov.getProvRfc();	
		} catch(Exception e) {
			return "";
		}
	}
	
	public String getCtaProvAcc(int idAccesorioFinanciado)
	{
		if(pgsProveedor == null)
			return "";
		try{
			return getCatProvAcc(idAccesorioFinanciado).getNumCuenta();	
		} catch(Exception e) {
			return "";
		}
	}

	public String getBancoProvAcc(int idAccesorioFinanciado)
	{
		if(pgsProveedor == null)
			return "";
		try{
			return getCatProvAcc(idAccesorioFinanciado).getCatBancos().getDescripcion();	
		} catch(Exception e) {
			return "";
		}
	}
	
	private CatProveedores getCatProvAcc(int idAccesorioFinanciado)
	{
		for(RelPagoProveedor rpp : pgsProveedor)
		{
			if(rpp.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == idAccesorioFinanciado)
				return rpp.getId().getCatProveedores();
		}
		return null;
	}
	public List<ResidenciaMovtosCotizacionExt> getAccs() {
		return accs;
	}
	
	public void setAccs(List<ResidenciaMovtosCotizacionExt> accs) {
		this.accs = accs;
	}
	
	public String getAgencyCash()
	{	
		int aca[]={1,6,7,8};
		double monto = 0;
		for(ResidenciaMovtosCotizacionExt movto : accs)
		{
			for(int ia = 0; ia<aca.length; ia++)
			{
				if(movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado()
					== aca[ia] )
				{
					monto+= movto.getRsMovtoCot().getMonto();
					break;
				}		
			}
		}
		return Str.toMoneda(monto);
	}
	
	public ResidenciaMovtosCotizacionExt getAccTp(int tp)
	{	
		for(ResidenciaMovtosCotizacionExt movto : accs)//int i=0; i<accs.size(); i++)
		{
			if(movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == tp )
				return movto;
		}
		return new ResidenciaMovtosCotizacionExt( new ResidenciaMovtosCotizacion());
	}
	
	public double getMontoFinan()
	{	
		double res = 0;
		for(ResidenciaMovtosCotizacionExt movto : accs)
		{
			if(movto.getRsMovtoCot().getCatFormaLiquidacion().getIdFormaLiquidacion() == 1)
				res += movto.getRsMovtoCot().getMonto();
		}
		return res;
	}

	public String getToFinan()
	{	
		return Str.toMoneda(getMontoFinan());
	}
	public CotizacionesExt getCot() {
		return cot;
	}
	public void setCot(CotizacionesExt cot) {
		this.cot = cot;
	}
	public VehiculosExt getVehi() {
		return vehi;
	}
	public void setVehi(VehiculosExt vehi) {
		this.vehi = vehi;
	}
	public ProspectoOperacionesExt getProsOper() {
		return prosOper;
	}
	public void setProsOper(ProspectoOperacionesExt prosOper) {
		this.prosOper = prosOper;
	}
	public List<VariantesExtraExt> getExtPays() {
		return extPays;
	}
	public void setExtPays(List<VariantesExtraExt> extPays) {
		this.extPays = extPays;
	}
	public VariantesConfianzaExt getVarConfia() {
		return varConfia;
	}
	public void setVarConfia(VariantesConfianzaExt varConfia) {
		this.varConfia = varConfia;
	}

	public List<RelPagoProveedor> getPgsProveedor() {
		return pgsProveedor;
	}

	public void setPgsProveedor(List<RelPagoProveedor> pgsProveedor) {
		this.pgsProveedor = pgsProveedor;
	}

	public List<FmatfTRefPolizas> getRefsProveedor() {
		return refsProveedor;
	}

	public void setRefsProveedor(List<FmatfTRefPolizas> refsProveedor) {
		this.refsProveedor = refsProveedor;
	}

	public void setFactura(FmatfTCatFacturar factura) {
		this.factura = factura;
	}

	public FmatfTCatFacturar getFactura() {
		return factura;
	}
}
