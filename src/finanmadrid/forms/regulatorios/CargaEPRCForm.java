package finanmadrid.forms.regulatorios;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.persistencia.pojo.SqlCargaArchivos;

/**
 * @author jevega
 * @author AMARROQUIN
 *
 */
public class CargaEPRCForm extends RegulatoriosSiafaForm {
	
	private static final long serialVersionUID = -8621634430986858920L;

	private String msj = "";
	private String ext;
	
	private Long tipoCartera;
	private Long periodo;
	private String periodoDescripcion;
	private String carteraDescripcion;
	
	private FormFile theFileErp;
	private List<SqlCargaArchivos> cargaArchivosList = new ArrayList<SqlCargaArchivos>();
	private Boolean guardarExito;
	
	public CargaEPRCForm() {
		super();
	}

	public CargaEPRCForm(String msj, String ext, Long tipoCartera, Long periodo, String periodoDescripcion, String carteraDescripcion, FormFile theFileErp, List<SqlCargaArchivos> cargaArchivosList,
			Boolean guardarExito) {
		super();
		this.msj = msj;
		this.ext = ext;
		this.tipoCartera = tipoCartera;
		this.periodo = periodo;
		this.periodoDescripcion = periodoDescripcion;
		this.carteraDescripcion = carteraDescripcion;
		this.theFileErp = theFileErp;
		this.cargaArchivosList = cargaArchivosList;
		this.guardarExito = guardarExito;
	}

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public String getExt() {
		return ext;
	}

	public void setExt(String ext) {
		this.ext = ext;
	}

	public Long getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public String getPeriodoDescripcion() {
		return periodoDescripcion;
	}

	public void setPeriodoDescripcion(String periodoDescripcion) {
		this.periodoDescripcion = periodoDescripcion;
	}

	public String getCarteraDescripcion() {
		return carteraDescripcion;
	}

	public void setCarteraDescripcion(String carteraDescripcion) {
		this.carteraDescripcion = carteraDescripcion;
	}

	public FormFile getTheFileErp() {
		return theFileErp;
	}

	public void setTheFileErp(FormFile theFileErp) {
		this.theFileErp = theFileErp;
	}

	public List<SqlCargaArchivos> getCargaArchivosList() {
		return cargaArchivosList;
	}

	public void setCargaArchivosList(List<SqlCargaArchivos> cargaArchivosList) {
		this.cargaArchivosList = cargaArchivosList;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
