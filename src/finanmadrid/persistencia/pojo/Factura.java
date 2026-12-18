package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
/**
 * Factura entity. @author jesusechn
 */
public class Factura implements java.io.Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields
	private Long 			idFactura;
	private CatClaseFactura catClaseFactura;
	private CatTipoFactura  catTipoFactura;
	private Long 			serieWeb;
	private Long 			folioWeb;
	private String 			xml;
	private Long 			nota;
	private Long            start;
	

	private Date 			fechaEmision;
	private Date 			fechaFactura;
	private String 			cancelada;
	private Long 			contratos;
	private String 			search;
	private Date 			fechaEntrega;
	private Date 			fechaCobro;
	private Long 			envioFactura;
	private String 			fechaIni;
	private String    		fechaIniCobros;	
	private String     	 	fechaFinCobros;
	private Double 			cat;
	private Long			idPropietario;
	private Long			idPeriodo;
	private String 			observaciones;
	private boolean         paginado=true;
	
	public boolean isPaginado() {
		return paginado;
	}
	public void setPaginado(boolean paginado) {
		this.paginado = paginado;
	}
	
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	public Long getIdPropietario() {
		return idPropietario;
	}
	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}
	
	public Double getCat() {
		return cat;
	}
	public Long getStart() {
		return start;
	}


	public void setStart(Long start) {
		this.start = start;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}


	public Long getEnvioFactura() {
		return envioFactura;
	}


	public void setEnvioFactura(Long envioFactura) {
		this.envioFactura = envioFactura;
	}

	
	public String getFechaIni() {
		return fechaIni;
	}
	
	
	public Date getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}
	
	public void setFechaIni(String fechaIni) {
		this.fechaIni = fechaIni;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	private String fechaFin;

	public Date getFechaEntrega() {
		return fechaEntrega;
	}

	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	private Double iva;
	
	
	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	private Double total;


	@SuppressWarnings("unchecked")
	private Set<?> detalleFacturas = new HashSet(0);

	// Constructors

	/** default constructor */
	public Factura() {
	}

	/** minimal constructor */
	public Factura(Long idFactura) {
		this.idFactura = idFactura;
	}

	/** full constructor */
	public Factura(Long idFactura, CatClaseFactura catClaseFactura, CatTipoFactura catTipoFactura, Long serieWeb, Long folioWeb, String xml, Long nota, Date fechaEmision,
			Date fechaFactura, String cancelada, Set<?> detalleFacturas) {
		this.idFactura = idFactura;
		this.catClaseFactura = catClaseFactura;
		this.catTipoFactura = catTipoFactura;
		this.serieWeb = serieWeb;
		this.folioWeb = folioWeb;
		this.xml = xml;
		this.nota = nota;
		this.fechaEmision = fechaEmision;
		this.fechaFactura = fechaFactura;
		this.cancelada = cancelada;
		this.detalleFacturas = detalleFacturas;
	}

	// Property accessors

	public Long getIdFactura() {
		return this.idFactura;
	}

	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}

	public CatClaseFactura getCatClaseFactura() {
		return this.catClaseFactura;
	}

	public void setCatClaseFactura(CatClaseFactura catClaseFactura) {
		this.catClaseFactura = catClaseFactura;
	}

	public CatTipoFactura getCatTipoFactura() {
		return this.catTipoFactura;
	}

	public void setCatTipoFactura(CatTipoFactura catTipoFactura) {
		this.catTipoFactura = catTipoFactura;
	}

	public Long getSerieWeb() {
		return this.serieWeb;
	}

	public void setSerieWeb(Long serieWeb) {
		this.serieWeb = serieWeb;
	}

	public Long getFolioWeb() {
		return this.folioWeb;
	}

	public void setFolioWeb(Long folioWeb) {
		this.folioWeb = folioWeb;
	}

	public String getXml() {
		return this.xml;
	}

	public void setXml(String xml) {
		this.xml = xml;
	}

	public Long getNota() {
		return this.nota;
	}

	public void setNota(Long nota) {
		this.nota = nota;
	}

	public Date getFechaEmision() {
		return this.fechaEmision;
	}

	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}

	public Date getFechaFactura() {
		return this.fechaFactura;
	}

	public void setFechaFactura(Date fechaFactura) {
		this.fechaFactura = fechaFactura;
	}

	public String getCancelada() {
		return this.cancelada;
	}

	public void setCancelada(String cancelada) {
		this.cancelada = cancelada;
	}

	public Set<?> getDetalleFacturas() {
		return this.detalleFacturas;
	}

	public void setDetalleFacturas(Set<?> detalleFacturas) {
		this.detalleFacturas = detalleFacturas;
	}
	public Long getContratos() {
		return contratos;
	}

	public void setContratos(Long contratos) {
		this.contratos = contratos;
	}
	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}
	public String getSearch() {
		return search;
	}

	public void setSearch(String search) {
		this.search = search;
	}
	
	public String getFechaIniCobros() {
		return fechaIniCobros;
	}


	public void setFechaIniCobros(String fechaIniCobros) {
		this.fechaIniCobros = fechaIniCobros;
	}


	public String getFechaFinCobros() {
		return fechaFinCobros;
	}


	public void setFechaFinCobros(String fechaFinCobros) {
		this.fechaFinCobros = fechaFinCobros;
	}
	
	public String getObservaciones() {
		return observaciones;
	}
	
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	
}