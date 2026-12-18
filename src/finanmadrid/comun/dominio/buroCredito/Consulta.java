package finanmadrid.comun.dominio.buroCredito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.exceptions.FinanMadridException;


public class Consulta {

	private String cadenaConsulta;
	private List<Segmento> segmentos = new ArrayList<Segmento>();
	private String respuesta;

	public void parsearConsulta()throws FinanMadridException{
		ParserConsulta parserConsulta= new ParserConsulta(segmentos);
		cadenaConsulta=parserConsulta.parsearConsulta();
	}
	
	public String getCadenaConsulta() {
		return cadenaConsulta;
	}

	public void setCadenaConsulta(String cadenaConsulta) {
		this.cadenaConsulta = cadenaConsulta;
	}

	public String getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}

	public List<Segmento> getSegmentos() {
		return segmentos;
	}

	public void setSegmentos(List<Segmento> segmentos) {
		this.segmentos = segmentos;
	}

}