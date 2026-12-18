package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTPromesasCobranza  implements Serializable{
	private Long        idPromesasCobranza;
	private CatUsuarios catUsuarios;  
	private Date        fechaPromesa;  
	private Date        fechaCaptura;  
	private Double      montoPromesa;
	private String 		comentario;
	private Operaciones operaciones;
	private String      seguimiento;
	
	public FmatfTPromesasCobranza() {
	}

	public FmatfTPromesasCobranza(Long idPromesasCobranza) {
		this.idPromesasCobranza = idPromesasCobranza;

	}
	
	public FmatfTPromesasCobranza(Long idPromesasCobranza, Date fechaPromesa) {
		super();
		this.idPromesasCobranza = idPromesasCobranza;
		this.fechaPromesa = fechaPromesa;
	}
	
	

	public FmatfTPromesasCobranza(Long idPromesasCobranza,
			CatUsuarios catUsuarios, Date fechaPromesa, Date fechaCaptura,
			Double montoPromesa, String comentario, Operaciones operaciones,
			String seguimiento) {
		super();
		this.idPromesasCobranza = idPromesasCobranza;
		this.catUsuarios = catUsuarios;
		this.fechaPromesa = fechaPromesa;
		this.fechaCaptura = fechaCaptura;
		this.montoPromesa = montoPromesa;
		this.comentario = comentario;
		this.operaciones = operaciones;
		this.seguimiento = seguimiento;
	}

	public Long getIdPromesasCobranza() {
		return idPromesasCobranza;
	}

	public void setIdPromesasCobranza(Long idPromesasCobranza) {
		this.idPromesasCobranza = idPromesasCobranza;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Date getFechaPromesa() {
		return fechaPromesa;
	}

	public void setFechaPromesa(Date fechaPromesa) {
		this.fechaPromesa = fechaPromesa;
	}

	public Date getFechaCaptura() {
		return fechaCaptura;
	}

	public void setFechaCaptura(Date fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}

	public Double getMontoPromesa() {
		return montoPromesa;
	}

	public void setMontoPromesa(Double montoPromesa) {
		this.montoPromesa = montoPromesa;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public String getSeguimiento() {
		return seguimiento;
	}

	public void setSeguimiento(String seguimiento) {
		this.seguimiento = seguimiento;
	}

}
