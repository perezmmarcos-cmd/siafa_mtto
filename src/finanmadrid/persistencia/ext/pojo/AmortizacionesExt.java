package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.bussiness.Calculate;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Amortizaciones;

public class AmortizacionesExt {
	private Amortizaciones amor = new Amortizaciones();
	
	public AmortizacionesExt(Amortizaciones amor){
		this.amor = amor;
	}
	
	public Long getNumeroRecibo() {
		return amor.getNumeroRecibo();
	}
	
	public String getMonInsoluto() {
		if(amor.getInsoluto() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(amor.getInsoluto());
	}

	public String getMonAmortizacion() {
		if(amor.getAmortizacion() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(amor.getAmortizacion());
	}
	
	public String getMonAmortizacionConExtraordinario() {
		if(amor.getAmortizacion() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(amor.getAmortizacion()+amor.getExtra());
	}
	
	public String getMonIva() {
		if(amor.getIva() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(amor.getIva());
	}

	public String getStrFechaInicio() {
		if(amor.getFechaInicio() == null)
			return "";
		return Parser.shDate(amor.getFechaInicio());
	}

	public String getStrFechaFin() {
		if(amor.getFechaFin() == null)
			return "";
		return Parser.shDate(amor.getFechaFin());
	}

	public String getMonInteres() {
		if(amor.getInteres() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(amor.getInteres());
	}

	public String getMonExtra() {
		if(amor.getExtra() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(amor.getExtra());
	}

	public Double getExtraordianario() {
		if(amor.getExtra() == null)
			return 0.0;
		return amor.getExtra();
	}
	
	public double getPagoMensual(){
		double mensual = 0;
		if(amor.getAmortizacion() != null)
			mensual += amor.getAmortizacion();
		if(amor.getIva() != null)
			mensual += amor.getIva();
		if(amor.getInteres() != null)
			mensual += amor.getInteres();
		if(amor.getExtra() != null)
			mensual += amor.getExtra();
		return mensual;
	}
	
	public String getMonMensual(){
		return Parser.toFmtMoneda(getPagoMensual());
	}
	
	public String getVencimiento(){
		return Parser.shDate(Calculate.venceAmor(amor));
	}
}
