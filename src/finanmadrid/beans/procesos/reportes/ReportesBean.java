package finanmadrid.beans.procesos.reportes;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.procesos.conta.CobroBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Operaciones;

public class ReportesBean 
{
	private Long fullPayed;
	private Long idUser;
	private double impPago = 0.0;
	private double impagado = 0.0;
	//private double extraEnd = 0.0;
	//private CobrosPenalizacion penaExtra;
	private Long aplica;
	private Operaciones opera;
	//private ConfiaPayBean confia;
	private List<CobroBean> cobros;
	
	//private List<CobrosAmortizacion> cobrosVE;		//	vigente exigible
	//private List<CobrosAmortizacion> cobrosVNE;		//	vigente no exigible
	//private List<CobrosAmortizacion> cobrosVen;		//	vencido
	//private List<CobrosAmortizacion> cobrosFallido;		//	fallido
	//private List<CobrosPenalizacion> penas;
	

	public ReportesBean()
	{
		fullPayed = null;
		idUser = null;
		aplica = null;
		opera = null;
		//confia = null;
		//penaExtra = null;
		cobros = new ArrayList<CobroBean>();
		//cobrosFallido = new ArrayList<CobrosAmortizacion>();
		//cobrosVen = new ArrayList<CobrosAmortizacion>();
		//cobrosVNE = new ArrayList<CobrosAmortizacion>();
		//cobrosVE = new ArrayList<CobrosAmortizacion>();
		//penas= new ArrayList<CobrosPenalizacion>();
	}
	
	
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public double getImpPago() {
		return Parser.round(impPago);
	}
	public void setImpPago(double impPago) {
		this.impPago = impPago;
	}
	public double getImpagado() {
		return impagado;
	}
	public void setImpagado(double impagado) {
		this.impagado = impagado;
	}

	public Long getAplica() {
		return aplica;
	}

	public void setAplica(Long aplica) {
		this.aplica = aplica;
	}

	public Long getIdUser() {
		return idUser;
	}

	public void setIdUser(Long idUser) {
		this.idUser = idUser;
	}

	public Long getFullPayed() {
		return fullPayed;
	}

	public void setFullPayed(Long fullPayed) {
		this.fullPayed = fullPayed;
	}

	public List<CobroBean> getCobros() {
		return cobros;
	}

	public void setCobros(List<CobroBean> cobros) {
		this.cobros = cobros;
	}
}
