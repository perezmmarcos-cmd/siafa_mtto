package finanmadrid.forms.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.apertura.AperturaBaseForm;

public class VariantesForm extends AperturaBaseForm implements ValueObject, Aplazable 
{	
	private static final long serialVersionUID = 1L;
	private Long plazo;
	private String tarifa;
	private String montoFinancia;
	private String iva;
	private String montoConfia;
	//private String tpPerson;
	private String monthSinPagos;
	private String monthConPagos;
	private List<PagoBean> pagos;
	private List<String> planes; 	//confia - plan confianza
									//extra - plan extraordinario
	public String getTarifa() {
		return tarifa;
	}
	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}
	
	public Long getLPlazo() 
	{
		return plazo;
	}
	
	public int getPlazo() 
	{
		if(plazo == null)
			return 0;
		return plazo.intValue();
	}
	
	public String getMontoFinancia() {
		return montoFinancia;
	}
	public void setMontoFinancia(String montoFinancia) {
		this.montoFinancia = montoFinancia;
	}
	public String getIva() {
		return iva;
	}
	public void setIva(String iva) {
		this.iva = iva;
	}
	
	public List<String> getPlanes() {
		if(planes == null)
			planes = new ArrayList<String>();
		return planes;
	}
	public void setPlanes(List<String> planes) {
		this.planes = planes;
	}
	public String getMontoConfia() {
		return montoConfia;
	}
	public void setMontoConfia(String montoConfia) {
		this.montoConfia = montoConfia;
	}
	public String getMonthSinPagos() {
		return monthSinPagos;
	}
	public void setMonthSinPagos(String monthSinPagos) {
		this.monthSinPagos = monthSinPagos;
	}
	public String getMonthConPagos() {
		return monthConPagos;
	}
	public void setMonthConPagos(String monthConPagos) {
		this.monthConPagos = monthConPagos;
	}
	public List<PagoBean> getPagos() {
		if(pagos == null)
			pagos = new ArrayList<PagoBean>();
		return pagos;
	}
	public void setPagos(List<PagoBean> pagos) {
		this.pagos = pagos;
	}
	public void setLPlazo(Long plazo) {
		this.plazo = plazo;
	}
	
	public void setPlazo(int plazo) {
		this.plazo = new Long(plazo);
	}

}
