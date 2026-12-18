package finanmadrid.comun.dominio.decora;

import java.util.Date;

import finanmadrid.beans.cobranza.RptCobrable;
import finanmadrid.beans.cobranza.RptCobrableSaldable;
import finanmadrid.beans.cobranza.RptDataCobrable;
import finanmadrid.beans.cobranza.RptDataCobrableId;
import finanmadrid.beans.cobranza.RptPenaCobrable;
import finanmadrid.beans.cobranza.RptSaldable;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlCobranzaResume;
import finanmadrid.persistencia.pojo.SqlCobranzaResumeData;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaCobranza;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.VwStatCobranza;
import finanmadrid.persistencia.pojo.VwStatCobranzaCarte;
import finanmadrid.persistencia.pojo.VwStatCobranzaCom;
import finanmadrid.persistencia.pojo.VwStatCobranzaData;

public class CobranzaDeco 
{
	public static String getCartera(Object carte)
	{
		Cartera ct = null;
		if(carte instanceof VwStatCobranzaCom && ((VwStatCobranzaCom)carte).getId() != null)
			ct = ((VwStatCobranzaCom)carte).getId().getCartera();
		if(carte instanceof VwStatCobranzaCarte)
			ct = ((VwStatCobranzaCarte)carte).getCartera();
		if(ct == null || ct.getDescripcion() == null)
			return "";
		return ct.getDescripcion();
	}
	
	public static String getNombre(VwConsultaCobranza carte)
	{
		if(carte.getId() != null && carte.getId().getVwClientesProspecto() != null && 
			Parser.isCad(carte.getId().getVwClientesProspecto().getNombre()))
			return carte.getId().getVwClientesProspecto().getNombre();
		return "";
	}
	
	public static String getPaterno(VwConsultaCobranza carte)
	{
		if(carte.getId() != null && carte.getId().getVwClientesProspecto() != null && 
			Parser.isCad(carte.getId().getVwClientesProspecto().getNombre()))
			return carte.getId().getVwClientesProspecto().getPaterno();
		return "";	
	}
	
	public static String getMaterno(VwConsultaCobranza carte)
	{
		if(carte.getId() != null && carte.getId().getVwClientesProspecto() != null && 
			Parser.isCad(carte.getId().getVwClientesProspecto().getNombre()))
			return carte.getId().getVwClientesProspecto().getMaterno();
		return "";
	}
	
	public static String getRecsImpa(Object vo)
	{
		if(vo == null)
			return "0";
		Long impas = 0L;
		if(vo instanceof Long)
			impas = (Long)vo;
		if(vo instanceof VwConsultaCobranza && ((VwConsultaCobranza)vo).getSaldosImpagados() != null && 
			((VwConsultaCobranza)vo).getSaldosImpagados().getRecibosImpagados() != null )
			impas = ((VwConsultaCobranza)vo).getSaldosImpagados().getRecibosImpagados().longValue();
		return impas + "";
	}
	
	public static Double getContrato(Object vo)
	{
		if(vo == null)
			return null;
		Operaciones oper = null;
		if(vo instanceof VwConsultaCobranza && ((VwConsultaCobranza)vo).getId().getDetalleCartera() != null && ((VwConsultaCobranza)vo).getId().getDetalleCartera().getId() != null) 
		{
			oper = ((VwConsultaCobranza)vo).getId().getDetalleCartera().getId().getOperaciones();
		}
		if(vo instanceof RptDataCobrableId && ((RptDataCobrableId)vo).getId() != null && ((RptDataCobrableId)vo).getId().getAmortizaciones() != null )
		{
			oper = ((RptDataCobrableId)vo).getId().getAmortizaciones().getId().getOperaciones();
		}
		if(oper == null || oper.getNumeroContrato() == null)
		{
			return null;
		}
		return Parser.mkDouble(oper.getNumeroContrato());
	}

	public static String getUltimoCobro(RptDataCobrable cobra)
	{
		if(cobra.getUltimoPago() == null)
			return "";
		return Parser.shDate(cobra.getUltimoPago());
	}
/*empresa que hizo el seguimiento
	public static String getEmpresasNext(RptDataCobrable cobra)
	{
		if(cobra == null || cobra.getId() == null || cobra.getId().getVwClientesProspecto() == null || 
			cobra.getId().getVwClientesProspecto().getIdProsOper() == null)
		{
			return "";
		}
		BaseSegVehicleExtDAO bsvdao = new BaseSegVehicleExtDAO();
		RelDetalleCartera rco = bsvdao.findByIdPO(cobra.getId().getVwClientesProspecto().getIdProsOper());
		if(rco == null || rco.getEmpresasCartera() == null || 
			rco.getEmpresasCartera().getNombre() == null)
		{
			return "";
		}
		return rco.getEmpresasCartera().getNombre();
	}
*/
	public static String getEmpresasCartera(Object cobra)
	{
		EmpresasCartera ec = null;
		if(cobra instanceof RptDataCobrable)
		{
			ec = ((RptDataCobrable)cobra).getEmpresasCartera();
		}
		if(cobra instanceof VwStatCobranzaCom && ((VwStatCobranzaCom)cobra).getId() != null )
		{
			ec = ((VwStatCobranzaCom)cobra).getId().getEmpresasCartera();
		}
		if(ec == null || ec.getNombre() == null )
		{
			return "";
		}
		return ec.getNombre();
	}

	public static String getCobrador(SqlCobranzaResume cobra)
	{
		if(cobra == null)
			return "";
		return getCobrador(cobra.getCobradores());
	}
	
	public static String getCobrador(RptDataCobrable cobra)
	{
		if(cobra == null)
			return "";
		return getCobrador(cobra.getCobradores());
	}
	
	public static String getCobrador(Cobradores cobra)
	{
		if(cobra == null || cobra.getCatUsuarios() == null || cobra.getCatUsuarios().getUsuario() == null)
			return "";
		return cobra.getCatUsuarios().getUsuario();
	}

	public static Double getPerCarte(RptCobrableSaldable stc)
	{
		Double den = getSaldo((RptSaldable)stc);
		if(den==null || den==0)
		{
			return 0d;
		}
		return getCobrado((RptCobrable)stc)/den;
	}
	
	public static Double getImporte(RptSaldable  stc)//importe deuda cobranza
	{
		return stc.getSaldo() != null ? Parser.round(stc.getSaldo()) : 0d; 
	}

	public static Double getMoratorios(RptPenaCobrable cobra)
	{
		Double pena = 0D;
		pena += cobra.getCobroPena() != null ? cobra.getCobroPena() : 0;
		pena += cobra.getCobroIvaPena() != null ? cobra.getCobroIvaPena() : 0;
		//pena += cobra.getPena() != null ? cobra.getPena() : 0;
		//pena += cobra.getPenaIva() != null ? cobra.getPenaIva() : 0;
		return Parser.round(pena);
	}

	public static Double getSaldo(RptSaldable cobra) //saldo del recibo
	{
		if(cobra.getSaldo() != null)
			return Parser.round(cobra.getSaldo());
		return 0D;
	}

	public static Double getCobrado(Object vo)
	{
		Double cobro = 0D;
		if(vo instanceof RptCobrable)
		{
			RptCobrable cobra = (RptCobrable) vo;
			cobro += cobra.getCobroAmortizacion() != null ? cobra.getCobroAmortizacion() : 0;
			cobro += cobra.getCobroInteres() != null ? cobra.getCobroInteres() : 0;
			cobro += cobra.getCobroIva() != null ? cobra.getCobroIva() : 0;
		}
		if(vo instanceof RptDataCobrable)
		{
			double adeudo = getAdeudo((RptDataCobrable)vo);
			if(cobro > adeudo)
				cobro = adeudo;
		}
		return Parser.round(cobro);
	}

	public static String getCliente(Object vo)
	{
		if(vo instanceof VwConsultaCobranza && ((VwConsultaCobranza)vo).getId() != null) 
			return Decora.getFullName(((VwConsultaCobranza)vo).getId().getVwClientesProspecto());
		if(vo instanceof RptCobrable)
			return Decora.getFullName(((RptDataCobrableId)vo).getId().getVwClientesProspecto());
		return "";
	}
	
	public static Double getAdeudo(RptDataCobrable scr)
	{
		return getAdeudo(scr.getDetalleCartera());
	}
	public static Double getAdeudo(VwConsultaCobranza carte)
	{
		if(carte.getId() == null)
			return 0D;
		return getAdeudo(carte.getId().getDetalleCartera());
	}

	public static Double getAdeudo(DetalleCartera dc)
	{
		if(dc == null || dc.getMonto() == null)
			return 0D;
		return Parser.round(dc.getMonto());
	}
	
	public static Double getCobroInteres(VwConsultaCobranza carte)
	{
		return carte.getCobroInteres() != null ? Parser.round(carte.getCobroInteres()) : 0;
	}
	
    public static Double getPenalizaciones(VwConsultaCobranza carte)
    {
    	return carte.getCobroMoratorio() != null ? Parser.round(carte.getCobroMoratorio()) : 0;
    }
    
    public static String getFechaCobro(VwConsultaCobranza carte)
    {
    	if(carte.getUltimoCobro()== null)
    		return "";
    	return Parser.shDate(carte.getUltimoCobro());
    }
    public static String getFechaCobro(SqlCobranzaResumeData stc)
    {
    	if(stc.getUltimoPago()== null)
    		return "";
    	return Parser.shDate(stc.getUltimoPago());
    }
    
    private static Domicilios getDomVO(Object vo)
    {
    	if(vo == null)
    		return null;
    	if(vo instanceof Domicilios)
    		return (Domicilios)vo;
    	if(vo instanceof VwProspectosDomicilio)
    		return ((VwProspectosDomicilio)vo).getId().getDomicilios();
    	if(vo instanceof VwConsultaCobranza && ((VwConsultaCobranza)vo).getVwProspectosDomicilio()!= null || 
    		((VwConsultaCobranza)vo).getVwProspectosDomicilio().getId()!= null || 
    		((VwConsultaCobranza)vo).getVwProspectosDomicilio().getId().getDomicilios()!= null)
        		return ((VwConsultaCobranza)vo).getVwProspectosDomicilio().getId().getDomicilios();
    	return null;
    }
    
    public static String getCp(Object vo) 
    {
    	Domicilios dom = getDomVO(vo);
    	if(dom == null || dom.getCp()== null)
    		return "";
    	return dom.getCp();
    }
    
    public static String getCveEstado(Object vo) 
    {
    	Domicilios dom = getDomVO(vo);
    	if(dom == null || dom.getCatEstados()== null)
    		return "";
    	return dom.getCatEstados().getCveEstado() + "";
    }
    
    public static String getIdEmpresaCartera(VwConsultaCobranza carte)
    {
    	if(carte.getEmpresasCartera()== null)
    		return "";
    	return carte.getEmpresasCartera().getIdEmpresaCartera() + "";
    }
    
    private static DetalleCartera getDetalle(Object vo)
    {
    	if(vo == null)
    		return null;
    	//if(vo instanceof RelCarteraOperaciones)return ((RelCarteraOperaciones)vo).getId().getRelDetalleCartera().getDetalleCartera();
    	if(vo instanceof VwConsultaCobranza && ((VwConsultaCobranza)vo).getId() != null && 
    		((VwConsultaCobranza)vo).getId().getDetalleCartera() != null)
    		return ((VwConsultaCobranza)vo).getId().getDetalleCartera();
    	return null;
    }
    
	public static String getMonto(Object vo) //VwConsultaCobranza carte)
	{
		DetalleCartera deta = getDetalle(vo);
		if(deta == null || deta.getMonto()== null)
			return "";
		return deta.getMonto() + "";
    }
	
	public static String getIdCobrador(Object vo)
	{
		//if(vo instanceof RelCarteraOperaciones && ((RelCarteraOperaciones)vo).getCobradores() != null && ((RelCarteraOperaciones)vo).getCobradores().getIdCobrador() != null) return ((RelCarteraOperaciones)vo).getCobradores().getIdCobrador() + "";
		if(vo instanceof VwConsultaCobranza && ((VwConsultaCobranza)vo).getCobradores() != null && 
			((VwConsultaCobranza)vo).getCobradores().getIdCobrador() != null)
			return ((VwConsultaCobranza)vo).getCobradores().getIdCobrador() + "";
		return "";
	}
	private static Amortizaciones getAmortizacion(RptDataCobrableId stc)
	{
		if(stc == null || stc.getId() == null)
			return null;
		return stc.getId().getAmortizaciones();
	}
	
	public static Long getRecibo(RptDataCobrableId stc)
	{
		Amortizaciones amortiza = getAmortizacion(stc);
		 if(amortiza == null || amortiza.getId() == null || amortiza.getId().getNumeroRecibo() == null)
			return 0L;
		return stc.getId().getAmortizaciones().getId().getNumeroRecibo();
	}
	
	public static String getExigibilidad(RptDataCobrableId stc)
	{
		if(stc == null || stc.getId() == null || stc.getId().getAmortizaciones() == null )
			return "";
		Date fe = AmortizaDeco.getExige(stc.getId().getAmortizaciones());
		if(fe == null)
			return "";
		return Parser.shDate(fe);
	}
	public static Double getDiferencia(Object stc)
	{
		if(stc instanceof RptSaldable)
		{
			return Parser.round(getSaldo((RptSaldable)stc));
		}
		double saldo = 0d;
		if(stc instanceof VwStatCobranzaCom)
		{
			saldo = ((VwStatCobranzaCom)stc).getSaldo();
		}else if(stc instanceof RptCobrable && stc instanceof RptDataCobrable){
			saldo = getAdeudo((RptDataCobrable)stc) - getCobrado((RptCobrable)stc); 
		}
		if(saldo < 0)
			saldo = 0;
		return saldo;
	}
	
	public static String getCalle(VwStatCobranzaData stc)
	{
		return DomDeco.getStEnIn(stc.getDomicilios());
	}
	public static String getColonia(VwStatCobranzaData stc)	
	{
		return DomDeco.getColDesc(stc.getDomicilios());
	}

	public static String getCP(VwStatCobranzaData stc)
	{
		return DomDeco.getCp(stc.getDomicilios());
	}

	public static String getPoblacion(VwStatCobranzaData stc)
	{
		return DomDeco.getCdDesc(stc.getDomicilios());
	}

	public static String getEstado(VwStatCobranzaData stc)
	{
		return DomDeco.getEdoDesc(stc.getDomicilios());
	}

	public static String getTelefono1(VwStatCobranzaData stc)
	{
		return TelDeco.getTele(stc.getTelefono1());
	}

	public static String getTelefono2(VwStatCobranzaData stc)
	{
		return TelDeco.getTele(stc.getTelefono2());
	}

	public static String getYear(VwStatCobranzaData stc)
	{
		return VehiDeco.getAnio(stc.getVehiculos());
	}

	public static String getMarca(VwStatCobranzaData stc)
	{
		return VehiDeco.getMarca(stc.getVehiculos());
	}
	
	public static String getStatus(Object stc)
	{
		if(stc == null)
			return "";
		VwClientesProspecto vcp = null;
		if(stc instanceof SqlCobranzaResumeData)
		{
			vcp = ((SqlCobranzaResumeData)stc).getVwClientesProspecto();
		}
		if(stc instanceof VwStatCobranzaData && ((VwStatCobranzaData)stc).getId() != null)
		{
			vcp = ((VwStatCobranzaData)stc).getId().getVwClientesProspecto();
		}else if(stc instanceof VwStatCobranza && ((VwStatCobranza)stc).getId() != null) {
			vcp = ((VwStatCobranza)stc).getId().getVwClientesProspecto();
		}
		if(vcp == null || vcp.getProspectoOperaciones() == null || vcp.getProspectoOperaciones().getCatStatusOperacion() == null || 
				vcp.getProspectoOperaciones().getCatStatusOperacion().getDescripcion() == null)
			return "";
		return vcp.getProspectoOperaciones().getCatStatusOperacion().getDescripcion();
	}
	
	public static String getModelo(VwStatCobranzaData stc)
	{
		return VehiDeco.getModelo(stc.getVehiculos());
	}	
	/*
	public static Double getDiferencia(Double importe, Double cobrado)
	{
		if((cobrado - importe) < 0)
		{
			return Parser.round(cobrado - importe)*-1; 
		}
		else
		{
			return Parser.round(cobrado - importe);  
		}
		
	}
	*/
}
