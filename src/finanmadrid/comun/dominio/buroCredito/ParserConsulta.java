package finanmadrid.comun.dominio.buroCredito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.exceptions.FinanMadridException;


public class ParserConsulta {
	private final List<Segmento> segmentos = new ArrayList<Segmento>();

	public ParserConsulta(List<Segmento> segmentos) {
		this.segmentos.addAll(segmentos);
	}

	public String parsearConsulta()throws FinanMadridException {
		StringBuilder cadenaConsulta= new StringBuilder("");
		
		for(Segmento segmento: segmentos){
			for(Etiqueta etiqueta : segmento.getEtiquetasList()){
				if(etiqueta!=null)
					cadenaConsulta.append(segmento.getEtiquetaToString(etiqueta));
			}
		}
		return cadenaConsulta.toString();
	}
}
