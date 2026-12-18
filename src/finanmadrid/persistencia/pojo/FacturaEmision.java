package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 *  
 * @author MCHAVEZ
 */
public class FacturaEmision {

	private Long 			idFactura;
	private Long 			nota;
	private Date 			fechaEmision;
	private Date 			fechaFactura;
	private String 			cancelada;	
	private CatTipoFactura  catTipoFactura;
	private CatClaseFactura catClaseFactura;
	private Date 			fechaEntrega;
	private Long 			contratos;
	private String 			xml;
	private String 			facturaFisica;
	private Long 			folioXml;
	private Long			idPeriodo;
	private Double 			cat;
	private String 			xmlFacturaFisica;
	private Long			idPropietario;
	private String 			observaciones;
	
	@SuppressWarnings("unchecked")
	private Set<?> detalleFacturas = new HashSet(0);

	// Constructors
	/** default constructor */
	public FacturaEmision() {
	}

	/** minimal constructor */
	public FacturaEmision(Long idFactura) {
		this.idFactura = idFactura;
	}
	
		public FacturaEmision(Long idFactura, Long nota, Date fechaEmision,
			Date fechaFactura, String cancelada, CatTipoFactura catTipoFactura,
			CatClaseFactura catClaseFactura, Date fechaEntrega, Long contratos,
			String xml, String facturaFisica, Long folioXml, Long idPeriodo,
			Double cat, String xmlFacturaFisica, Long idPropietario,
			String observaciones, Set<?> detalleFacturas) {
		super();
		this.idFactura = idFactura;
		this.nota = nota;
		this.fechaEmision = fechaEmision;
		this.fechaFactura = fechaFactura;
		this.cancelada = cancelada;
		this.catTipoFactura = catTipoFactura;
		this.catClaseFactura = catClaseFactura;
		this.fechaEntrega = fechaEntrega;
		this.contratos = contratos;
		this.xml = xml;
		this.facturaFisica = facturaFisica;
		this.folioXml = folioXml;
		this.idPeriodo = idPeriodo;
		this.cat = cat;
		this.xmlFacturaFisica = xmlFacturaFisica;
		this.idPropietario = idPropietario;
		this.observaciones = observaciones;
		this.detalleFacturas = detalleFacturas;
	}

	//Campos
	public Long getIdFactura() {
		return idFactura;
	}
	
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	
	public Long getNota() {
		return nota;
	}
	
	public void setNota(Long nota) {
		this.nota = nota;
	}
	
	public Date getFechaEmision() {
		return fechaEmision;
	}
	
	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	
	public Date getFechaFactura() {
		return fechaFactura;
	}
	
	public void setFechaFactura(Date fechaFactura) {
		this.fechaFactura = fechaFactura;
	}
	
	public String getCancelada() {
		return cancelada;
	}
	
	public void setCancelada(String cancelada) {
		this.cancelada = cancelada;
	}
	
	public CatTipoFactura getCatTipoFactura() {
		return catTipoFactura;
	}
	
	public void setCatTipoFactura(CatTipoFactura catTipoFactura) {
		this.catTipoFactura = catTipoFactura;
	}
	
	public CatClaseFactura getCatClaseFactura() {
		return catClaseFactura;
	}
	
	public void setCatClaseFactura(CatClaseFactura catClaseFactura) {
		this.catClaseFactura = catClaseFactura;
	}
	
	public Date getFechaEntrega() {
		return fechaEntrega;
	}
	
	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}
	
	public Long getContratos() {
		return contratos;
	}
	
	public void setContratos(Long contratos) {
		this.contratos = contratos;
	}
	
	public String getXml() {
		return xml;
	}
	
	public void setXml(String xml) {
		this.xml = xml;
	}
	
	public String getFacturaFisica() {
		return facturaFisica;
	}
	
	public void setFacturaFisica(String facturaFisica) {
		this.facturaFisica = facturaFisica;
	}
	
	public Long getFolioXml() {
		return folioXml;
	}
	
	public void setFolioXml(Long folioXml) {
		this.folioXml = folioXml;
	}
	
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
	public Double getCat() {
		return cat;
	}
	
	public void setCat(Double cat) {
		this.cat = cat;
	}
	
	public String getXmlFacturaFisica() {
		return xmlFacturaFisica;
	}
	
	public void setXmlFacturaFisica(String xmlFacturaFisica) {
		this.xmlFacturaFisica = xmlFacturaFisica;
	}
	
	public Long getIdPropietario() {
		return idPropietario;
	}
	
	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}
	
	public String getObservaciones() {
		return observaciones;
	}
	
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	
	public Set<?> getDetalleFacturas() {
		return this.detalleFacturas;
	}

	public void setDetalleFacturas(Set<?> detalleFacturas) {
		this.detalleFacturas = detalleFacturas;
	}
	
}
