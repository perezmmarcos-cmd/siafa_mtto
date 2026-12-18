package finanmadrid.beans.apertura.panelSolar;

public class DatosGeneralesMoralesPanelBean implements java.io.Serializable {
	private static final long serialVersionUID = -2971758296428768308L;
	
	private String razonSocial;
	private String rfc;
	private Long   idDatosPerNivel;
	private String email;
	private String paginaWeb;
	private String ld;
	private Long   cveTipoCalle;//CatTiposCalle catTiposCalle;
	private String nombreCalle;
	private String numExterno;
	private String numInterno;
	private Long   idTiposDomicilios;//FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	
	private String claveCodigoPostal;
	private String claveEstado;
	private String claveCiudad;
	private String claveColonia;
	
	private String ladaCelular;
	private String celularNumero;

	private Double tarifa;
	private Long   plazoOriginal;
	private Long   plazoNuevo;
	private Double seguroAuto;
	private Double importeFinanciarOriginal;
	private String aseguradoraAuto;
	private Double catOrigen;
	private Double mensualidadOrigen;
	private Double valorVehiculo;
	private Double importeFinanciarNuevo;
	private String fechaFirma;
	
	
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public Double getTarifa() {
		return tarifa;
	}
	public void setTarifa(Double tarifa) {
		this.tarifa = tarifa;
	}
	public Long getPlazoOriginal() {
		return plazoOriginal;
	}
	public void setPlazoOriginal(Long plazoOriginal) {
		this.plazoOriginal = plazoOriginal;
	}
	public Long getPlazoNuevo() {
		return plazoNuevo;
	}
	public void setPlazoNuevo(Long plazoNuevo) {
		this.plazoNuevo = plazoNuevo;
	}
	public Double getSeguroAuto() {
		return seguroAuto;
	}
	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}
	
	public Double getImporteFinanciarOriginal() {
		return importeFinanciarOriginal;
	}
	public void setImporteFinanciarOriginal(Double importeFinanciarOriginal) {
		this.importeFinanciarOriginal = importeFinanciarOriginal;
	}
	public String getAseguradoraAuto() {
		return aseguradoraAuto;
	}
	public void setAseguradoraAuto(String aseguradoraAuto) {
		this.aseguradoraAuto = aseguradoraAuto;
	}
	public Double getCatOrigen() {
		return catOrigen;
	}
	public void setCatOrigen(Double catOrigen) {
		this.catOrigen = catOrigen;
	}
	public Double getMensualidadOrigen() {
		return mensualidadOrigen;
	}
	public void setMensualidadOrigen(Double mensualidadOrigen) {
		this.mensualidadOrigen = mensualidadOrigen;
	}
	public Double getValorVehiculo() {
		return valorVehiculo;
	}
	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}
	public Double getImporteFinanciarNuevo() {
		return importeFinanciarNuevo;
	}
	public void setImporteFinanciarNuevo(Double importeFinanciarNuevo) {
		this.importeFinanciarNuevo = importeFinanciarNuevo;
	}
	public String getLadaCelular() {
		return ladaCelular;
	}
	public void setLadaCelular(String ladaCelular) {
		this.ladaCelular = ladaCelular;
	}
	public String getCelularNumero() {
		return celularNumero;
	}
	public void setCelularNumero(String celularNumero) {
		this.celularNumero = celularNumero;
	}
	public Long getCveTipoCalle() {
		return cveTipoCalle;
	}
	public void setCveTipoCalle(Long cveTipoCalle) {
		this.cveTipoCalle = cveTipoCalle;
	}
	public String getNombreCalle() {
		return nombreCalle;
	}
	public void setNombreCalle(String nombreCalle) {
		this.nombreCalle = nombreCalle;
	}
	public String getNumExterno() {
		return numExterno;
	}
	public void setNumExterno(String numExterno) {
		this.numExterno = numExterno;
	}
	public String getNumInterno() {
		return numInterno;
	}
	public void setNumInterno(String numInterno) {
		this.numInterno = numInterno;
	}
	public Long getIdTiposDomicilios() {
		return idTiposDomicilios;
	}
	public void setIdTiposDomicilios(Long idTiposDomicilios) {
		this.idTiposDomicilios = idTiposDomicilios;
	}
	public String getClaveCodigoPostal() {
		return claveCodigoPostal;
	}
	public void setClaveCodigoPostal(String claveCodigoPostal) {
		this.claveCodigoPostal = claveCodigoPostal;
	}
	public String getClaveEstado() {
		return claveEstado;
	}
	public void setClaveEstado(String claveEstado) {
		this.claveEstado = claveEstado;
	}
	public String getClaveCiudad() {
		return claveCiudad;
	}
	public void setClaveCiudad(String claveCiudad) {
		this.claveCiudad = claveCiudad;
	}
	public String getClaveColonia() {
		return claveColonia;
	}
	public void setClaveColonia(String claveColonia) {
		this.claveColonia = claveColonia;
	}
	public String getLd() {
		return ld;
	}
	public void setLd(String ld) {
		this.ld = ld;
	}
	public String getPaginaWeb() {
		return paginaWeb;
	}
	public void setPaginaWeb(String paginaWeb) {
		this.paginaWeb = paginaWeb;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
	
	
	
}
