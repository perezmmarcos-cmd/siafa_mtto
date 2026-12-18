package finanmadrid.persistencia.pojo.seguros;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class FmatfTtrazaServiciosSeguros implements java.io.Serializable {

	private Long idTrazaServiciosSeguros;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private String cadenaEntrada;
	private String cadenaSalida;
	private String cadenaSalidaComplemento;
	private FmatfTcatTipoTrazaSeguros fmatfTcatTipoTrazaSeguros;
	private CatUsuarios catUsuarios;
	private Date fecha;
	
	public FmatfTtrazaServiciosSeguros() {

	}

	
	

	public FmatfTtrazaServiciosSeguros(Long idTrazaServiciosSeguros, ProspectoOperaciones prospectoOperaciones,
			FmatfTCatTipoBroker fmatfTCatTipoBroker, String cadenaEntrada, String cadenaSalida,
			String cadenaSalidaComplemento, FmatfTcatTipoTrazaSeguros fmatfTcatTipoTrazaSeguros,
			CatUsuarios catUsuarios, Date fecha) {
		super();
		this.idTrazaServiciosSeguros = idTrazaServiciosSeguros;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.cadenaEntrada = cadenaEntrada;
		this.cadenaSalida = cadenaSalida;
		this.cadenaSalidaComplemento = cadenaSalidaComplemento;
		this.fmatfTcatTipoTrazaSeguros = fmatfTcatTipoTrazaSeguros;
		this.catUsuarios = catUsuarios;
		this.fecha = fecha;
	}




	public Long getIdTrazaServiciosSeguros() {
		return idTrazaServiciosSeguros;
	}

	public void setIdTrazaServiciosSeguros(Long idTrazaServiciosSeguros) {
		this.idTrazaServiciosSeguros = idTrazaServiciosSeguros;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}

	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}

	public String getCadenaEntrada() {
		return cadenaEntrada;
	}

	public void setCadenaEntrada(String cadenaEntrada) {
		this.cadenaEntrada = cadenaEntrada;
	}

	public String getCadenaSalida() {
		return cadenaSalida;
	}

	public void setCadenaSalida(String cadenaSalida) {
		this.cadenaSalida = cadenaSalida;
	}

	public FmatfTcatTipoTrazaSeguros getFmatfTcatTipoTrazaSeguros() {
		return fmatfTcatTipoTrazaSeguros;
	}

	public void setFmatfTcatTipoTrazaSeguros(FmatfTcatTipoTrazaSeguros fmatfTcatTipoTrazaSeguros) {
		this.fmatfTcatTipoTrazaSeguros = fmatfTcatTipoTrazaSeguros;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getCadenaSalidaComplemento() {
		return cadenaSalidaComplemento;
	}

	public void setCadenaSalidaComplemento(String cadenaSalidaComplemento) {
		this.cadenaSalidaComplemento = cadenaSalidaComplemento;
	}

	

}