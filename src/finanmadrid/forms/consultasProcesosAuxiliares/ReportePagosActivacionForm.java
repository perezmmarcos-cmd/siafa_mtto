package finanmadrid.forms.consultasProcesosAuxiliares;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

@SuppressWarnings("unchecked")
public class ReportePagosActivacionForm extends ValidatorForm 
{
	private static final long serialVersionUID = 1L;
	private String cboArchivo = null;
	private String cboTipo = null;
	private List listaArchivo = null;
	private List listaTipo = null;
	private String op = null;
	private String archivoBanco = null;
	private String nombreArchivo = null;

	public String getCboArchivo() {
		return cboArchivo;
	}

	public void setCboArchivo(String cboArchivo) {
		this.cboArchivo = cboArchivo;
	}

	public String getCboTipo() {
		return cboTipo;
	}

	public void setCboTipo(String cboTipo) {
		this.cboTipo = cboTipo;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public List getListaArchivo() {
		return listaArchivo;
	}

	public void setListaArchivo(List listaArchivo) {
		this.listaArchivo = listaArchivo;
	}

	public List getListaTipo() {
		return listaTipo;
	}

	public void setListaTipo(List listaTipo) {
		this.listaTipo = listaTipo;
	}

	public String getArchivoBanco() {
		return archivoBanco;
	}

	public void setArchivoBanco(String archivoBanco) {
		this.archivoBanco = archivoBanco;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

}
