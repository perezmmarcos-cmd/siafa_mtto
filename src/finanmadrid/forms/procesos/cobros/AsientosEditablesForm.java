package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class AsientosEditablesForm extends BaseForm {
	
	private static final long serialVersionUID = 1L;

	private String idCuenta;
	private String tipoReferencia;
	private String idTransaccion;
	private String idContabilidad;
	private String subIdentificador;
	private String importeDinero;
	private String naturaleza;
	private String reciboConta;
	private String referencia;
	private String reverso;
	private Long idOper;
	private Long idContableEliminar;
	private List<ClaveDescripcion> listaTransacciones; 
	private List<ClaveDescripcion> listaCuentas; 
	private List<ClaveDescripcion> listaCuentasFormateada; 
	private String nombreTransaccion;
	private String mensajeExito;
	private List<ClaveDescripcion> listaSaneamientoLiquidados;
	private List<ClaveDescripcion> listaSaneamientoVigentesVencidos;
	private List<ClaveDescripcion> listaSaneamientoFallidos;
	private Long idCuentaSaneaVencidos;
	private Long idCuentaSaneaFallidos;
	private Long idCuentaSaneaLiquidados;
	private String idOperElimina;
	private String fechaMes;
	private String cuentasElimina;
	private String numeroCuenta;
	private String numeroCuentaLiquidados;
	private String numeroCuentaFallidos;
	private String numeroCuentaVigentes;
	
	
	public AsientosEditablesForm() {
		super();
	}
	
	
	
	public String getNumeroCuentaLiquidados() {
		return numeroCuentaLiquidados;
	}



	public void setNumeroCuentaLiquidados(String numeroCuentaLiquidados) {
		this.numeroCuentaLiquidados = numeroCuentaLiquidados;
	}



	public String getNumeroCuentaFallidos() {
		return numeroCuentaFallidos;
	}



	public void setNumeroCuentaFallidos(String numeroCuentaFallidos) {
		this.numeroCuentaFallidos = numeroCuentaFallidos;
	}



	public String getNumeroCuentaVigentes() {
		return numeroCuentaVigentes;
	}



	public void setNumeroCuentaVigentes(String numeroCuentaVigentes) {
		this.numeroCuentaVigentes = numeroCuentaVigentes;
	}



	public String getNumeroCuenta() {
		return numeroCuenta;
	}



	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}



	public String getCuentasElimina() {
		return cuentasElimina;
	}

	public void setCuentasElimina(String cuentasElimina) {
		this.cuentasElimina = cuentasElimina;
	}

	public String getFechaMes() {
		return fechaMes;
	}

	public void setFechaMes(String fechaMes) {
		this.fechaMes = fechaMes;
	}

	public String getIdOperElimina() {
		return idOperElimina;
	}

	public void setIdOperElimina(String idOperElimina) {
		this.idOperElimina = idOperElimina;
	}

	public Long getIdCuentaSaneaVencidos() {
		return idCuentaSaneaVencidos;
	}

	public void setIdCuentaSaneaVencidos(Long idCuentaSaneaVencidos) {
		this.idCuentaSaneaVencidos = idCuentaSaneaVencidos;
	}

	public Long getIdCuentaSaneaFallidos() {
		return idCuentaSaneaFallidos;
	}

	public void setIdCuentaSaneaFallidos(Long idCuentaSaneaFallidos) {
		this.idCuentaSaneaFallidos = idCuentaSaneaFallidos;
	}

	public Long getIdCuentaSaneaLiquidados() {
		return idCuentaSaneaLiquidados;
	}

	public void setIdCuentaSaneaLiquidados(Long idCuentaSaneaLiquidados) {
		this.idCuentaSaneaLiquidados = idCuentaSaneaLiquidados;
	}

	public List<ClaveDescripcion> getListaSaneamientoLiquidados() {
		if(listaSaneamientoLiquidados==null){
			listaSaneamientoLiquidados = new ArrayList<ClaveDescripcion>();
		}
		return listaSaneamientoLiquidados;
	}

	public void setListaSaneamientoLiquidados(
			List<ClaveDescripcion> listaSaneamientoLiquidados) {
		this.listaSaneamientoLiquidados = listaSaneamientoLiquidados;
	}

	public List<ClaveDescripcion> getListaSaneamientoVigentesVencidos() {
		if(listaSaneamientoVigentesVencidos==null){
			listaSaneamientoVigentesVencidos = new ArrayList<ClaveDescripcion>();
		}
		return listaSaneamientoVigentesVencidos;
	}

	public void setListaSaneamientoVigentesVencidos(
			List<ClaveDescripcion> listaSaneamientoVigentesVencidos) {
		this.listaSaneamientoVigentesVencidos = listaSaneamientoVigentesVencidos;
	}

	public List<ClaveDescripcion> getListaSaneamientoFallidos() {
		if(listaSaneamientoFallidos==null){
			listaSaneamientoFallidos = new ArrayList<ClaveDescripcion>();
		}
		return listaSaneamientoFallidos;
	}

	public void setListaSaneamientoFallidos(
			List<ClaveDescripcion> listaSaneamientoFallidos) {
		this.listaSaneamientoFallidos = listaSaneamientoFallidos;
	}

	public List<ClaveDescripcion> getListaCuentasFormateada() {
		if(listaCuentasFormateada == null){
			listaCuentasFormateada = new ArrayList<ClaveDescripcion>();
		}
		
		return listaCuentasFormateada;
	}

	public void setListaCuentasFormateada(List<ClaveDescripcion> listaCuentasFormateada) {
		this.listaCuentasFormateada = listaCuentasFormateada;
	}

	public List<ClaveDescripcion> getListaCuentas() {
		if(listaCuentas == null){
			listaCuentas = new ArrayList<ClaveDescripcion>();
		}
		return listaCuentas;
	}

	public void setListaCuentas(List<ClaveDescripcion> listaCuentas) {
		this.listaCuentas = listaCuentas;
	}

	public List<ClaveDescripcion> getListaTransacciones() {
		if(listaTransacciones == null){
			listaTransacciones = new ArrayList<ClaveDescripcion>();
		}
		return listaTransacciones;
	}

	public void setListaTransacciones(List<ClaveDescripcion> listaTransacciones) {
		this.listaTransacciones = listaTransacciones;
	}

	public String getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(String idCuenta) {
		this.idCuenta = idCuenta;
	}

	public String getTipoReferencia() {
		return tipoReferencia;
	}

	public void setTipoReferencia(String tipoReferencia) {
		this.tipoReferencia = tipoReferencia;
	}

	public String getIdTransaccion() {
		return idTransaccion;
	}

	public void setIdTransaccion(String idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	public String getIdContabilidad() {
		return idContabilidad;
	}

	public void setIdContabilidad(String idContabilidad) {
		this.idContabilidad = idContabilidad;
	}

	public String getSubIdentificador() {
		return subIdentificador;
	}

	public void setSubIdentificador(String subIdentificador) {
		this.subIdentificador = subIdentificador;
	}

	public String getImporteDinero() {
		return importeDinero;
	}

	public void setImporteDinero(String importeDinero) {
		this.importeDinero = importeDinero;
	}

	public String getNaturaleza() {
		return naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public String getReciboConta() {
		return reciboConta;
	}

	public void setReciboConta(String reciboConta) {
		this.reciboConta = reciboConta;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getReverso() {
		return reverso;
	}

	public void setReverso(String reverso) {
		this.reverso = reverso;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdContableEliminar() {
		return idContableEliminar;
	}

	public void setIdContableEliminar(Long idContableEliminar) {
		this.idContableEliminar = idContableEliminar;
	}


	public String getMensajeExito() {
		return mensajeExito;
	}


	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	public String getNombreTransaccion() {
		return nombreTransaccion;
	}

	public void setNombreTransaccion(String nombreTransaccion) {
		this.nombreTransaccion = nombreTransaccion;
	}


	
	
	
	
}
