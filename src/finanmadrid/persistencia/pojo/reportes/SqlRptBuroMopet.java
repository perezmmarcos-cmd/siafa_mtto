package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.persistencia.pojo.ProspectoOperaciones;

@SuppressWarnings("serial")
public class SqlRptBuroMopet implements Serializable {

	private Long identificador;
	private Long idCredito;
	private String mopet;
	private Date fecha;
	private ProspectoOperaciones prospectoOperaciones;
	private Long contador;	
	private Long mopetTamanio;
	
	public SqlRptBuroMopet() {
		super();
	}
	
	public SqlRptBuroMopet(Long identificador, Long idCredito, String mopet,
			Date fecha, ProspectoOperaciones prospectoOperaciones,
			Long contador, Long mopetTamanio) {
		super();
		this.identificador = identificador;
		this.idCredito = idCredito;
		this.mopet = mopet;
		this.fecha = fecha;
		this.prospectoOperaciones = prospectoOperaciones;
		this.contador = contador;
		this.mopetTamanio = mopetTamanio;
	}

	public Long getMopetTamanio() {
		return mopetTamanio;
	}

	public void setMopetTamanio(Long mopetTamanio) {
		this.mopetTamanio = mopetTamanio;
	}

	public Long getContador() {
		return contador;
	}

	public void setContador(Long contador) {
		this.contador = contador;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Long getIdentificador() {
		return identificador;
	}


	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}


	public Long getIdCredito() {
		return idCredito;
	}


	public void setIdCredito(Long idCredito) {
		this.idCredito = idCredito;
	}


	public String getMopet() {
		return mopet;
	}


	public void setMopet(String mopet) {
		this.mopet = mopet;
	}




	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}


	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	
}
