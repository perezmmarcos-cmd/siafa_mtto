package finanmadrid.persistencia.pojo;

import java.io.Serializable;


/**
 * FmatfTGarantiaRugm entity. @author MyEclipse Persistence Tools
 */
public class FmatfTRegistroRepuveId implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7216225718516500889L;
	private String niv;
	private String nci;
	private Long   idProsOper;
	
	public FmatfTRegistroRepuveId() { 
		
	}
	
	public FmatfTRegistroRepuveId(String niv, String nic, Long idProsOper) {
		super();
		this.niv = niv;
		this.nci = nic;
		this.idProsOper = idProsOper;
	}
	public String getNiv() {
		return niv;
	}
	public void setNiv(String niv) {
		this.niv = niv;
	}

	public String getNci() {
		return nci;
	}
	public void setNci(String nci) {
		this.nci = nci;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
}
