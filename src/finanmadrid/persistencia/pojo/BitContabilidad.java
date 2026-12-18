package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * BitContabilidad entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class BitContabilidad implements java.io.Serializable {

	// Fields

	private Long idBitContabilidad;
	private Date audFecha;
	private Long audUsuario;
	private Long idContabilidad;

	// Constructors

	/** default constructor */
	public BitContabilidad() {
	}

	/** full constructor */
	public BitContabilidad(Date audFecha,
			Long audUsuario, Long idContabilidad) {
		this.audFecha = audFecha;
		this.audUsuario = audUsuario;
		this.idContabilidad = idContabilidad;
	}
	
	/** full constructor */
	public BitContabilidad(Long idBitContabilidad, Date audFecha,
			Long audUsuario, Long idContabilidad) {
		this.idBitContabilidad = idBitContabilidad;
		this.audFecha = audFecha;
		this.audUsuario = audUsuario;
		this.idContabilidad = idContabilidad;
	}

	// Property accessors

	public Long getIdBitContabilidad() {
		return this.idBitContabilidad;
	}

	public void setIdBitContabilidad(Long idBitContabilidad) {
		this.idBitContabilidad = idBitContabilidad;
	}

	public Date getAudFecha() {
		return this.audFecha;
	}

	public void setAudFecha(Date audFecha) {
		this.audFecha = audFecha;
	}

	public Long getAudUsuario() {
		return this.audUsuario;
	}

	public void setAudUsuario(Long audUsuario) {
		this.audUsuario = audUsuario;
	}

	public Long getIdContabilidad() {
		return this.idContabilidad;
	}

	public void setIdContabilidad(Long idContabilidad) {
		this.idContabilidad = idContabilidad;
	}

}