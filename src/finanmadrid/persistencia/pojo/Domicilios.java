package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.DAO.CpDAO;

/**
 * Domicilios entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class Domicilios implements java.io.Serializable {

	// Fields 	

	private Long idDomicilio;
	private CatEstados catEstados;
	private CatTiposCalle catTiposCalle;
	private CatCiudades catCiudades;
	private String calle;
	private String numeroExt;
	private String numeroInt;
	private Long aniosResidencia;
	private Long mesesResidencia;
	private String colonia;
	private String cp;
	private FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	private Long numeraDomicilioCnbv;
	private Date ultimaModificacionDomicilio;
	private Set<RelDatosPerNivDomicilios> relDatosPerNivDomicilioses = new HashSet<RelDatosPerNivDomicilios>(0);
	private Integer idPucDomi;
	// Constructors

	/** default constructor */
	public Domicilios() {
	}

	/** minimal constructor */
	public Domicilios(Long idDomicilio) {
		this.idDomicilio = idDomicilio;
	}

	/** full constructor */
	public Domicilios(Long idDomicilio, CatEstados catEstados,
			CatTiposCalle catTiposCalle, CatCiudades catCiudades, String calle,
			String numeroExt, String numeroInt, Long aniosResidencia,
			String colonia, String cp, Set<RelDatosPerNivDomicilios> relDatosPerNivDomicilioses) {
		this.idDomicilio = idDomicilio;
		this.catEstados = catEstados;
		this.catTiposCalle = catTiposCalle;
		this.catCiudades = catCiudades;
		this.calle = calle;
		this.numeroExt = numeroExt;
		this.numeroInt = numeroInt;
		this.aniosResidencia = aniosResidencia;
		this.colonia = colonia;
		this.cp = cp;
		this.relDatosPerNivDomicilioses = relDatosPerNivDomicilioses;
	}

	
	
	// Property accessors
	
	public Domicilios(Long idDomicilio, CatEstados catEstados,
			CatTiposCalle catTiposCalle, CatCiudades catCiudades, String calle,
			String numeroExt, String numeroInt, Long aniosResidencia,
			Long mesesResidencia, String colonia, String cp,
			FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios,
			Long numeraDomicilioCnbv, Date ultimaModificacionDomicilio) {
		super();
		this.aniosResidencia = aniosResidencia;
		this.idDomicilio = idDomicilio;
		this.calle = calle;
		this.numeroExt = numeroExt;
		this.numeroInt = numeroInt;
		this.catTiposCalle = catTiposCalle;
		this.cp = cp;
		this.catCiudades = catCiudades;
		this.catEstados = catEstados;
		this.mesesResidencia = mesesResidencia;
		this.fmatfTCatTiposDomicilios = fmatfTCatTiposDomicilios;
		this.colonia = colonia;
		
		this.numeraDomicilioCnbv = numeraDomicilioCnbv;
		this.ultimaModificacionDomicilio = ultimaModificacionDomicilio;
//		this.relDatosPerNivDomicilioses = relDatosPerNivDomicilioses;
	}

	public Long getIdDomicilio() {
		return this.idDomicilio;
	}

	public FmatfTCatTiposDomicilios getFmatfTCatTiposDomicilios() {
		return fmatfTCatTiposDomicilios;
	}

	public void setFmatfTCatTiposDomicilios(
			FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios) {
		this.fmatfTCatTiposDomicilios = fmatfTCatTiposDomicilios;
	}

	public void setIdDomicilio(Long idDomicilio) {
		this.idDomicilio = idDomicilio;
	}

	public CatEstados getCatEstados() {
		return this.catEstados;
	}

	public void setCatEstados(CatEstados catEstados) {
		this.catEstados = catEstados;
	}

	public CatTiposCalle getCatTiposCalle() {
		return this.catTiposCalle;
	}

	public void setCatTiposCalle(CatTiposCalle catTiposCalle) {
		this.catTiposCalle = catTiposCalle;
	}

	public CatCiudades getCatCiudades() {
		return this.catCiudades;
	}

	public void setCatCiudades(CatCiudades catCiudades) {
		this.catCiudades = catCiudades;
	}

	public String getCalle() {
		return this.calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNumeroExt() {
		return this.numeroExt;
	}

	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}

	public String getNumeroInt() {
		return this.numeroInt;
	}

	public void setNumeroInt(String numeroInt) {
		this.numeroInt = numeroInt;
	}

	public Long getAniosResidencia() {
		return this.aniosResidencia;
	}

	public void setAniosResidencia(Long aniosResidencia) {
		this.aniosResidencia = aniosResidencia;
	}

	public String getColonia() {
		return this.colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCp() {
		return this.cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public Set<RelDatosPerNivDomicilios> getRelDatosPerNivDomicilioses() {
		return this.relDatosPerNivDomicilioses;
	}

	public void setRelDatosPerNivDomicilioses(Set<RelDatosPerNivDomicilios> relDatosPerNivDomicilioses) {
		this.relDatosPerNivDomicilioses = relDatosPerNivDomicilioses;
	}
		
	
	public Long getNumeraDomicilioCnbv() {
		return numeraDomicilioCnbv;
	}

	public void setNumeraDomicilioCnbv(Long numeraDomicilioCnbv) {
		this.numeraDomicilioCnbv = numeraDomicilioCnbv;
	}
	
	public Date getUltimaModificacionDomicilio() {
		return ultimaModificacionDomicilio;
	}

	public void setUltimaModificacionDomicilio(Date ultimaModificacionDomicilio) {
		this.ultimaModificacionDomicilio = ultimaModificacionDomicilio;
	}

	public String getColDesc()
	{
		if(this.getColonia()==null)
			return "";
		try{
			return (new CpDAO()).findById(new Long(this.getColonia())).getAsenta();
		}catch(Exception e){
			return this.getColonia();	
		}
	}

	public String getColDescPuente()
	{
		if(this.getColonia()==null)
			return "";
		try{
			return (new CpDAO()).findByIdPuente(new Long(this.getColonia())).getAsenta();
		}catch(Exception e){
			return this.getColonia();	
		}
	}
		
	
	
	public Long getMesesResidencia() {
		return mesesResidencia;
	}

	public void setMesesResidencia(Long mesesResidencia) {
		this.mesesResidencia = mesesResidencia;
	}

	public Integer getIdPucDomi() {
		return idPucDomi;
	}

	public void setIdPucDomi(Integer idPucDomi) {
		this.idPucDomi = idPucDomi;
	}
	

}