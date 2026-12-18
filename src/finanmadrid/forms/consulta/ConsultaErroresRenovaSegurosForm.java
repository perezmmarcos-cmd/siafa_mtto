package finanmadrid.forms.consulta;

import java.util.List;

import org.fmm.archivos.carga.CargaArchivoErrores;

import finanmadrid.forms.BaseForm;

public class ConsultaErroresRenovaSegurosForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	private String   nombreArchivoEntrada;
	private List<CargaArchivoErrores> sqlResultado;
	private String idCargaArchivo;
	
	

	public String getIdCargaArchivo() {
		return idCargaArchivo;
	}

	public void setIdCargaArchivo(String idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public List<CargaArchivoErrores> getSqlResultado() {
		return sqlResultado;
	}

	public void setSqlResultado(List<CargaArchivoErrores> sqlResultado) {
		this.sqlResultado = sqlResultado;
	}


}
