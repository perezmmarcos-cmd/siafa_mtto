package finanmadrid.beans.documentos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.moral.MoralBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.ext.pojo.OperacionesExt;

@SuppressWarnings("unchecked")
public class DocAmortizacionBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Date fecha = new Date();
	private PersonaBean fis = null;
	private PersonaBean depositarioBean = null;
	private MoralBean mora =  null;
	private OperacionesExt contra = null;
	private List Avales = new ArrayList();
	private CotizadorForm cot = null;
	private SolicitudOperacionBean solBean = null;

	public SolicitudOperacionBean getSolBean() {
		return solBean;
	}

	public void setSolBean(SolicitudOperacionBean solBean) {
		this.solBean = solBean;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getName()
	{
		if(fis != null)
			return fis.getFis().getName();
		return mora.getMoral().getRazonsocial();
	}
	public String getDom()
	{
		if(fis != null)
			return fis.getDomStatus("S").getDomicilio();
		return mora.getDomStatus("S").getDomicilio();
	}
	public List getAvales() {
		return Avales;
	}

	public void setAvales(List avales) {
		Avales = avales;
	}

	public OperacionesExt getContra() {
		return contra;
	}

	public void setContra(OperacionesExt contra) {
		this.contra = contra;
	}

	public PersonaBean getFis() {
		return fis;
	}

	public void setFis(PersonaBean fis) {
		this.fis = fis;
	}

	public MoralBean getMora() {
		return mora;
	}

	public void setMora(MoralBean mora) {
		this.mora = mora;
	}

	public CotizadorForm getCot() {
		return cot;
	}

	public void setCot(CotizadorForm cot) {
		this.cot = cot;
	}	
	public String getDate(int field) // 0 day 1 name month 2 month 3 year
	{
		return Parser.getDate(field);
	}

	public PersonaBean getDepositarioBean() {
		return depositarioBean;
	}

	public void setDepositarioBean(PersonaBean depositarioBean) {
		this.depositarioBean = depositarioBean;
	}
}
