package finanmadrid.persistencia.pojo;

/**
 * 
 * @author amarroqu
 */
public class SQLSolicitanteFisicoBuro implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1215361771661034576L;
	private SQLSolicitanteFisicoBuroId id;
	private ProspectoOperaciones prospectoOperacion;
	private String statusActivo;
	
 	public ProspectoOperaciones getProspectoOperacion() {
		return prospectoOperacion;
	}
	public void setProspectoOperacion(ProspectoOperaciones prospectoOperacion) {
		this.prospectoOperacion = prospectoOperacion;
	}
	
	public SQLSolicitanteFisicoBuroId getId() {
		return id;
	}
	public void setId(SQLSolicitanteFisicoBuroId id) {
		this.id = id;
	}
	public String getStatusActivo() {
		return statusActivo;
	}
	public void setStatusActivo(String statusActivo) {
		this.statusActivo = statusActivo;
	}
	
}
