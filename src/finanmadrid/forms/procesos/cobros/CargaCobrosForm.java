package finanmadrid.forms.procesos.cobros;

import hildebrando.framework.util.BitacoraError;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;

import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

//@SuppressWarnings("unchecked")
public class CargaCobrosForm extends BaseForm implements ValueObject 
{	
	private static final long serialVersionUID = 1L;
	private FormFile theFile;

	private String txtFechaPago = null;
	private String txtReferencia = null;
	private String txtArchivo = null;
	private String cboBancos = null;
	private String cboTipoArchivo = null;
	private String cboTipoAplicacion = null;
	private String msg = null;
	private String nombreArchivo = null;
	private String archivo = null;
	private String archivoNC = null;
	private String path = null;
	
	private List<NombreValor> lstBancos = null;
	private List<NombreValor> lstTipoArchivo = null;
	private List<NombreValor> lstTipoAplicacion = null;
	private List<CobrosBean> orderList;
	
	private List<CobrosBean> registros;
	private List<BitacoraError> bitacora;	
	private List<CobrosBean> registrosNoCobrados;	
	
	private String muestraTipo = null;
	private String muestraBitacora = null;
	private String muestraFiltro = null;
	private String muestraGuardar = null;
	private String muestraNC = null;	

	
	public String getMuestraNC() {
		return muestraNC;
	}

	public void setMuestraNC(String muestraNC) {
		this.muestraNC = muestraNC;
	}

	public String getMuestraFiltro() {
		return muestraFiltro;
	}

	public void setMuestraFiltro(String muestraFiltro) {
		this.muestraFiltro = muestraFiltro;
	}

	public String getMuestraBitacora() {
		return muestraBitacora;
	}

	public void setMuestraBitacora(String muestraBitacora) {
		this.muestraBitacora = muestraBitacora;
	}

	public String getMuestraTipo() {
		return muestraTipo;
	}

	public void setMuestraTipo(String muestraTipo) {
		this.muestraTipo = muestraTipo;
	}

	public String getTxtFechaPago() {
		return txtFechaPago;
	}

	public void setTxtFechaPago(String txtFechaPago) {
		this.txtFechaPago = txtFechaPago;
	}

	public String getCboTipoArchivo() {
		return cboTipoArchivo;
	}

	public void setCboTipoArchivo(String cboTipoArchivo) {
		this.cboTipoArchivo = cboTipoArchivo;
	}

	public List<NombreValor> getLstBancos() {
		return lstBancos;
	}

	public void setLstBancos(List<NombreValor> lstBancos) {
		this.lstBancos = lstBancos;
	}

	public List<NombreValor> getLstTipoArchivo() {
		return lstTipoArchivo;
	}

	public void setLstTipoArchivo(List<NombreValor> lstTipoArchivo) {
		this.lstTipoArchivo = lstTipoArchivo;
	}

	public String getCboBancos() {
		return cboBancos;
	}
	
	public void setCboBancos(String cboBancos) {
		this.cboBancos = cboBancos;
	}
	
	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);
		return errores;
	}

	public FormFile getTheFile() {
		return theFile;
	}

	public void setTheFile(FormFile theFile) {
		this.theFile = theFile;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public List<CobrosBean> getRegistros() {
		return registros;
	}

	public void setRegistros(List<CobrosBean> registros) {
		this.registros = registros;
	}

	public List<BitacoraError> getBitacora() {
		return bitacora;
	}

	public void setBitacora(List<BitacoraError> bitacora) {
		this.bitacora = bitacora;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getArchivo() {
		return archivo;
	}

	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}

	public String getTxtReferencia() {
		return txtReferencia;
	}

	public void setTxtReferencia(String txtReferencia) {
		this.txtReferencia = txtReferencia;
	}

	public String getTxtArchivo() {
		return txtArchivo;
	}

	public void setTxtArchivo(String txtArchivo) {
		this.txtArchivo = txtArchivo;
	}

	public List<NombreValor> getLstTipoAplicacion() {
		return lstTipoAplicacion;
	}

	public void setLstTipoAplicacion(List<NombreValor> lstTipoAplicacion) {
		this.lstTipoAplicacion = lstTipoAplicacion;
	}

	public String getCboTipoAplicacion() {
		return cboTipoAplicacion;
	}

	public void setCboTipoAplicacion(String cboTipoAplicacion) {
		this.cboTipoAplicacion = cboTipoAplicacion;
	}

	public String getMuestraGuardar() {
		return muestraGuardar;
	}

	public void setMuestraGuardar(String muestraGuardar) {
		this.muestraGuardar = muestraGuardar;
	}

	public void setOrderList(List<CobrosBean> orderList)
    {
        this.orderList = orderList;
    }
 
    public List<CobrosBean> getOrderList()
    {
        return this.orderList;
    }
 
    // this is the method that will be called to save
    //  the indexed properties when the form is saved
    public CobrosBean getOrderItem(int index)
    {
        // make sure that orderList is not null
        if(this.orderList == null)
        {
            this.orderList = new ArrayList<CobrosBean>();
        }
 
        // indexes do not come in order, populate empty spots
        while(index >= this.orderList.size())
        {
            this.orderList.add(new CobrosBean());
        }
 
        // return the requested item
        return orderList.get(index);
    }

	public List<CobrosBean> getRegistrosNoCobrados() {
		return registrosNoCobrados;
	}

	public void setRegistrosNoCobrados(List<CobrosBean> registrosNoCobrados) {
		this.registrosNoCobrados = registrosNoCobrados;
	}

	public String getArchivoNC() {
		return archivoNC;
	}

	public void setArchivoNC(String archivoNC) {
		this.archivoNC = archivoNC;
	}



}
