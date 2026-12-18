package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaRecibosSegurosEnCeros implements Serializable {

	private Long   identificador;
	private Long   idOper;
	private Long   numeroRecibo;

	
	public SqlConsultaRecibosSegurosEnCeros() {
		super();
	}


	public SqlConsultaRecibosSegurosEnCeros(Long identificador, Long idOper, Long numeroRecibo) {
		super();
		this.identificador = identificador;
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}


	public Long getIdentificador() {
		return identificador;
	}


	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}


	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Long getNumeroRecibo() {
		return numeroRecibo;
	}


	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}


	
	
	
}