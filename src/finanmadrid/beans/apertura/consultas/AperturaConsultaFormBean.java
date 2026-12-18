/*
 * AperturaConsultaFormBean.java
 * 
 * Created on 22/06/2007, 09:09:02 AM
 * 
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package finanmadrid.beans.apertura.consultas;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;

/**
 *
 * @author rlezama
 */
@SuppressWarnings("unchecked")
public class AperturaConsultaFormBean implements ValueObject 
{

	private static final long serialVersionUID = 1L;
	private String txtRfcPres;
    private String txtNombre;
    private String txtPaterno;
    private String txtMaterno;
    //----------------------------------	
	private String cboPrescriptor;
    private String cboTipoPersona;
    private String txtRfcCli;
    private String txtNombreCli;
    private String txtPaternoCli;
    private String txtMaternoCli;
    private String cboEstatus;
	private List listEstatus;
    private String txtIdProsOper;
    private String txtFecIni;
    private String txtFecFin;
    private String op;
    private String row;
    private String hdmodif;
    private String muestraModifica = "N";
    
    public String getMuestraModifica() {
		return muestraModifica;
	}

	public void setMuestraModifica(String muestraModifica) {
		this.muestraModifica = muestraModifica;
	}

	public AperturaConsultaFormBean() {
    }

    public String getCboPrescriptor() {
        return cboPrescriptor;
    }

    public void setCboPrescriptor(String cboPrescriptor) {
        this.cboPrescriptor = cboPrescriptor;
    }

    public String getCboTipoPersona() {
        return cboTipoPersona;
    }

    public void setCboTipoPersona(String cboTipoPersona) {
        this.cboTipoPersona = cboTipoPersona;
    }

    public String getTxtRfcCli() {
        return txtRfcCli;
    }

    public void setTxtRfcCli(String txtRfcCli) {
        this.txtRfcCli = txtRfcCli;
    }

    public String getTxtNombreCli() {
        return txtNombreCli;
    }

    public void setTxtNombreCli(String txtNombreCli) {
        this.txtNombreCli = txtNombreCli;
    }

    public String getTxtPaternoCli() {
        return txtPaternoCli;
    }

    public void setTxtPaternoCli(String txtPaternoCli) {
        this.txtPaternoCli = txtPaternoCli;
    }

    public String getTxtMaternoCli() {
        return txtMaternoCli;
    }

    public void setTxtMaternoCli(String txtMaternoCli) {
        this.txtMaternoCli = txtMaternoCli;
    }

    public String getCboEstatus() {
        return cboEstatus;
    }

    public void setCboEstatus(String cboEstatus) {
        this.cboEstatus = cboEstatus;
    }

    public String getTxtIdProsOper() {
        return txtIdProsOper;
    }

    public void setTxtIdProsOper(String txtIdProsOper) {
        this.txtIdProsOper = txtIdProsOper;
    }

    public String getTxtFecIni() {
        return txtFecIni;
    }

    public void setTxtFecIni(String txtFecIni) {
        this.txtFecIni = txtFecIni;
    }

    public String getTxtFecFin() {
        return txtFecFin;
    }

    public void setTxtFecFin(String txtFecFin) {
        this.txtFecFin = txtFecFin;
    }

	/**
	 * @return the hdmodif
	 */
	public String getHdmodif() {
		return hdmodif;
	}

	/**
	 * @param hdmodif the hdmodif to set
	 */
	public void setHdmodif(String hdmodif) {
		this.hdmodif = hdmodif;
	}	

	public java.util.List getListEstatus() {
		return listEstatus;
	}

	public void setListEstatus(java.util.List listEstatus) {
		this.listEstatus = listEstatus;
	}

	public String getTxtRfcPres() {
		return txtRfcPres;
	}

	public void setTxtRfcPres(String txtRfcPres) {
		this.txtRfcPres = txtRfcPres;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getRow() {
		return row;
	}

	public void setRow(String row) {
		this.row = row;
	}   
}
