package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTProspectosAccionistas entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTAccionistaMoral implements java.io.Serializable {

	private Long idProsAccionista;
	private Date fechaActa;
	private Morales morales;

	public FmatfTAccionistaMoral() {
	}

	public FmatfTAccionistaMoral(Long idProsAccionista) {
		this.idProsAccionista = idProsAccionista;
	}
	
	public FmatfTAccionistaMoral(Long idProsAccionista, Date fechaActa,
			Morales morales) {
		super();
		this.idProsAccionista = idProsAccionista;
		this.fechaActa = fechaActa;
		this.morales = morales;
	}

	public Long getIdProsAccionista() {
		return idProsAccionista;
	}
	public void setIdProsAccionista(Long idProsAccionista) {
		this.idProsAccionista = idProsAccionista;
	}
	public Date getFechaActa() {
		return fechaActa;
	}
	public void setFechaActa(Date fechaActa) {
		this.fechaActa = fechaActa;
	}
	public Morales getMorales() {
		return morales;
	}
	public void setMorales(Morales morales) {
		this.morales = morales;
	}

}