package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtListasNegras implements java.io.Serializable {

	private Long idListasNegras;
	private ProspectoOperaciones prospectoOperaciones;
	private FmafCatCargaListasNegras fmafCatCargaListasNegras;
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	private FmatfCatPresuntamenteAlterado fmatfCatPresuntamenteAlterado;
	private String institucionBancaria;
	private String identificacion;
	private String comprobanteIngresos;
	private String comprobanteDomicilio;
	private String estudioVisita;
	private String comentariosRelevantes;
	private CatRoles catRoles;
	private CatUsuarios catUsuarios;
	private Date fecha;
	public FmatFtListasNegras(Long idListasNegras, ProspectoOperaciones prospectoOperaciones,
			FmafCatCargaListasNegras fmafCatCargaListasNegras, String rfc, String nombre, String paterno,
			String materno, FmatfCatPresuntamenteAlterado fmatfCatPresuntamenteAlterado, String institucionBancaria,
			String identificacion, String comprobanteIngresos, String comprobanteDomicilio, String estudioVisita,
			String comentariosRelevantes, CatRoles catRoles, CatUsuarios catUsuarios, Date fecha) {
		super();
		this.idListasNegras = idListasNegras;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmafCatCargaListasNegras = fmafCatCargaListasNegras;
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fmatfCatPresuntamenteAlterado = fmatfCatPresuntamenteAlterado;
		this.institucionBancaria = institucionBancaria;
		this.identificacion = identificacion;
		this.comprobanteIngresos = comprobanteIngresos;
		this.comprobanteDomicilio = comprobanteDomicilio;
		this.estudioVisita = estudioVisita;
		this.comentariosRelevantes = comentariosRelevantes;
		this.catRoles = catRoles;
		this.catUsuarios = catUsuarios;
		this.fecha = fecha;
	}
	public FmatFtListasNegras() {
		super();
	}
	public Long getIdListasNegras() {
		return idListasNegras;
	}
	public void setIdListasNegras(Long idListasNegras) {
		this.idListasNegras = idListasNegras;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public FmafCatCargaListasNegras getFmafCatCargaListasNegras() {
		return fmafCatCargaListasNegras;
	}
	public void setFmafCatCargaListasNegras(FmafCatCargaListasNegras fmafCatCargaListasNegras) {
		this.fmafCatCargaListasNegras = fmafCatCargaListasNegras;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public FmatfCatPresuntamenteAlterado getFmatfCatPresuntamenteAlterado() {
		return fmatfCatPresuntamenteAlterado;
	}
	public void setFmatfCatPresuntamenteAlterado(FmatfCatPresuntamenteAlterado fmatfCatPresuntamenteAlterado) {
		this.fmatfCatPresuntamenteAlterado = fmatfCatPresuntamenteAlterado;
	}
	public String getInstitucionBancaria() {
		return institucionBancaria;
	}
	public void setInstitucionBancaria(String institucionBancaria) {
		this.institucionBancaria = institucionBancaria;
	}
	public String getIdentificacion() {
		return identificacion;
	}
	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}
	public String getComprobanteIngresos() {
		return comprobanteIngresos;
	}
	public void setComprobanteIngresos(String comprobanteIngresos) {
		this.comprobanteIngresos = comprobanteIngresos;
	}
	public String getComprobanteDomicilio() {
		return comprobanteDomicilio;
	}
	public void setComprobanteDomicilio(String comprobanteDomicilio) {
		this.comprobanteDomicilio = comprobanteDomicilio;
	}
	public String getEstudioVisita() {
		return estudioVisita;
	}
	public void setEstudioVisita(String estudioVisita) {
		this.estudioVisita = estudioVisita;
	}
	public String getComentariosRelevantes() {
		return comentariosRelevantes;
	}
	public void setComentariosRelevantes(String comentariosRelevantes) {
		this.comentariosRelevantes = comentariosRelevantes;
	}
	public CatRoles getCatRoles() {
		return catRoles;
	}
	public void setCatRoles(CatRoles catRoles) {
		this.catRoles = catRoles;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	
		
		
}