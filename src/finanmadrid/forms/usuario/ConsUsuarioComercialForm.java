package finanmadrid.forms.usuario;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

/**
 * @author MPM
 * @version 1.0 12/02/2014
 *
 */
@SuppressWarnings("serial")
public class ConsUsuarioComercialForm extends BaseForm {

	private static final long serialVersionUID = 1L;
	private String txtNombreUsuario;
	private String cboStatusUsuario;
	private String idDatosPerNivel;
	private String idUsuario;
	private String cboPerfil;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String op;
	private String pathReporte;
	private String  nombreArchivoRepo;
	private boolean generaArchivo;
	
//	private List<SqlPersona> lstConsultaUsuarios = new ArrayList<SqlPersona>();
	private List<NombreValor> lstStatusUsuario = new ArrayList<NombreValor>();
	private List<NombreValor> lstPerfil = new ArrayList<NombreValor>();
	
	private List<SqlDatosUsuarios> lstConsultaUsuarios = new ArrayList<SqlDatosUsuarios>();
	
	
	public boolean isGeneraArchivo() {
		return generaArchivo;
	}

	public void setGeneraArchivo(boolean generaArchivo) {
		this.generaArchivo = generaArchivo;
	}

	public String getPathReporte() {
		return pathReporte;
	}

	public void setPathReporte(String pathReporte) {
		this.pathReporte = pathReporte;
	}

	public String getNombreArchivoRepo() {
		return nombreArchivoRepo;
	}

	public void setNombreArchivoRepo(String nombreArchivoRepo) {
		this.nombreArchivoRepo = nombreArchivoRepo;
	}

	public String getTxtNombreUsuario() {
		return txtNombreUsuario;
	}

	public void setTxtNombreUsuario(String txtNombreUsuario) {
		this.txtNombreUsuario = txtNombreUsuario;
	}

	public String getCboStatusUsuario() {
		return cboStatusUsuario;
	}

	public void setCboStatusUsuario(String cboStatusUsuario) {
		this.cboStatusUsuario = cboStatusUsuario;
	}

	public String getIdDatosPerNivel() {
		return idDatosPerNivel;
	}

	public void setIdDatosPerNivel(String idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public String getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}
	public List<NombreValor> getLstStatusUsuario() {
		return lstStatusUsuario;
	}

	public void setLstStatusUsuario(List<NombreValor> lstStatusUsuario) {
		this.lstStatusUsuario = lstStatusUsuario;
	}

	public String getCboPerfil() {
		return cboPerfil;
	}
	
	public void setCboPerfil(String cboPerfil) {
		this.cboPerfil = cboPerfil;
	}

	public List<NombreValor> getLstPerfil() {
		return lstPerfil;
	}

	public void setLstPerfil(List<NombreValor> lstPerfil) {
		this.lstPerfil = lstPerfil;
	}

	public List<SqlDatosUsuarios> getLstConsultaUsuarios() {
		return lstConsultaUsuarios;
	}

	public void setLstConsultaUsuarios(List<SqlDatosUsuarios> lstConsultaUsuarios) {
		this.lstConsultaUsuarios = lstConsultaUsuarios;
	}
	
}
