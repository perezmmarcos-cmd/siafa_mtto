package finanmadrid.beans.autorizaciones.temp;

import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

public class BuroCreditoSolicitante {
	private SqlSolicitantes solicitante;
	private BurosAutenticados autenticacion;

	
	public SqlSolicitantes getSolicitante() {
		return solicitante;
	}

	public void setSolicitante(SqlSolicitantes solicitante) {
		this.solicitante = solicitante;
	}

	public BurosAutenticados getAutenticacion() {
		return autenticacion;
	}

	public void setAutenticacion(BurosAutenticados autenticacion) {
		this.autenticacion = autenticacion;
	}

}
