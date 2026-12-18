package finanmadrid.beans.procesos.cobros;

import java.util.HashMap;
import java.util.List;

import org.hibernate.Query;

//import finanmadrid.beans.consulta.expediente.EstadoCuentaBean;
import finanmadrid.beans.procesos.conta.Contable;
import finanmadrid.beans.procesos.pagos.RestructuraBean;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;

public class ReversoBean implements  Contable, Taxable
{	
	//no released//private EstadoCuentaBean estado;
	private TaxaBean buildTax;
	private DetCobros detCobro;
	private DetCobros detCobroReverse;
	private Operaciones opera;
	private Contabilidad conta;
	private RestructuraBean rebuild;
	private Query histoAmortiza;
	private CatUsuarios usr;
	private boolean inicioAmortiza;
	
//	private List<AsientosContables> asiensSrc;
//	private List<AsientosContables> asiensTar;
	private List<CobrosAmortizacion> cobrosAmortiza; 
	private List<CobrosPenalizacion> cobrosPena;
	private HashMap<Long, Amortizaciones> amortizas;
	
	public HashMap<Long, Amortizaciones> getAmortizas() {
		return amortizas;
	}
	public void setAmortizas(HashMap<Long, Amortizaciones> amortizas) {
		this.amortizas = amortizas;
	}
	public List<CobrosAmortizacion> getCobrosAmortiza() {
		return cobrosAmortiza;
	}
	public void setCobrosAmortiza(List<CobrosAmortizacion> cobrosAmortiza) {
		this.cobrosAmortiza = cobrosAmortiza;
	}
	public List<CobrosPenalizacion> getCobrosPena() {
		return cobrosPena;
	}
	public void setCobrosPena(List<CobrosPenalizacion> cobrosPena) {
		this.cobrosPena = cobrosPena;
	}
//	public List<AsientosContables> getAsiensSrc() {
//		return asiensSrc;
//	}
//	public void setAsiensSrc(List<AsientosContables> asiensSrc) {
//		this.asiensSrc = asiensSrc;
//	}
//	public List<AsientosContables> getAsiensTar() {
//		return asiensTar;
//	}
//	public void setAsiensTar(List<AsientosContables> asiensTar) {
//		this.asiensTar = asiensTar;
//	}
	public DetCobros getDetCobro() {
		return detCobro;
	}
	public void setDetCobro(DetCobros detCobro) {
		this.detCobro = detCobro;
	}
	public RestructuraBean getRebuild() {
		return rebuild;
	}
	public void setRebuild(RestructuraBean rebuild) {
		this.rebuild = rebuild;
	}
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public DetCobros getDetCobroReverse() {
		return detCobroReverse;
	}
	public void setDetCobroReverse(DetCobros detCobroClone) {
		this.detCobroReverse = detCobroClone;
	}
	public Contabilidad getConta() {
		return conta;
	}
	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}
	public TaxaBean getBuildTax() {
		return buildTax;
	}
	public void setBuildTax(TaxaBean buildTax) {
		this.buildTax = buildTax;
	}
	public Query getHistoAmortiza() {
		return histoAmortiza;
	}
	public void setHistoAmortiza(Query histoAmortiza) {
		this.histoAmortiza = histoAmortiza;
	}
	public CatUsuarios getUsr() {
		return usr;
	}
	public void setUsr(CatUsuarios usr) {
		this.usr = usr;
	}
	public boolean isInicioAmortiza() {
		return inicioAmortiza;
	}
	public void setInicioAmortiza(boolean inicioAmortiza) {
		this.inicioAmortiza = inicioAmortiza;
	}
}
