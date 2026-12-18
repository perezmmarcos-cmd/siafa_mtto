package finanmadrid.comun.dominio.buroCredito.autenticacion.elementos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SegmentoSalida {

	private TiposEtiquetaSegmento tipoEtiquetaSegmento;

	private Map<String, Etiqueta> etiquetas = new HashMap<String, Etiqueta>();
	
	private List<Etiqueta> etiquetasLista = new ArrayList<Etiqueta>();

	public Map<String, Etiqueta> getEtiquetas() {
		return etiquetas;
	}

	public void setEtiquetas(Map<String, Etiqueta> etiquetas) {
		this.etiquetas = etiquetas;
	}

	public boolean setEtiqueta(Etiqueta etiqueta) {
		etiquetas.put(etiqueta.getEtiquetaCampo(), etiqueta);
		return true;
	}

	public String getEtiquetaToString(Etiqueta etiqueta) {
		StringBuilder etiquetaString = new StringBuilder("");
		if (this.getTipoEtiquetaSegmento().longitudFija()) {
			if (etiquetas.containsKey(etiqueta.getEtiquetaCampo())) {
				return etiqueta.getValor();
			}

		}

		if (etiquetas.containsKey(etiqueta.getEtiquetaCampo())) {
			// etiqueta
			etiquetaString = new StringBuilder("");
			etiquetaString.append(etiqueta.getEtiquetaCampo());

			// longitud en dos digitos
			int longitud = etiqueta.getValor().length();
			etiquetaString.append((longitud > 9) ? longitud + "" : "0"
					+ longitud);

			// valor
			etiquetaString.append(etiqueta.getValor());
			return etiquetaString.toString();
		}
		return "";
	}

	public TiposEtiquetaSegmento getTipoEtiquetaSegmento() {
		return tipoEtiquetaSegmento;
	}

	public void setTipoEtiquetaSegmento(
			TiposEtiquetaSegmento tipoEtiquetaSegmento) {
		this.tipoEtiquetaSegmento = tipoEtiquetaSegmento;
	}

	public List<Etiqueta> getEtiquetasLista() {
		return etiquetasLista;
	}

	public void setEtiquetasLista(List<Etiqueta> etiquetasLista) {
		this.etiquetasLista = etiquetasLista;
	}
	
	

}
