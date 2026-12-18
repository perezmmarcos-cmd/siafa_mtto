
package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.VariantesExtra;

public class DetallePagosExtForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 2623256544005458844L;
	
	private List<VariantesExtra> pagosIrregulares;
	private Long idSolicitud;

	/**
	 * @return the idSolicitud
	 */
	public Long getIdSolicitud() {
		return idSolicitud;
	}

	/**
	 * @param idSolicitud the idSolicitud to set
	 */
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}

	/**
	 * @return the pagosIrregulares
	 */
	public List<VariantesExtra> getPagosIrregulares() {
		if (pagosIrregulares == null){
			pagosIrregulares = new ArrayList<VariantesExtra>();
		}
		return pagosIrregulares;
	}

	/**
	 * @param pagosIrregulares the pagosIrregulares to set
	 */
	public void setPagosIrregulares(List<VariantesExtra> pagosIrregulares) {
		this.pagosIrregulares = pagosIrregulares;
	}
	

}
