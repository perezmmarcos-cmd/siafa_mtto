package finanmadrid.beans.apertura.pmorales.aval;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public class DatosGeneralesMAvalBean 
{	
    private String txtRazonSocial;
    private String txtFechaEscrituraPub;
    private String txtCliRfc;
    
    private String txtNombreRepresentante;
    private String txtRFCRepresentante;
    
    private String txtEscrituraPub;
    private String txtFolioMercantilPub;
    private String txtNombreNotarioPub;
    private String txtNumNotarioPub;
    
    private String txtEscrituraPod;
    private String txtFechaEscrituraPod;
    private String txtFolioMercantilPod;
    private String txtNombreNotarioPod;
    private String txtNumNotarioPod;
    
    private String cboCalle;
    private String txtCalle;
    private String txtNoExt;
    private String txtNoInt;
    private String txtCP;
    private String cboEstado;
    private String cboCiudad;
    private String cboColonia;
    private String txtEmail;
    private String txtWeb;
    
    private String cboTipoTel1;
    private String txtLada1;
    private String txtTelefono1;
    private String txtExtension1;
    private String cboTipoTel2;
    private String txtLada2;
    private String txtTelefono2;
    private String txtExtension2;
    private String cboTipoTel3;
    private String txtLada3;
    private String txtTelefono3;
    private String txtExtension3;
    
    private String hdop;
    private String hdopt;
    private String hdipo;
    private String hdip;
    private String hdipm;
    private String hdiij;
    private String hdid;
    private String hdit1;
    private String hdit2;
    private String hdit3;
    
    private List listaCalles = null;	
	private List listaTelefonos = null;
    private List listEdo = null;	
	private List listCd = null;	
	private List listCol = null;	
	private String opCP = null; 
	private List listPres = null;

	public List getListPres() {
		if(listPres == null)
			listPres = new ArrayList();
		return listPres;
	}

	public void setListPres(List listPres) {
		this.listPres = listPres;
	}
	
    
    public List getListaCalles() {
		return listaCalles;
	}

	public void setListaCalles(List listaCalles) {
		this.listaCalles = listaCalles;
	}

	public List getListaTelefonos() {
		return listaTelefonos;
	}

	public void setListaTelefonos(List listaTelefonos) {
		this.listaTelefonos = listaTelefonos;
	}

	public void setListEdo(List listEdo) {
		this.listEdo = listEdo;
	}

	public void setListCd(List listCd) {
		this.listCd = listCd;
	}

	public void setListCol(List listCol) {
		this.listCol = listCol;
	}

	public String getOpCP() {
		return opCP;
	}

	public void setOpCP(String opCP) {
		this.opCP = opCP;
	}

	
	/**
	 * @return the cboCalle
	 */
	public String getCboCalle() {
		return cboCalle;
	}

	/**
	 * @param cboCalle the cboCalle to set
	 */
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}

	/**
	 * @return the cboCiudad
	 */
	public String getCboCiudad() {
		return cboCiudad;
	}

	/**
	 * @param cboCiudad the cboCiudad to set
	 */
	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}

	/**
	 * @return the cboColonia
	 */
	public String getCboColonia() {
		return cboColonia;
	}

	/**
	 * @param cboColonia the cboColonia to set
	 */
	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}

	/**
	 * @return the cboEstado
	 */
	public String getCboEstado() {
		return cboEstado;
	}

	/**
	 * @param cboEstado the cboEstado to set
	 */
	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}

	/**
	 * @return the cboTipoTel1
	 */
	public String getCboTipoTel1() {
		return cboTipoTel1;
	}

	/**
	 * @param cboTipoTel1 the cboTipoTel1 to set
	 */
	public void setCboTipoTel1(String cboTipoTel1) {
		this.cboTipoTel1 = cboTipoTel1;
	}

	/**
	 * @return the cboTipoTel2
	 */
	public String getCboTipoTel2() {
		return cboTipoTel2;
	}

	/**
	 * @param cboTipoTel2 the cboTipoTel2 to set
	 */
	public void setCboTipoTel2(String cboTipoTel2) {
		this.cboTipoTel2 = cboTipoTel2;
	}

	/**
	 * @return the cboTipoTel3
	 */
	public String getCboTipoTel3() {
		return cboTipoTel3;
	}

	/**
	 * @param cboTipoTel3 the cboTipoTel3 to set
	 */
	public void setCboTipoTel3(String cboTipoTel3) {
		this.cboTipoTel3 = cboTipoTel3;
	}

	/**
	 * @return the hdid
	 */
	public String getHdid() {
		return hdid;
	}

	/**
	 * @param hdid the hdid to set
	 */
	public void setHdid(String hdid) {
		this.hdid = hdid;
	}

	/**
	 * @return the hdiij
	 */
	public String getHdiij() {
		return hdiij;
	}

	/**
	 * @param hdiij the hdiij to set
	 */
	public void setHdiij(String hdiij) {
		this.hdiij = hdiij;
	}

	/**
	 * @return the hdip
	 */
	public String getHdip() {
		return hdip;
	}

	/**
	 * @param hdip the hdip to set
	 */
	public void setHdip(String hdip) {
		this.hdip = hdip;
	}

	/**
	 * @return the hdipm
	 */
	public String getHdipm() {
		return hdipm;
	}

	/**
	 * @param hdipm the hdipm to set
	 */
	public void setHdipm(String hdipm) {
		this.hdipm = hdipm;
	}

	/**
	 * @return the hdipo
	 */
	public String getHdipo() {
		return hdipo;
	}

	/**
	 * @param hdipo the hdipo to set
	 */
	public void setHdipo(String hdipo) {
		this.hdipo = hdipo;
	}

	/**
	 * @return the hdit1
	 */
	public String getHdit1() {
		return hdit1;
	}

	/**
	 * @param hdit1 the hdit1 to set
	 */
	public void setHdit1(String hdit1) {
		this.hdit1 = hdit1;
	}

	/**
	 * @return the hdit2
	 */
	public String getHdit2() {
		return hdit2;
	}

	/**
	 * @param hdit2 the hdit2 to set
	 */
	public void setHdit2(String hdit2) {
		this.hdit2 = hdit2;
	}

	/**
	 * @return the hdit3
	 */
	public String getHdit3() {
		return hdit3;
	}

	/**
	 * @param hdit3 the hdit3 to set
	 */
	public void setHdit3(String hdit3) {
		this.hdit3 = hdit3;
	}

	/**
	 * @return the hdop
	 */
	public String getHdop() {
		return hdop;
	}

	/**
	 * @param hdop the hdop to set
	 */
	public void setHdop(String hdop) {
		this.hdop = hdop;
	}

	/**
	 * @return the hdopt
	 */
	public String getHdopt() {
		return hdopt;
	}

	/**
	 * @param hdopt the hdopt to set
	 */
	public void setHdopt(String hdopt) {
		this.hdopt = hdopt;
	}

	/**
	 * @return the txtCalle
	 */
	public String getTxtCalle() {
		return txtCalle;
	}

	/**
	 * @param txtCalle the txtCalle to set
	 */
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}

	/**
	 * @return the txtCliRfc
	 */
	public String getTxtCliRfc() {
		return txtCliRfc;
	}

	/**
	 * @param txtCliRfc the txtCliRfc to set
	 */
	public void setTxtCliRfc(String txtCliRfc) {
		this.txtCliRfc = txtCliRfc;
	}

	/**
	 * @return the txtCP
	 */
	public String getTxtCP() {
		return txtCP;
	}

	/**
	 * @param txtCP the txtCP to set
	 */
	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}

	/**
	 * @return the txtEmail
	 */
	public String getTxtEmail() {
		return txtEmail;
	}

	/**
	 * @param txtEmail the txtEmail to set
	 */
	public void setTxtEmail(String txtEmail) {
		this.txtEmail = txtEmail;
	}

	/**
	 * @return the txtEscrituraPod
	 */
	public String getTxtEscrituraPod() {
		return txtEscrituraPod;
	}

	/**
	 * @param txtEscrituraPod the txtEscrituraPod to set
	 */
	public void setTxtEscrituraPod(String txtEscrituraPod) {
		this.txtEscrituraPod = txtEscrituraPod;
	}

	/**
	 * @return the txtEscrituraPub
	 */
	public String getTxtEscrituraPub() {
		return txtEscrituraPub;
	}

	/**
	 * @param txtEscrituraPub the txtEscrituraPub to set
	 */
	public void setTxtEscrituraPub(String txtEscrituraPub) {
		this.txtEscrituraPub = txtEscrituraPub;
	}

	/**
	 * @return the txtExtension1
	 */
	public String getTxtExtension1() {
		return txtExtension1;
	}

	/**
	 * @param txtExtension1 the txtExtension1 to set
	 */
	public void setTxtExtension1(String txtExtension1) {
		this.txtExtension1 = txtExtension1;
	}

	/**
	 * @return the txtExtension2
	 */
	public String getTxtExtension2() {
		return txtExtension2;
	}

	/**
	 * @param txtExtension2 the txtExtension2 to set
	 */
	public void setTxtExtension2(String txtExtension2) {
		this.txtExtension2 = txtExtension2;
	}

	/**
	 * @return the txtExtension3
	 */
	public String getTxtExtension3() {
		return txtExtension3;
	}

	/**
	 * @param txtExtension3 the txtExtension3 to set
	 */
	public void setTxtExtension3(String txtExtension3) {
		this.txtExtension3 = txtExtension3;
	}

	/**
	 * @return the txtFechaEscrituraPod
	 */
	public String getTxtFechaEscrituraPod() {
		return txtFechaEscrituraPod;
	}

	/**
	 * @param txtFechaEscrituraPod the txtFechaEscrituraPod to set
	 */
	public void setTxtFechaEscrituraPod(String txtFechaEscrituraPod) {
		this.txtFechaEscrituraPod = txtFechaEscrituraPod;
	}

	/**
	 * @return the txtFechaEscrituraPub
	 */
	public String getTxtFechaEscrituraPub() {
		return txtFechaEscrituraPub;
	}

	/**
	 * @param txtFechaEscrituraPub the txtFechaEscrituraPub to set
	 */
	public void setTxtFechaEscrituraPub(String txtFechaEscrituraPub) {
		this.txtFechaEscrituraPub = txtFechaEscrituraPub;
	}

	/**
	 * @return the txtFolioMercantilPod
	 */
	public String getTxtFolioMercantilPod() {
		return txtFolioMercantilPod;
	}

	/**
	 * @param txtFolioMercantilPod the txtFolioMercantilPod to set
	 */
	public void setTxtFolioMercantilPod(String txtFolioMercantilPod) {
		this.txtFolioMercantilPod = txtFolioMercantilPod;
	}

	/**
	 * @return the txtFolioMercantilPub
	 */
	public String getTxtFolioMercantilPub() {
		return txtFolioMercantilPub;
	}

	/**
	 * @param txtFolioMercantilPub the txtFolioMercantilPub to set
	 */
	public void setTxtFolioMercantilPub(String txtFolioMercantilPub) {
		this.txtFolioMercantilPub = txtFolioMercantilPub;
	}

	/**
	 * @return the txtLada1
	 */
	public String getTxtLada1() {
		return txtLada1;
	}

	/**
	 * @param txtLada1 the txtLada1 to set
	 */
	public void setTxtLada1(String txtLada1) {
		this.txtLada1 = txtLada1;
	}

	/**
	 * @return the txtLada2
	 */
	public String getTxtLada2() {
		return txtLada2;
	}

	/**
	 * @param txtLada2 the txtLada2 to set
	 */
	public void setTxtLada2(String txtLada2) {
		this.txtLada2 = txtLada2;
	}

	/**
	 * @return the txtLada3
	 */
	public String getTxtLada3() {
		return txtLada3;
	}

	/**
	 * @param txtLada3 the txtLada3 to set
	 */
	public void setTxtLada3(String txtLada3) {
		this.txtLada3 = txtLada3;
	}

	/**
	 * @return the txtNoExt
	 */
	public String getTxtNoExt() {
		return txtNoExt;
	}

	/**
	 * @param txtNoExt the txtNoExt to set
	 */
	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}

	/**
	 * @return the txtNoInt
	 */
	public String getTxtNoInt() {
		return txtNoInt;
	}

	/**
	 * @param txtNoInt the txtNoInt to set
	 */
	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}

	/**
	 * @return the txtNombreNotarioPod
	 */
	public String getTxtNombreNotarioPod() {
		return txtNombreNotarioPod;
	}

	/**
	 * @param txtNombreNotarioPod the txtNombreNotarioPod to set
	 */
	public void setTxtNombreNotarioPod(String txtNombreNotarioPod) {
		this.txtNombreNotarioPod = txtNombreNotarioPod;
	}

	/**
	 * @return the txtNombreNotarioPub
	 */
	public String getTxtNombreNotarioPub() {
		return txtNombreNotarioPub;
	}

	/**
	 * @param txtNombreNotarioPub the txtNombreNotarioPub to set
	 */
	public void setTxtNombreNotarioPub(String txtNombreNotarioPub) {
		this.txtNombreNotarioPub = txtNombreNotarioPub;
	}

	/**
	 * @return the txtNombreRepresentante
	 */
	public String getTxtNombreRepresentante() {
		return txtNombreRepresentante;
	}

	/**
	 * @param txtNombreRepresentante the txtNombreRepresentante to set
	 */
	public void setTxtNombreRepresentante(String txtNombreRepresentante) {
		this.txtNombreRepresentante = txtNombreRepresentante;
	}

	/**
	 * @return the txtNumNotarioPod
	 */
	public String getTxtNumNotarioPod() {
		return txtNumNotarioPod;
	}

	/**
	 * @param txtNumNotarioPod the txtNumNotarioPod to set
	 */
	public void setTxtNumNotarioPod(String txtNumNotarioPod) {
		this.txtNumNotarioPod = txtNumNotarioPod;
	}

	/**
	 * @return the txtNumNotarioPub
	 */
	public String getTxtNumNotarioPub() {
		return txtNumNotarioPub;
	}

	/**
	 * @param txtNumNotarioPub the txtNumNotarioPub to set
	 */
	public void setTxtNumNotarioPub(String txtNumNotarioPub) {
		this.txtNumNotarioPub = txtNumNotarioPub;
	}

	/**
	 * @return the txtRazonSocial
	 */
	public String getTxtRazonSocial() {
		return txtRazonSocial;
	}

	/**
	 * @param txtRazonSocial the txtRazonSocial to set
	 */
	public void setTxtRazonSocial(String txtRazonSocial) {
		this.txtRazonSocial = txtRazonSocial;
	}

	/**
	 * @return the txtRFCRepresentante
	 */
	public String getTxtRFCRepresentante() {
		return txtRFCRepresentante;
	}

	/**
	 * @param txtRFCRepresentante the txtRFCRepresentante to set
	 */
	public void setTxtRFCRepresentante(String txtRFCRepresentante) {
		this.txtRFCRepresentante = txtRFCRepresentante;
	}

	/**
	 * @return the txtTelefono1
	 */
	public String getTxtTelefono1() {
		return txtTelefono1;
	}

	/**
	 * @param txtTelefono1 the txtTelefono1 to set
	 */
	public void setTxtTelefono1(String txtTelefono1) {
		this.txtTelefono1 = txtTelefono1;
	}

	/**
	 * @return the txtTelefono2
	 */
	public String getTxtTelefono2() {
		return txtTelefono2;
	}

	/**
	 * @param txtTelefono2 the txtTelefono2 to set
	 */
	public void setTxtTelefono2(String txtTelefono2) {
		this.txtTelefono2 = txtTelefono2;
	}

	/**
	 * @return the txtTelefono3
	 */
	public String getTxtTelefono3() {
		return txtTelefono3;
	}

	/**
	 * @param txtTelefono3 the txtTelefono3 to set
	 */
	public void setTxtTelefono3(String txtTelefono3) {
		this.txtTelefono3 = txtTelefono3;
	}

	/**
	 * @return the txtWeb
	 */
	public String getTxtWeb() {
		return txtWeb;
	}

	/**
	 * @param txtWeb the txtWeb to set
	 */
	public void setTxtWeb(String txtWeb) {
		this.txtWeb = txtWeb;
	}  
	
	public List getListCd() {
		if (listCd == null)
			listCd = new ArrayList();
		return listCd;
	}
	
	public List getListCol() {
		if (listCol == null)
			listCol = new ArrayList();
		return listCol;
	}
	
	public List getListEdo() {
		if (listEdo == null)
			listEdo = new ArrayList();
		return listEdo;
	}


}
