package finanmadrid.forms.catalogos;

import java.util.List;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("unchecked")
public class CatNivelesForm extends ActionForm
{
	private static final long serialVersionUID = 1L;

	private String cboNiveles;
	private String cboPais;
	private String cboCia;
	private String cboNivel1;
	private String cboNivel2;
	private String cboNivel3;
	private String cboNivel4;
	private String cboNivel5;
	
	private String txtNivel1;
	private String txtNivel2;
	private String txtNivel3;
	private String txtNivel4;
	private String txtNivel5;
	
	private String muestraCbo;
	private String muestraCbo2;
	private String muestraCbo3;
	private String muestraCbo4;
	private String muestraCbo5;
	private String muestraTxt;
	private String muestraTxt2;
	private String muestraTxt3;
	private String muestraTxt4;
	private String muestraTxt5;
	
	private String muestraPDF;
	
	private List lstNiveles;
	private List lstPais;
	private List lstCia;
	private List lstNivel1;
	private List lstNivel2;
	private List lstNivel3;
	private List lstNivel4;
	private List lstNivel5;
	
	private String op;
	private String hdmodif;
	
	private String usr;
	private String idUsr;
	
	private String msg;
	
	
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getCboNiveles() {
		return cboNiveles;
	}
	public void setCboNiveles(String cboNiveles) {
		this.cboNiveles = cboNiveles;
	}
	public String getCboPais() {
		return cboPais;
	}
	public void setCboPais(String cboPais) {
		this.cboPais = cboPais;
	}
	public String getCboCia() {
		return cboCia;
	}
	public void setCboCia(String cboCia) {
		this.cboCia = cboCia;
	}
	public String getCboNivel1() {
		return cboNivel1;
	}
	public void setCboNivel1(String cboNivel1) {
		this.cboNivel1 = cboNivel1;
	}
	public String getCboNivel2() {
		return cboNivel2;
	}
	public void setCboNivel2(String cboNivel2) {
		this.cboNivel2 = cboNivel2;
	}
	public String getCboNivel3() {
		return cboNivel3;
	}
	public void setCboNivel3(String cboNivel3) {
		this.cboNivel3 = cboNivel3;
	}
	public String getCboNivel4() {
		return cboNivel4;
	}
	public void setCboNivel4(String cboNivel4) {
		this.cboNivel4 = cboNivel4;
	}
	public String getCboNivel5() {
		return cboNivel5;
	}
	public void setCboNivel5(String cboNivel5) {
		this.cboNivel5 = cboNivel5;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public String getHdmodif() {
		return hdmodif;
	}
	public void setHdmodif(String hdmodif) {
		this.hdmodif = hdmodif;
	}
	public String getUsr() {
		return usr;
	}
	public void setUsr(String usr) {
		this.usr = usr;
	}
	public String getIdUsr() {
		return idUsr;
	}
	public void setIdUsr(String idUsr) {
		this.idUsr = idUsr;
	}
	public List getLstNiveles() {
		return lstNiveles;
	}
	public void setLstNiveles(List lstNiveles) {
		this.lstNiveles = lstNiveles;
	}
	public List getLstPais() {
		return lstPais;
	}
	public void setLstPais(List lstPais) {
		this.lstPais = lstPais;
	}
	public List getLstCia() {
		return lstCia;
	}
	public void setLstCia(List lstCia) {
		this.lstCia = lstCia;
	}
	public List getLstNivel1() {
		return lstNivel1;
	}
	public void setLstNivel1(List lstNivel1) {
		this.lstNivel1 = lstNivel1;
	}
	public List getLstNivel2() {
		return lstNivel2;
	}
	public void setLstNivel2(List lstNivel2) {
		this.lstNivel2 = lstNivel2;
	}
	public List getLstNivel3() {
		return lstNivel3;
	}
	public void setLstNivel3(List lstNivel3) {
		this.lstNivel3 = lstNivel3;
	}
	public List getLstNivel4() {
		return lstNivel4;
	}
	public void setLstNivel4(List lstNivel4) {
		this.lstNivel4 = lstNivel4;
	}
	public List getLstNivel5() {
		return lstNivel5;
	}
	public void setLstNivel5(List lstNivel5) {
		this.lstNivel5 = lstNivel5;
	}
	public String getMuestraCbo() {
		return muestraCbo;
	}
	public void setMuestraCbo(String muestraCbo) {
		this.muestraCbo = muestraCbo;
	}
	public String getMuestraTxt() {
		return muestraTxt;
	}
	public void setMuestraTxt(String muestraTxt) {
		this.muestraTxt = muestraTxt;
	}
	public String getTxtNivel1() {
		return txtNivel1;
	}
	public void setTxtNivel1(String txtNivel1) {
		this.txtNivel1 = txtNivel1;
	}
	public String getTxtNivel2() {
		return txtNivel2;
	}
	public void setTxtNivel2(String txtNivel2) {
		this.txtNivel2 = txtNivel2;
	}
	public String getTxtNivel3() {
		return txtNivel3;
	}
	public void setTxtNivel3(String txtNivel3) {
		this.txtNivel3 = txtNivel3;
	}
	public String getTxtNivel4() {
		return txtNivel4;
	}
	public void setTxtNivel4(String txtNivel4) {
		this.txtNivel4 = txtNivel4;
	}
	public String getTxtNivel5() {
		return txtNivel5;
	}
	public void setTxtNivel5(String txtNivel5) {
		this.txtNivel5 = txtNivel5;
	}
	public String getMuestraCbo2() {
		return muestraCbo2;
	}
	public void setMuestraCbo2(String muestraCbo2) {
		this.muestraCbo2 = muestraCbo2;
	}
	public String getMuestraCbo3() {
		return muestraCbo3;
	}
	public void setMuestraCbo3(String muestraCbo3) {
		this.muestraCbo3 = muestraCbo3;
	}
	public String getMuestraCbo4() {
		return muestraCbo4;
	}
	public void setMuestraCbo4(String muestraCbo4) {
		this.muestraCbo4 = muestraCbo4;
	}
	public String getMuestraCbo5() {
		return muestraCbo5;
	}
	public void setMuestraCbo5(String muestraCbo5) {
		this.muestraCbo5 = muestraCbo5;
	}
	public String getMuestraTxt2() {
		return muestraTxt2;
	}
	public void setMuestraTxt2(String muestraTxt2) {
		this.muestraTxt2 = muestraTxt2;
	}
	public String getMuestraTxt3() {
		return muestraTxt3;
	}
	public void setMuestraTxt3(String muestraTxt3) {
		this.muestraTxt3 = muestraTxt3;
	}
	public String getMuestraTxt4() {
		return muestraTxt4;
	}
	public void setMuestraTxt4(String muestraTxt4) {
		this.muestraTxt4 = muestraTxt4;
	}
	public String getMuestraTxt5() {
		return muestraTxt5;
	}
	public void setMuestraTxt5(String muestraTxt5) {
		this.muestraTxt5 = muestraTxt5;
	}
	public String getMuestraPDF() {
		return muestraPDF;
	}
	public void setMuestraPDF(String muestraPDF) {
		this.muestraPDF = muestraPDF;
	}
}
