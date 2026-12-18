package finanmadrid.persistencia.pojo.documentos.cibanco;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class ListaDocumentosCIBResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4946781341638313760L;
	/**
	 * 
	 */

	public ListaDocumentosCIBResp() {
	
		// TODO Auto-generated constructor stub
	}
	
	Integer error;
	List <ResultDatosDocumento> datos;
	String msg;
	String campo;
	
	public Integer getError() {
		return error;
	}

	public void setError(Integer error) {
		this.error = error;
	}

	public List<ResultDatosDocumento> getDatos() {
		return datos;
	}

	public void setDatos(List<ResultDatosDocumento> datos) {
		this.datos = datos;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getCampo() {
		return campo;
	}

	public void setCampo(String campo) {
		this.campo = campo;
	}

	@Override
	public String toString() {
		return "DatosDocumentoCibancoResp [error=" + error + ", datos=" + datos + ", msg=" + msg + ", campo=" + campo
				+ "]";
	}
	
	
	
	
}


