package finanmadrid.forms.catalogos.codigoPostal;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;
import finanmadrid.persistencia.pojo.catalogos.SqlColonias;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class CodigoPostalForm extends CatalogosSiafaForm {
	
	private static final String PAGE_PARAMETER = "d-5431-p";
	
	private Long idCp;
	private Long idEstado;
	private Long idCiudad;
	private String codigoPostal;
	private String asentamiento;
	private String tipoAsentamiento;
	private String municipio;
	private String idAsentaCpcons;
	private Boolean guardarExito;
	
	private List<ClaveDescripcion> estadosList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> ciudadesList = new ArrayList<ClaveDescripcion>();
	
	
	private Paginador pagColonias = new Paginador(PAGE_PARAMETER);
	private List<SqlColonias> coloniasList = new ArrayList<SqlColonias>();
	
	private String municipioCnvb;
	
	
	
	public CodigoPostalForm() {
		super();
	}
	
	public String getMunicipioCnvb() {
		return municipioCnvb;
	}

	public void setMunicipioCnvb(String municipioCnvb) {
		this.municipioCnvb = municipioCnvb;
	}

	public Long getIdCp() {
		return idCp;
	}

	public void setIdCp(Long idCp) {
		this.idCp = idCp;
	}

	public Long getIdEstado() {
		return idEstado;
	}

	public void setIdEstado(Long idEstado) {
		this.idEstado = idEstado;
	}

	public Long getIdCiudad() {
		return idCiudad;
	}

	public void setIdCiudad(Long idCiudad) {
		this.idCiudad = idCiudad;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getAsentamiento() {
		return asentamiento;
	}

	public void setAsentamiento(String asentamiento) {
		this.asentamiento = asentamiento;
	}

	public String getTipoAsentamiento() {
		return tipoAsentamiento;
	}

	public void setTipoAsentamiento(String tipoAsentamiento) {
		this.tipoAsentamiento = tipoAsentamiento;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public List<SqlColonias> getColoniasList() {
		return coloniasList;
	}

	public void setColoniasList(List<SqlColonias> coloniasList) {
		this.coloniasList = coloniasList;
	}

	public List<ClaveDescripcion> getEstadosList() {
		return estadosList;
	}

	public void setEstadosList(List<ClaveDescripcion> estadosList) {
		this.estadosList = estadosList;
	}

	public List<ClaveDescripcion> getCiudadesList() {
		return ciudadesList;
	}

	public void setCiudadesList(List<ClaveDescripcion> ciudadesList) {
		this.ciudadesList = ciudadesList;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public Paginador getPagColonias() {
		return pagColonias;
	}

	public void setPagColonias(Paginador pagColonias) {
		this.pagColonias = pagColonias;
	}

	public String getIdAsentaCpcons() {
		return idAsentaCpcons;
	}

	public void setIdAsentaCpcons(String idAsentaCpcons) {
		this.idAsentaCpcons = idAsentaCpcons;
	}
	

}
