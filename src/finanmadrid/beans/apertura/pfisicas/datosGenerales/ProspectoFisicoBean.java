package finanmadrid.beans.apertura.pfisicas.datosGenerales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

public class ProspectoFisicoBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	private ProspectosFisicos pFisica = null;
	private Prospecto accFisica = null;

	/**
	 * Se llena con DomicilioBean o algo mas
	 */
	private List<DomicilioBean> doms = new ArrayList<DomicilioBean>();

	/**
	 * Se llena con TelefonoBean o algo mas
	 */
	private List<TelefonoBean> tels = new ArrayList<TelefonoBean>();

	/**
	 * Usado para guardar una referencia personal como accesorio
	 */
	private RefPersonalAccesorioBean referenciaPersonalAccesorio = null;

	public RefPersonalAccesorioBean getReferenciaPersonalAccesorio() {
		if (referenciaPersonalAccesorio == null) {
			referenciaPersonalAccesorio = new RefPersonalAccesorioBean();
		}
		return referenciaPersonalAccesorio;
	}

	public void setReferenciaPersonalAccesorio(RefPersonalAccesorioBean referenciaPersonalAccesorio) {
		this.referenciaPersonalAccesorio = referenciaPersonalAccesorio;
	}

	public List<DomicilioBean> getDoms() {
		return doms;
	}

	public void setDoms(List<DomicilioBean> doms) {
		this.doms = doms;
	}

	public ProspectosFisicos getPFisica() {
		if (pFisica == null) {
			pFisica = new ProspectosFisicos();
		}
		return pFisica;
	}

	public ProspectosFisicos getpFisica() {
		if (pFisica == null) {
			pFisica = new ProspectosFisicos();
		}
		return pFisica;
	}

	public void setPFisica(ProspectosFisicos fisica) {
		pFisica = fisica;
	}

	public List<TelefonoBean> getTels() {
		return tels;
	}

	public void setTels(List<TelefonoBean> tels) {
		this.tels = tels;
	}

	public Prospecto getAccFisica() {
		return accFisica;
	}

	public void setAccFisica(Prospecto accFisica) {
		this.accFisica = accFisica;
	}
}
