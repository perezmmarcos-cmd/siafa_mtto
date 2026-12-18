/*
 * DatosGeneralesForm.java
 *
 * Created on 14 de junio de 2007, 12:59 PM
 */

package finanmadrid.forms.apertura.pmorales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.Nivelable;


/**
 *
 * @author rlezama
 * @version 0.0.1
 * 		20080614JBalderas
 * @version 0.0.2
 * 		20091124amarroquin
 * @version 0.0.3
 */

@SuppressWarnings("unchecked")
public class DatosGeneralesTitularForm extends DatosGeneralesMoralesForm implements Nivelable {
	private static final long serialVersionUID = 1L;
	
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
    
    private String cboNivel1 = null;
	private String cboNivel2 = null;
	private String cboNivel3 = null;
	private String cboNivel4 = null;
	private String cboNivel5 = null;
	
	private List lstNivel1 = new ArrayList();
	private List lstNivel2 = new ArrayList();
	private List lstNivel3 = new ArrayList();
	private List lstNivel4 = new ArrayList();
	private List lstNivel5 = new ArrayList();
	private Long idUsr;
	
	public Long getIdUsr() {
		return idUsr;
	}
	public void setIdUsr(Long idUsr) {
		this.idUsr = idUsr;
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
}
