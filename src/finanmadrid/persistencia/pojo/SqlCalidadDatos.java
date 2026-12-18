package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlCalidadDatos implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private String cliente;
	private String usuario;
	private Double monto;
	private String oficina;
	private String asesor;
	private Date fecha;
	private Date fechaProgramacion;
	private String estatusCalidad;
	private Date fechaAnalisis;
	private String eMail;
	private Long idUsuario;
	private Long idReestructura;
	private String repetitivo;
	private String buenPerfil;

	public SqlCalidadDatos() {
		super();

	}
	
	public SqlCalidadDatos(Long idProsOper, String cliente, String usuario,
			Double monto, String oficina, String asesor, Date fecha,
			Date fechaProgramacion, String estatusCalidad, Date fechaAnalisis,
			String eMail, Long idUsuario) {
		super();
		this.idProsOper = idProsOper;
		this.cliente = cliente;
		this.usuario = usuario;
		this.monto = monto;
		this.oficina = oficina;
		this.asesor = asesor;
		this.fecha = fecha;
		this.fechaProgramacion = fechaProgramacion;
		this.estatusCalidad = estatusCalidad;
		this.fechaAnalisis = fechaAnalisis;
		this.eMail = eMail;
		this.idUsuario = idUsuario;
	}

	public Long getIdReestructura() {
		return idReestructura;
	}
	public void setIdReestructura(Long idReestructura) {
		this.idReestructura = idReestructura;
	}
	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String geteMail() {
		return eMail;
	}

	public void seteMail(String eMail) {
		this.eMail = eMail;
	}

	public Date getFechaAnalisis() {
		return fechaAnalisis;
	}

	public void setFechaAnalisis(Date fechaAnalisis) {
		this.fechaAnalisis = fechaAnalisis;
	}

	public String getEstatusCalidad() {
		return estatusCalidad;
	}

	public void setEstatusCalidad(String estatusCalidad) {
		this.estatusCalidad = estatusCalidad;
	}

	public Date getFechaProgramacion() {
		return fechaProgramacion;
	}

	public void setFechaProgramacion(Date fechaProgramacion) {
		this.fechaProgramacion = fechaProgramacion;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getAsesor() {
		return asesor;
	}
	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getRepetitivo() {
		return repetitivo;
	}

	public void setRepetitivo(String repetitivo) {
		this.repetitivo = repetitivo;
	}

	public String getBuenPerfil() {
		return buenPerfil;
	}

	public void setBuenPerfil(String buenPerfil) {
		this.buenPerfil = buenPerfil;
	}
	
	
}
