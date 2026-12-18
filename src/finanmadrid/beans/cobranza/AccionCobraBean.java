package finanmadrid.beans.cobranza;

import java.util.List;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.decora.DomiciliadoDeco;
import finanmadrid.comun.dominio.decora.TelDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.Telefonos;

public class AccionCobraBean implements ValueObject//, Userable 
{
	private static final long serialVersionUID = 1L;
	private ConsultaDetalleBean detail;
	private OperacionBean opera;
	private RelDetalleCartera rdc;
	private AccionesCobranza accion;
	private AccionesCobranza next;
	private List<DetCobros> movtos;
	
	public String getDateCarte()
	{
		if(rdc == null || rdc.getDetalleCartera() == null || rdc.getDetalleCartera().getId() == null || rdc.getDetalleCartera().getId().getFmatfTHistoricoCartera() == null)
			return "";
		return Parser.shDate(rdc.getDetalleCartera().getId().getFmatfTHistoricoCartera().getFechaEntrada());
	}
	
	public String getMontoCarteMnd()
	{
		if(rdc == null || rdc.getDetalleCartera() == null || rdc.getDetalleCartera().getMonto() == null)
			return Parser.toMoneda(0d);
		return Parser.toMoneda(rdc.getDetalleCartera().getMonto());
	}
	
	public String getPaymentMnd() 
	{
		return Parser.toMoneda(getPayment());
	}
	
	public String getPaymentBackMnd()
	{
		return Parser.toMoneda(getPaymentBack());
	}
	
	public Double getPayment() 
	{
		Double solve = 0d;
		if(movtos ==null)
		{
			return solve;
		}
		for(DetCobros movto : movtos)
		{
			if(movto.getImpCobro() != null && movto != null && movto.getCatTipoAplicacionCobro() != null && 
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro() != null &&
				(movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 1 ||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 2||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 3||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 4||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 5||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 6||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 10||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 11||
				movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 12))
				solve += movto.getImpCobro();
			
		}
		return solve;
	}
	
	public Double getPaymentBack()
	{
		Double solve = 0d;
		if(movtos!=null){
			for(DetCobros movto : movtos)
			{
				if(movto.getImpCobro() != null && movto != null && movto.getCatTipoAplicacionCobro() != null && 
					movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro() != null &&
					movto.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 13)
					solve += movto.getImpCobro();
	
			}
		}
		return solve;
	}
	
	public String getTeles()
	{
		String teles = "";
		if(detail!=null){
			if(detail.getTels()!=null && !detail.getTels().isEmpty()){
					for(Telefonos tel : detail.getTels()){
						teles += TelDeco.getTelAllData(tel) + "<br>";
					}
			}
			if(detail.getTelsJob()!= null){
				for(Telefonos tel : detail.getTelsJob()){
					teles += TelDeco.getTelAllData(tel) + "<br>";
				}
			}
		}
		return teles;
	}
	public String getFechaFirma()
	{
		if(opera == null || opera.getOperDB() == null)
			return "";
		return Parser.shDate(opera.getOperDB().getFechaFirma());
	}
	
	public String getCliente()
	{
		if(opera == null)
			return "";
		return opera.getTitular(); //Decora.getFullName(detail.getVwClientesProspecto());
	}
	
	public String getDomiciliacion()
	{
		if(opera == null || opera.getSol() == null || opera.getSol().getOperBean() == null || opera.getSol().getOperBean().getCot().getCot() == null)
			return "";
		String fpago = DomiciliadoDeco.formaPago(opera.getSol().getOperBean().getCot().getCot());
		if(fpago.equals(Mensajes.messages.getMessage("operacion.referenciado")))
			return fpago;
		return DomiciliadoDeco.getBank(opera.getSol().getOperBean().getCot().getCot()) + " " + 
			DomiciliadoDeco.getNumCuenta(opera.getSol().getOperBean().getCot().getCot());
	}

	public String getRia() 
	{
		if(detail == null || detail.getUltImpagado() == null)
			return "";
		return Parser.shDate(detail.getUltImpagado());
	}
	
	public String getUltPagoRpt() 
	{
		if(detail == null || detail.getUltPago() == null)
			return "";
		return Parser.shDate(detail.getUltPago());
	}
	
	public AccionesCobranza getAccion() {
		return accion;
	}
	public void setAccion(AccionesCobranza accion) {
		this.accion = accion;
	}
	public AccionesCobranza getNext() {
		return next;
	}
	public void setNext(AccionesCobranza next) {
		this.next = next;
	}
	public RelDetalleCartera getRdc() {
		return rdc;
	}
	public void setRdc(RelDetalleCartera rdc) {
		this.rdc = rdc;
	}/*
	public CatUsuarios getUser() {
		return user;
	}
	public void setUser(CatUsuarios user) {
		this.user = user;
	}*/
	public ConsultaDetalleBean getDetail() {
		return detail;
	}
	public void setDetail(ConsultaDetalleBean detail) {
		this.detail = detail;
	}

	public List<DetCobros> getMovtos() {
		return movtos;
	}

	public void setMovtos(List<DetCobros> movtos) {
		this.movtos = movtos;
	}

	public OperacionBean getOpera() {
		return opera;
	}

	public void setOpera(OperacionBean opera) {
		this.opera = opera;
	}
}
