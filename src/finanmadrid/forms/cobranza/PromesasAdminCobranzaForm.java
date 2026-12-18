package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;

public class PromesasAdminCobranzaForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private String numeroContrato;
	
	private String nombreCliente;
	private String paternoCliente;
	private String maternoCliente;
	
	private String fechaCobroInicial;
	private String fechaCobroFinal;  
	private String fechaPromesaRealInicial;
	private String fechaPromesaRealFinal;
	
	private List<NombreValor> listaCartera;
	private List<NombreValor> listaEmpresas;
	private List<NombreValor> listaCobradores;
	private List<SqlReportePromesasPagoCobranza> listaPromesas;

	private String comboCartera;
	private String comboEmpresa; 
	private String comboCobrador;
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public List<NombreValor> getListaCartera() {
		return listaCartera;
	}
	public void setListaCartera(List<NombreValor> listaCartera) {
		this.listaCartera = listaCartera;
	}
	public List<NombreValor> getListaCobradores() {
		return listaCobradores;
	}
	public void setListaCobradores(List<NombreValor> listaCobradores) {
		this.listaCobradores = listaCobradores;
	}
	public String getComboCartera() {
		return comboCartera;
	}
	public void setComboCartera(String comboCartera) {
		this.comboCartera = comboCartera;
	}
	public String getComboEmpresa() {
		return comboEmpresa;
	}
	public void setComboEmpresa(String comboEmpresa) {
		this.comboEmpresa = comboEmpresa;
	}
	public String getComboCobrador() {
		return comboCobrador;
	}
	public void setComboCobrador(String comboCobrador) {
		this.comboCobrador = comboCobrador;
	}
	public List<NombreValor> getListaEmpresas() {
		return listaEmpresas;
	}
	public void setListaEmpresas(List<NombreValor> listaEmpresas) {
		this.listaEmpresas = listaEmpresas;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getPaternoCliente() {
		return paternoCliente;
	}
	public void setPaternoCliente(String paternoCliente) {
		this.paternoCliente = paternoCliente;
	}
	public String getMaternoCliente() {
		return maternoCliente;
	}
	public void setMaternoCliente(String maternoCliente) {
		this.maternoCliente = maternoCliente;
	}

	public List<SqlReportePromesasPagoCobranza> getListaPromesas() {
		if(listaPromesas==null){
			listaPromesas = new ArrayList<SqlReportePromesasPagoCobranza>();
		}
		return listaPromesas;
	}
	public void setListaPromesas(List<SqlReportePromesasPagoCobranza> listaPromesas) {
		this.listaPromesas = listaPromesas;
	}
	public String getFechaPromesaRealInicial() {
		return fechaPromesaRealInicial;
	}
	public void setFechaPromesaRealInicial(String fechaPromesaRealInicial) {
		this.fechaPromesaRealInicial = fechaPromesaRealInicial;
	}
	public String getFechaPromesaRealFinal() {
		return fechaPromesaRealFinal;
	}
	public void setFechaPromesaRealFinal(String fechaPromesaRealFinal) {
		this.fechaPromesaRealFinal = fechaPromesaRealFinal;
	}
	public String getFechaCobroInicial() {
		return fechaCobroInicial;
	}
	public void setFechaCobroInicial(String fechaCobroInicial) {
		this.fechaCobroInicial = fechaCobroInicial;
	}
	public String getFechaCobroFinal() {
		return fechaCobroFinal;
	}
	public void setFechaCobroFinal(String fechaCobroFinal) {
		this.fechaCobroFinal = fechaCobroFinal;
	}
	
}
