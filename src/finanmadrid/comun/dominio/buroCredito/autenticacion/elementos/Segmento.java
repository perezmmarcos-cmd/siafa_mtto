package finanmadrid.comun.dominio.buroCredito.autenticacion.elementos;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.util.Tool;

public class Segmento {
	private static final Log log = LogFactory.getLog(Segmento.class);
	private TiposEtiquetaSegmento tipoEtiquetaSegmento;

	private List<Etiqueta> etiquetasList = new ArrayList<Etiqueta>();

		public boolean setEtiqueta(Etiqueta etiqueta) {
		if (containsEtiqueta(etiqueta)) {
			etiquetasList.set(etiqueta.getPosicion()-1, etiqueta);
			return true;
		}
		return false;
	}

	private boolean containsEtiqueta(Etiqueta etiqueta) {
		if(etiqueta.getPosicion()>0){
			if (etiquetasList.get(etiqueta.getPosicion()-1) != null) {
				if (etiquetasList.get(etiqueta.getPosicion()-1).getEtiquetaCampo()
						.equals(etiqueta.getEtiquetaCampo())) {
					return true;
				}
			}
		}
		return false;
	}

	public String getEtiquetaToString(Etiqueta etiqueta)throws FinanMadridException {
		if(etiqueta!=null && etiqueta.getValor()!=null){
			StringBuilder etiquetaString = new StringBuilder("");
			if (this.getTipoEtiquetaSegmento().longitudFija()) {
				if(Integer.parseInt(etiqueta.getLongitudMaxima())!=etiqueta.getValor().length()){
					throw new FinanMadridException("error.general","Petición a BC incorrecta; segmento/etiqueta ["+this.getTipoEtiquetaSegmento()+"/"+etiqueta.getNombre()+"], longitud fija/valor ["+etiqueta.getLongitudMaxima()+"/"+etiqueta.getValor()+"]");
				}
				if (containsEtiqueta(etiqueta)) {
					return etiqueta.getValor();
				}
			}else{
				//Truncar valor a maximo de caracteres 
				if(etiqueta.getValor().length()>Integer.parseInt(etiqueta.getLongitudMaxima())){
					log.error("Warning: Formando petición a BC, longitud de campo mayor; segmento/etiqueta ["+this.getTipoEtiquetaSegmento()+"/"+etiqueta.getNombre()+"], longitud max/valor ["+etiqueta.getLongitudMaxima()+"/"+etiqueta.getValor()+"]");
					etiqueta.setValor(Tool.truncarCadena(etiqueta.getValor(), Integer.parseInt(etiqueta.getLongitudMaxima())));
				}
			}
	
			if (containsEtiqueta(etiqueta)) {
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

	public List<Etiqueta> getEtiquetasList() {
		return etiquetasList;
	}

	public void setEtiquetasList(List<Etiqueta> etiquetasList) {
		this.etiquetasList = etiquetasList;
	}
	
	/*public String toString() {
		StringBuilder segmento = new StringBuilder("");
		for (Etiqueta etiqueta : getEtiquetasList()) {
			if (etiqueta != null && (etiqueta.getValor()!=null && (!etiqueta.getValor().equals(""))))
				segmento.append(getEtiquetaToString(etiqueta));
		}
		return segmento.toString();
	}*/
	
	public String segmentoToString() throws FinanMadridException {
		StringBuilder segmento = new StringBuilder("");
		for (Etiqueta etiqueta : getEtiquetasList()) {
			if (etiqueta != null && (etiqueta.getValor()!=null && (!etiqueta.getValor().equals(""))))
				segmento.append(getEtiquetaToString(etiqueta));
		}
		return segmento.toString();
	}
}
