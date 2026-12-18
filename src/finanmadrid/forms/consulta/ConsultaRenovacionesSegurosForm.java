package finanmadrid.forms.consulta;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlConsultaRenovaciones;

public class ConsultaRenovacionesSegurosForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	private String   nombreArchivoEntrada;
	private List<SqlConsultaRenovaciones> sqlResultado;

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public List<SqlConsultaRenovaciones> getSqlResultado() {
		return sqlResultado;
	}

	public void setSqlResultado(List<SqlConsultaRenovaciones> sqlResultado) {
		this.sqlResultado = sqlResultado;
	}
}
