package finanmadrid.forms.apertura.documentos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.documentos.FisicaDocBean;
import finanmadrid.beans.apertura.documentos.MoralDocBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("unchecked")
public class DocumentosEditarForm extends BaseForm implements ValueObject{
	private static final long serialVersionUID = 1L;

	
	private Long idProsOper;
	private Long idPersona;
	private Long tipoPersona;
	
	//personas fisicas de la operacion
	private ArrayList fisDoc = null;
	//personas morales de la operaion
	private ArrayList morDoc = null;
	
	private List listEdo = new ArrayList();
	private List listCd = new ArrayList();
	private List listCol = new ArrayList();
	
	private List listTpCalle = new ArrayList();
	private List listTpTel = new ArrayList();

	//depositario
	private String depo = null;
	private String depPat = "";
	private String depMat = "";
	private String depNom = "";
	private String depRfc = "";
	private String depNoExt = "";
	private String depNoInt = "";
	private String depCp = "";
	private String cboDepEdo = "";
	private String cboDepCd = "";
	private String cboDepCol = "";
	private String cboDepTpTel = "";
	private String depLada = "";
	private String depTel = "";
	private String cboDepTpCalle = "";
	private String depCalle = "";
	private String depFechaNacimiento = "";
	
	private String fechaIdentificacionExpiraF; 
	private String fechaIdentificacionExpiraM;
	
	private String fechaIdentificacionExpiraFaval;
	private String fechaIdentificacionExpiraMaval;
	
	private boolean muestraBotonRegresa =false;
	private String controlValidaExpedientes;
	
	public String getControlValidaExpedientes() {
		return controlValidaExpedientes;
	}
	public void setControlValidaExpedientes(String controlValidaExpedientes) {
		this.controlValidaExpedientes = controlValidaExpedientes;
	}
	public boolean isMuestraBotonRegresa() {
		return muestraBotonRegresa;
	}
	public void setMuestraBotonRegresa(boolean muestraBotonRegresa) {
		this.muestraBotonRegresa = muestraBotonRegresa;
	}
	public String getFechaIdentificacionExpiraFaval() {
		return fechaIdentificacionExpiraFaval;
	}
	public void setFechaIdentificacionExpiraFaval(
			String fechaIdentificacionExpiraFaval) {
		this.fechaIdentificacionExpiraFaval = fechaIdentificacionExpiraFaval;
	}
	public String getFechaIdentificacionExpiraMaval() {
		return fechaIdentificacionExpiraMaval;
	}
	public void setFechaIdentificacionExpiraMaval(
			String fechaIdentificacionExpiraMaval) {
		this.fechaIdentificacionExpiraMaval = fechaIdentificacionExpiraMaval;
	}
	public String getFechaIdentificacionExpiraF() {
		return fechaIdentificacionExpiraF;
	}
	public void setFechaIdentificacionExpiraF(String fechaIdentificacionExpiraF) {
		this.fechaIdentificacionExpiraF = fechaIdentificacionExpiraF;
	}
	public String getFechaIdentificacionExpiraM() {
		return fechaIdentificacionExpiraM;
	}
	public void setFechaIdentificacionExpiraM(String fechaIdentificacionExpiraM) {
		this.fechaIdentificacionExpiraM = fechaIdentificacionExpiraM;
	}
	public ArrayList getFisDoc() {
		return fisDoc;
	}
	public void setFisDoc(ArrayList fisDoc) {
		this.fisDoc = fisDoc;
	}
	public ArrayList getMorDoc() {
		return morDoc;
	}
	public void setMorDoc(ArrayList morDoc) {
		this.morDoc = morDoc;
	}
	
	public FisicaDocBean getDataFisDoc(int index)
	{
		if(fisDoc == null)
			fisDoc = new ArrayList();
		if(fisDoc.size() <= index)
		{	
			for(int i = fisDoc.size(); i <= index; i++)
				fisDoc.add(i, new FisicaDocBean());	
		}			
		return (FisicaDocBean)fisDoc.get(index);
	}
	public MoralDocBean getDataMorDoc(int index)
	{
		if(morDoc == null)
			morDoc = new ArrayList();
		if(morDoc.size() <= index)
		{	
			for(int i = morDoc.size(); i <= index; i++)
				morDoc.add(i, new MoralDocBean());	
		}			
		return (MoralDocBean)morDoc.get(index);
	}
	
	public void  setDataFisDoc(int index, FisicaDocBean value )
	{
		fisDoc.set(index, value);
	}
	public void  setDataMorDoc(int index, MoralDocBean value )
	{
		morDoc.set(index, value);
	}
	
	public void reset()
	{
		fisDoc = new ArrayList();
		morDoc = new ArrayList();
	}
	public String getDepo() {
		return depo;
	}
	public void setDepo(String depo) {
		this.depo = depo;
	}
	public String getCboDepCd() {
		return cboDepCd;
	}
	public void setCboDepCd(String cboDepCd) {
		this.cboDepCd = cboDepCd;
	}
	public String getCboDepCol() {
		return cboDepCol;
	}
	public void setCboDepCol(String cboDepCol) {
		this.cboDepCol = cboDepCol;
	}
	public String getCboDepEdo() {
		return cboDepEdo;
	}
	public void setCboDepEdo(String cboDepEdo) {
		this.cboDepEdo = cboDepEdo;
	}
	public String getCboDepTpTel() {
		return cboDepTpTel;
	}
	public void setCboDepTpTel(String cboDepTpTel) {
		this.cboDepTpTel = cboDepTpTel;
	}
	public String getDepCp() {
		return depCp;
	}
	public void setDepCp(String depCp) {
		this.depCp = depCp;
	}
	public String getDepLada() {
		return depLada;
	}
	public void setDepLada(String depLada) {
		this.depLada = depLada;
	}
	public String getDepMat() {
		return depMat;
	}
	public void setDepMat(String depMat) {
		this.depMat = depMat;
	}
	public String getDepNoExt() {
		return depNoExt;
	}
	public void setDepNoExt(String depNoExt) {
		this.depNoExt = depNoExt;
	}
	public String getDepNoInt() {
		return depNoInt;
	}
	public void setDepNoInt(String depNoInt) {
		this.depNoInt = depNoInt;
	}
	public String getDepNom() {
		return depNom;
	}
	public void setDepNom(String depNom) {
		this.depNom = depNom;
	}
	public String getDepPat() {
		return depPat;
	}
	public void setDepPat(String depPat) {
		this.depPat = depPat;
	}
	public String getDepRfc() {
		return depRfc;
	}
	public void setDepRfc(String depRfc) {
		this.depRfc = depRfc;
	}
	public String getDepTel() {
		return depTel;
	}
	public void setDepTel(String depTel) {
		this.depTel = depTel;
	}
	public String getCboDepTpCalle() {
		return cboDepTpCalle;
	}
	public void setCboDepTpCalle(String cboDepTpCalle) {
		this.cboDepTpCalle = cboDepTpCalle;
	}
	public String getDepCalle() {
		return depCalle;
	}
	public void setDepCalle(String depCalle) {
		this.depCalle = depCalle;
	}
	public List getListEdo() {
		return listEdo;
	}
	public void setListEdo(List listEdo) {
		this.listEdo = listEdo;
	}
	public List getListCd() {
		return listCd;
	}
	public void setListCd(List listCd) {
		this.listCd = listCd;
	}
	public List getListCol() {
		return listCol;
	}
	public void setListCol(List listCol) {
		this.listCol = listCol;
	}
	public String getDepFechaNacimiento() {
		return depFechaNacimiento;
	}
	public void setDepFechaNacimiento(String depFechaNacimiento) {
		this.depFechaNacimiento = depFechaNacimiento;
	}
	public List getListTpCalle() {
		return listTpCalle;
	}
	public void setListTpCalle(List listTpCalle) {
		this.listTpCalle = listTpCalle;
	}
	public List getListTpTel() {
		return listTpTel;
	}
	public void setListTpTel(List listTpTel) {
		this.listTpTel = listTpTel;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	
}