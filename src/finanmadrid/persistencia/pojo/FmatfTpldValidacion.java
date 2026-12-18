package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTpldValidacion implements java.io.Serializable, Cloneable {
	
	
	public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }
	
	private Long   idPld;
	private String usuario;
	private Date   fecha;
	private String dictamen;
	private ProspectoOperaciones   prospectoOperaciones;
	private CatPersonas   catPersonas;
	private FmatfTcatCoincidenciasRegi fmatfTcatCoincidenciasRegi;
	private FmatfTcatValidacionIdentif fmatfTcatValidacionIdentif;
	private FmatfTcatClasificacionRies fmatfTcatClasificacionRies;
	private Long idTipoPerPld;
	private String localidad;
	private String claveActividad;
	private FmatfTCatPeps fmatfTCatPeps;
	private String aclaracionPeps;
	private Double   pesoScoringPldActividad;
	private Double   pesoScoringPldLocalidad;
	private Double   pesoTotal;
	private Fisicas  fisicas;
	private String   blockP;
	private Long     idBiometria;
	
	public Long getIdBiometria() {
		return idBiometria;
	}

	public void setIdBiometria(Long idBiometria) {
		this.idBiometria = idBiometria;
	}

	public String getBlockP() {
		return blockP;
	}

	public void setBlockP(String blockP) {
		this.blockP = blockP;
	}

	public Fisicas getFisicas() {
		return fisicas;
	}

	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}

	public Double getPesoScoringPldActividad() {
		return pesoScoringPldActividad;
	}

	public void setPesoScoringPldActividad(Double pesoScoringPldActividad) {
		this.pesoScoringPldActividad = pesoScoringPldActividad;
	}

	public Double getPesoScoringPldLocalidad() {
		return pesoScoringPldLocalidad;
	}

	public void setPesoScoringPldLocalidad(Double pesoScoringPldLocalidad) {
		this.pesoScoringPldLocalidad = pesoScoringPldLocalidad;
	}

	public Double getPesoTotal() {
		return pesoTotal;
	}

	public void setPesoTotal(Double pesoTotal) {
		this.pesoTotal = pesoTotal;
	}

	public String getAclaracionPeps() {
		return aclaracionPeps;
	}

	public void setAclaracionPeps(String aclaracionPeps) {
		this.aclaracionPeps = aclaracionPeps;
	}

	public FmatfTpldValidacion(){
		
	}
	
	public FmatfTpldValidacion(FmatfTcatCoincidenciasRegi fmatfTcatCoincidenciasRegi){
		this.fmatfTcatCoincidenciasRegi = fmatfTcatCoincidenciasRegi;
	}
	
	public FmatfTpldValidacion(FmatfTcatValidacionIdentif fmatfTcatValidacionIdentif){
		this.fmatfTcatValidacionIdentif = fmatfTcatValidacionIdentif;
	}

	public FmatfTpldValidacion(FmatfTcatClasificacionRies fmatfTcatClasificacionRies){
		this.fmatfTcatClasificacionRies = fmatfTcatClasificacionRies;
	}

	
	public FmatfTpldValidacion(Long idPld){
		this.idPld = idPld;
	}


	public FmatfTpldValidacion(Long idPld, String usuario, Date fecha,
			String dictamen, ProspectoOperaciones prospectoOperaciones,
			CatPersonas catPersonas,
			FmatfTcatCoincidenciasRegi fmatfTcatCoincidenciasRegi,
			FmatfTcatValidacionIdentif fmatfTcatValidacionIdentif,
			FmatfTcatClasificacionRies fmatfTcatClasificacionRies,
			Long idTipoPerPld) {
		super();
		this.idPld = idPld;
		this.usuario = usuario;
		this.fecha = fecha;
		this.dictamen = dictamen;
		this.prospectoOperaciones = prospectoOperaciones;
		this.catPersonas = catPersonas;
		this.fmatfTcatCoincidenciasRegi = fmatfTcatCoincidenciasRegi;
		this.fmatfTcatValidacionIdentif = fmatfTcatValidacionIdentif;
		this.fmatfTcatClasificacionRies = fmatfTcatClasificacionRies;
		this.idTipoPerPld = idTipoPerPld;
	}

	public String getDictamen() {
		return dictamen;
	}

	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}

	public Long getIdPld() {
		return idPld;
	}
	public void setIdPld(Long idPld) {
		this.idPld = idPld;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public FmatfTcatCoincidenciasRegi getFmatfTcatCoincidenciasRegi() {
		return fmatfTcatCoincidenciasRegi;
	}
	public void setFmatfTcatCoincidenciasRegi(
			FmatfTcatCoincidenciasRegi fmatfTcatCoincidenciasRegi) {
		this.fmatfTcatCoincidenciasRegi = fmatfTcatCoincidenciasRegi;
	}
	public FmatfTcatValidacionIdentif getFmatfTcatValidacionIdentif() {
		return fmatfTcatValidacionIdentif;
	}
	public void setFmatfTcatValidacionIdentif(
			FmatfTcatValidacionIdentif fmatfTcatValidacionIdentif) {
		this.fmatfTcatValidacionIdentif = fmatfTcatValidacionIdentif;
	}
	public FmatfTcatClasificacionRies getFmatfTcatClasificacionRies() {
		return fmatfTcatClasificacionRies;
	}
	public void setFmatfTcatClasificacionRies(
			FmatfTcatClasificacionRies fmatfTcatClasificacionRies) {
		this.fmatfTcatClasificacionRies = fmatfTcatClasificacionRies;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public CatPersonas getCatPersonas() {
		return catPersonas;
	}

	public void setCatPersonas(CatPersonas catPersonas) {
		this.catPersonas = catPersonas;
	}

	public Long getIdTipoPerPld() {
		return idTipoPerPld;
	}

	public void setIdTipoPerPld(Long idTipoPerPld) {
		this.idTipoPerPld = idTipoPerPld;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public String getClaveActividad() {
		return claveActividad;
	}

	public void setClaveActividad(String claveActividad) {
		this.claveActividad = claveActividad;
	}

	public FmatfTCatPeps getFmatfTCatPeps() {
		return fmatfTCatPeps;
	}

	public void setFmatfTCatPeps(FmatfTCatPeps fmatfTCatPeps) {
		this.fmatfTCatPeps = fmatfTCatPeps;
	}
	
}