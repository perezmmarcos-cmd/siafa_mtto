package finanmadrid.persistencia.pojo.pucBuc.creditos;

import java.util.List;

import finanmadrid.persistencia.pojo.pucBuc.DomicilioPUC;

public class Origen implements java.io.Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8517907452937367650L;

	List <Procedencia> procedencia;
	List <String> codigos;
	public List<Procedencia> getProcedencia() {
		return procedencia;
	}
	public void setProcedencia(List<Procedencia> procedencia) {
		this.procedencia = procedencia;
	}
	public List<String> getCodigos() {
		return codigos;
	}
	public void setCodigos(List<String> codigos) {
		this.codigos = codigos;
	}
	
}
