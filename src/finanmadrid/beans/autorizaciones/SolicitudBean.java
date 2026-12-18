package finanmadrid.beans.autorizaciones;

import finanmadrid.beans.cliente.ClienteBean;


public class SolicitudBean {
			
	private Long idProsOper; //No. Solicitud
	
	private String fechaEntrada;
	private String fechaFinal;
	private String montoOperacion;
	private ClienteBean clienteBean;
	private PrescriptorBean prescriptorBean;
	private Double importeFinanciado = 0.0; //Monto de la Operacion	
	private Long estatusId;
	private String estatusDescripcion;
	private String oficinaId;	
	private boolean seleccionada = false;
	
	public SolicitudBean() {
		super();
	}
	
	public SolicitudBean(Long idProsOper, String fechaEntrada, String nombreCli, String paternoCli, String maternoCli, Long tipoPersonaCli, String nombrePre, String paternoPre, String maternoPre, Long idEstatus, String estatusDescripcion) {
		super();
		this.idProsOper = idProsOper;
		this.fechaEntrada = fechaEntrada;
		getClienteBean().setNombre(nombreCli);
		getClienteBean().setPaterno(paternoCli);
		getClienteBean().setMaterno(maternoCli);
		getClienteBean().setTipoPersona(tipoPersonaCli);
		getPrescriptorBean().setNombre(nombrePre);
		getPrescriptorBean().setPaterno(paternoPre);
		getPrescriptorBean().setMaterno(maternoPre);
		this.estatusId = idEstatus;
		this.estatusDescripcion = estatusDescripcion;
	}

	/**
     * Reinicia todos los atributos a su valor default
     */
	public void reset(){
		idProsOper = null;
		fechaEntrada = null;
		fechaFinal = null;
		clienteBean.reset();
		prescriptorBean.reset();
		importeFinanciado = 0.0;
		estatusId = null;
		montoOperacion = null;
		estatusDescripcion = null;
		seleccionada = false;
    }
	
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(String fecha) {
		this.fechaEntrada = fecha;
	}
		
	public ClienteBean getClienteBean() {
		if (clienteBean == null){
			clienteBean = new ClienteBean();
		}
		return clienteBean;
	}
	public void setClienteBean(ClienteBean cliente) {
		this.clienteBean = cliente;
	}
	
	public PrescriptorBean getPrescriptorBean() {
		if (prescriptorBean == null){
			prescriptorBean = new PrescriptorBean();
		}
		return prescriptorBean;
	}

	public void setPrescriptorBean(PrescriptorBean prescriptorBean) {
		this.prescriptorBean = prescriptorBean;
	}

	public Double getImporteFinanciado() {
		return importeFinanciado;
	}
	public void setImporteFinanciado(Double importe) {
		this.importeFinanciado = importe;
	}	
	
	public Long getEstatusId() {
		return estatusId;
	}

	public void setEstatusId(Long estatusId) {
		this.estatusId = estatusId;
	}
	public String getMontoOperacion() {
		return montoOperacion;
	}
	public void setMontoOperacion(String montoOperacion) {
		this.montoOperacion = montoOperacion;
	}
	public String getFechaFinal() {
		return fechaFinal;
	}
	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	public boolean getSeleccionada() {
		return seleccionada;
	}
	public void setSeleccionada(boolean valor) {
		this.seleccionada = valor;
	}
	public String getEstatusDescripcion() {
		return estatusDescripcion;
	}
	public void setEstatusDescripcion(String estatusDescripcion) {
		this.estatusDescripcion = estatusDescripcion;
	}
	public String getOficinaId() {
		return oficinaId;
	}
	public void setOficinaId(String oficinaId) {
		this.oficinaId = oficinaId;
	}
	
}