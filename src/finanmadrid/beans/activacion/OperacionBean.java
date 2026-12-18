package finanmadrid.beans.activacion;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.OperacionesExt;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RepresentantesLegales;
import finanmadrid.persistencia.pojo.VwOperDiffMensual;

public class OperacionBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private SolicitudOperacionBean sol = new SolicitudOperacionBean();
	private ProspectoOperaciones prosOper = null;
	private Operaciones operDB = new Operaciones();
	private AmortizacionBean amor = new AmortizacionBean();
	private RepresentantesLegales repLegal = new RepresentantesLegales();
	private CatUsuarios user;
	private DatosPerNiveles datos;
	private List<VwOperDiffMensual> mensuales = new ArrayList<VwOperDiffMensual>();
	private List<FmatfTBitacoraTxns> bita;
	
	private double pagare = 0;
//	private double cat;
	
	private String polizaVidaBean;
	
	public String getPolizaVidaBean() {
		return polizaVidaBean;
	}
	public void setPolizaVidaBean(String polizaVidaBean) {
		this.polizaVidaBean = polizaVidaBean;
	}
	public Double getMontoAcc(AccesoriosFinanciados acc)
	{
		if(sol== null || sol.getOperBean() == null)
			return 0D;
		ResidenciaMovtosCotizacionExt mvtx = sol.getOperBean().getAccTp(acc.getIdAcc().intValue());
		if(mvtx == null || mvtx.getRsMovtoCot() == null || mvtx.getRsMovtoCot().getMonto() == null)
			return 0D;
		return mvtx.getRsMovtoCot().getMonto();
	}
//	public double getCat() {
//		return cat;
//	}
//	public void setCat(double cat) {
//		this.cat = cat;
//	}

	public boolean isMoral()
	{
		if(sol != null && sol.getSolMorBean() != null)
			return true;
		return false;
	}
	
	public String getSexoSegs()
	{
		if(sol.getSolFisBean() == null)
			return "";
		return sol.getSolFisBean().getTitularBean().getPFis().getSexoSeg();
	}

	public double getPagare() {
		return pagare;
	}

	public void setPagare(double pagare) {
		this.pagare = pagare;
	}

	public DatosPerNiveles getDatos() {
		return datos;
	}

	public void setDatos(DatosPerNiveles datos) {
		this.datos = datos;
	}

	public String getRepLegalName()
	{
		return Decora.getFullName(repLegal); 
	}
	
	public String getRepLegalRfc()
	{
		if(repLegal == null)
			return "";
		return Parser.mkStr(repLegal.getRfc()); 
	}
	
	public String getEscrituraPublica()
	{
		if(repLegal == null)
			return "";
		return Parser.mkStr(repLegal.getEscrituraPublica()); 
	}
	
	public OperacionesExt getOper()
	{
		return new OperacionesExt(operDB);
	}
	
	public String getPaterno()
	{
		if(sol.getSolFisBean() == null)
			return "";
		return sol.getSolFisBean().getTitularBean().getFis().getPaterno();	
	}
	
	public String getMaterno()
	{
		if(sol.getSolFisBean() == null)
			return "";
		return sol.getSolFisBean().getTitularBean().getFis().getMaterno();	
	}
	
	public String getName()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getFis().getNombre(): 
			sol.getSolMorBean().getTitular().getMoral().getRazonsocial());	
	}
	
	
	public String getTitular()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getFis().getName(): 
			sol.getSolMorBean().getTitular().getMoral().getRazonsocial(); 
	}
	public String getTPerson()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? "S": "M");	
	}

	public String getTPersonSeg()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? "S": "N");	
	}

	public String getRFC()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getFis().getRfc(): 
			sol.getSolMorBean().getTitular().getMoral().getRfc());	
	}
	public DomiciliosExt getDomExt()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return new DomiciliosExt(new Domicilios());
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getDomStatus(AperturaConstantes.ACTIVO): 
			sol.getSolMorBean().getTitular().getDomStatus(AperturaConstantes.ACTIVO));	
	}

	public String getDom()
	{
		return getDomExt().getDomicilio();	
	}
	
	public String getDomCalle()
	{
		DomiciliosExt dom = getDomExt();
		if(dom== null || dom.getDom()== null || dom.getDom().getCalle()== null)
			return "";
		return dom.getDom().getCalle();
	}
	
	public String getDomTpCalle()
	{
		DomiciliosExt dom = getDomExt();
		if(dom== null || dom.getDom()== null || dom.getDom().getCalle()== null)
			return "";
		return dom.getTpCalle() + " " + dom.getDom().getCalle();
	}

	public String getDomNumExt()
	{
		DomiciliosExt dom = getDomExt();
		if(dom== null || dom.getDom()== null || dom.getDom().getNumeroExt()== null)
			return "";
		return dom.getDom().getNumeroExt();
	}
	
	public String getDomAll()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getDomStatus("S").getDomAll(): 
			sol.getSolMorBean().getTitular().getDomStatus("S").getDomAll());	
	}
	public String getDomCp()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getDomStatus("S").getCp(): 
			sol.getSolMorBean().getTitular().getDomStatus("S").getCp());	
	}
	public String getMail()
	{
		if(sol.getSolMorBean() != null)
			return sol.getSolMorBean().getTitular().getProsMoral().getCorreo();
		return sol.getSolFisBean().getTitularBean().getPFis().getCorreo();	
	}

	public String getTel(int tp)
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getTipoTel(tp):sol.getSolMorBean().getTitular().getTipoTel(tp));	
	}
	public String getNETel(int tp)
	{
		String tel = null;
		
		
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		
		if(sol.getSolFisBean() != null){ 
			tel =sol.getSolFisBean().getTitularBean().getTpNETel(tp);
		}else{
			tel = sol.getSolMorBean().getTitular().getTpNETel(tp);
		}
		String ntel = "";
		if (tel.length() > 10)
		{
			for(int i = 0; i < tel.length() && ntel.length() < 11; i++)
			{
				if(tel.charAt(i) != ' ')
				{
					ntel += tel.charAt(i);
				}
			}
		}	
		return ntel;
	}

	public String getDomCd()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getDomStatus("S").getDom().getCatCiudades().getCveCiudad().toString(): 
			sol.getSolMorBean().getTitular().getDomStatus("S").getDom().getCatCiudades().getCveCiudad().toString());	
	}
	
	public String getDomCol()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getDomStatus("S").getColDesc(): 
			sol.getSolMorBean().getTitular().getDomStatus("S").getColDesc());
	}
	
	/**
	 * 
	 * @return
	public String getDomColSeg(){
		if(getDomCol().length()>30){
			return getDomCol().substring(0, 30);
		}
		return getDomCol();
	}
	/**
	 * 
	 * @return
	 */
	public String getDomEdo()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getDomStatus("S").getDom().getCatEstados().getCveEstado().toString(): 
			sol.getSolMorBean().getTitular().getDomStatus("S").getDom().getCatEstados().getCveEstado().toString());	
	}
	public String getBirth()
	{
		if(sol.getSolFisBean() == null && sol.getSolMorBean() == null)
			return "";
		return (sol.getSolFisBean() != null ? 
			sol.getSolFisBean().getTitularBean().getFis().getFNacio(): 
			sol.getSolMorBean().getTitular().getInfJuridica().getFechaEscrituraPublica());	
	}
	public SolicitudOperacionBean getSol() {
		return sol;
	}

	public void setSol(SolicitudOperacionBean sol) {
		this.sol = sol;
	}

	public Operaciones getOperDB() {
		return operDB;
	}

	public void setOperDB(Operaciones operDB) {
		this.operDB = operDB;
	}
	
	public double getFinan(int field)// 0 exact 1 integer 2 decimal
	{
		double monto=0;
		for(int i=0; i< sol.getOperBean().getAccs().size(); i++)
		{
			ResidenciaMovtosCotizacionExt acc = (ResidenciaMovtosCotizacionExt) sol.getOperBean().getAccs().get(i);
			if(acc.getRsMovtoCot().getCatFormaLiquidacion().getIdFormaLiquidacion() == 1)
				monto += acc.getRsMovtoCot().getMonto();
		}
		monto = Parser.round(monto);
		if(field ==0)//exact
			return monto; 
		int iMont = (int) monto;
		if(field ==1)//integer
			return (double) iMont;
		return (monto - iMont) * 100;
	}
	public AmortizacionBean getAmor() {
		return amor;
	}
	public void setAmor(AmortizacionBean amor) {
		this.amor = amor;
	}
	public List<String> mkSignsPaga(int ln) 	//ln 0 no lines 1 lines
	{
		List<String> signs = new ArrayList<String>();
		String sign = "";
		
		sign = "EL SUSCRIPTOR\n";
		if(getSol().getSolFisBean() != null)
			sign += getSol().getSolFisBean().getTitularBean().getFis().getName();
		if(getSol().getSolMorBean() != null)
			sign += getSol().getSolMorBean().getTitular().getMoral().getRazonsocial();
		signs.add(sign);
		
		for(int i=0; i<getSol().getAvales().size(); i++)
		{
			sign = "EL OBLIGADO SOLIDARIO\n";
			AvalBean aval = (AvalBean) getSol().getAvales().get(i);
			if(aval.getTp() == 1)
			{
				sign += aval.getFis().getFis().getName();
			}
			if(aval.getTp() == 2)
				sign += aval.getMora().getMoral().getRazonsocial();
			signs.add(sign);
		}
		
		for(int i=0; i<signs.size(); i++)
		{
			sign = (String)signs.get(i);
			sign += "\n\n\n";
			if(ln == 1)
				sign += "________________________________";
			signs.set(i, sign);
		}
		return signs;	
	}
	
	
	
	
	
	public List<String> mkSignsAmortizacion(int ln) //int 0 no lines 1 lines 
	{
		
		List<String> signs = new ArrayList<String>();
		String sign = "EL ACREDITANTE\n"+Mensajes.messages.getMessage("general.razon.social")+"";
		signs.add(sign);
		
		sign = "EL ACREDITADO\n";
		if(getSol().getSolFisBean() != null)
			sign += getSol().getSolFisBean().getTitularBean().getFis().getName();
		if(getSol().getSolMorBean() != null)
			sign += getSol().getSolMorBean().getTitular().getMoral().getRazonsocial();
		signs.add(sign);
		
		for(int i=0; i<getSol().getAvales().size(); i++)
		{
			sign = "EL OBLIGADO SOLIDARIO\n";
			AvalBean aval = (AvalBean) getSol().getAvales().get(i);
			if(aval.getTp() == 1)
			{
				sign += aval.getFis().getFis().getName();
			}
			if(aval.getTp() == 2)
				sign += aval.getMora().getMoral().getRazonsocial();
			signs.add(sign);
		}
		
		if(getSol().getDeposBean() != null)
		{
			signs.add("EL DEPOSITARIO\n" + getSol().getDeposBean().getFis().getName());
		}
//		for(int i=0; i<signs.size(); i++)
//		{
//			sign = (String)signs.get(i);
//			sign += "\n";
//			if(ln == 1)
//				sign += "_______________________";
//			if(ln == 0)
//				sign += "\n";
//			signs.set(i, sign);
//		}
		return signs;
	}
	
	
	
	public List<String> mkSigns(int ln) //int 0 no lines 1 lines 
	{
		
		List<String> signs = new ArrayList<String>();
		String sign = "EL ACREDITANTE\n"+Mensajes.messages.getMessage("general.razon.social")+"";
		signs.add(sign);
		
		sign = "EL ACREDITADO\n";
		if(getSol().getSolFisBean() != null)
			sign += getSol().getSolFisBean().getTitularBean().getFis().getName();
		if(getSol().getSolMorBean() != null)
			sign += getSol().getSolMorBean().getTitular().getMoral().getRazonsocial();
		signs.add(sign);
		
		for(int i=0; i<getSol().getAvales().size(); i++)
		{
			sign = "EL OBLIGADO SOLIDARIO\n";
			AvalBean aval = (AvalBean) getSol().getAvales().get(i);
			if(aval.getTp() == 1)
			{
				sign += aval.getFis().getFis().getName();
			}
			if(aval.getTp() == 2)
				sign += aval.getMora().getMoral().getRazonsocial();
			signs.add(sign);
		}
		
		if(getSol().getDeposBean() != null)
		{
			signs.add("EL DEPOSITARIO\n" + getSol().getDeposBean().getFis().getName());
		}
		for(int i=0; i<signs.size(); i++)
		{
			sign = (String)signs.get(i);
			sign += "\n";
			if(ln == 1)
				sign += "_______________________";
			if(ln == 0)
				sign += "\n";
			signs.set(i, sign);
		}
		return signs;
	}

	
	public List<String> mkSignsAmortiza(int ln) //int 0 no lines 1 lines 
	{
		
		List<String> signs = new ArrayList<String>();
		String sign = "EL ACREDITANTE\n"+Mensajes.messages.getMessage("general.razon.social")+"";
		signs.add(sign);
		
		sign = "EL ACREDITADO\n";
		if(getSol().getSolFisBean() != null)
			sign += getSol().getSolFisBean().getTitularBean().getFis().getName();
		if(getSol().getSolMorBean() != null)
			sign += getSol().getSolMorBean().getTitular().getMoral().getRazonsocial();
		signs.add(sign);
		
		for(int i=0; i<getSol().getAvales().size(); i++)
		{
			sign = "OBLIGADO SOLIDARIO\n";
			AvalBean aval = (AvalBean) getSol().getAvales().get(i);
			if(aval.getTp() == 1)
			{
				sign += aval.getFis().getFis().getName();
			}
			if(aval.getTp() == 2)
				sign += aval.getMora().getMoral().getRazonsocial();
			signs.add(sign);
		}
		
		if(getSol().getDeposBean() != null)
		{
			signs.add("EL DEPOSITARIO\n" + getSol().getDeposBean().getFis().getName());
		}
		for(int i=0; i<signs.size(); i++)
		{
			sign = (String)signs.get(i);
			sign += "\n";
			if(ln == 1)
				sign += "________________________________";
			if(ln == 0)
				sign += "\n";
			signs.set(i, sign);
		}
		return signs;
	}
	
	
	public List<String> obtenerFirmasContrato(int ln, String nombreAval) //int 0 no lines 1 lines 
	{
		
		List<String> signs = new ArrayList<String>();
		String sign = ""+Mensajes.messages.getMessage("general.razon.social")+"";
		signs.add(sign);
		
		sign = "EL CLIENTE\n";
		if(getSol().getSolFisBean() != null)
			sign += getSol().getSolFisBean().getTitularBean().getFis().getName();
		if(getSol().getSolMorBean() != null){
			if(getSol().getSolMorBean().getTitular()!=null)
			sign += getSol().getSolMorBean().getTitular().getMoral().getRazonsocial();
		}
		signs.add(sign);
		
		if(getSol().getDeposBean() != null)
		{
			signs.add("OBLIGADO SOLIDARIO\n" + nombreAval);
		}
		
		for(int i=0; i<signs.size(); i++)
		{
			sign = (String)signs.get(i);
			sign += "\n\n";
			if(ln == 1)
				sign += "________________________________\n";
			    sign +="            Nombre  y Firma";
			if(ln == 0)
			sign += "\n\n\n\n\n\n";
				
			signs.set(i, sign);
		}
		return signs;
	}
	
	
	
	
	
	
	
	public RepresentantesLegales getRepLegal() {
		return repLegal;
	}

	public void setRepLegal(RepresentantesLegales repLegal) {
		this.repLegal = repLegal;
	}
	
	public Date endInsura()
	{
		if(operDB == null || operDB.getFechaFirma() == null)
			return null;
		Calendar cal = Calendar.getInstance();
		cal.setTime(operDB.getFechaFirma());
		try{
			cal.add(Calendar.MONTH, sol.getOperBean().getCot().getCot().getPlazo().intValue());
			return cal.getTime();
		}catch(Exception e){
			return null;
		}
	}
	public CatUsuarios getUser() {
		if(user == null)
			return new CatUsuarios();
		return user;
	}

	public void setUser(CatUsuarios user) {
		this.user = user;
	}

	public ProspectoOperaciones getProsOper() {
		return prosOper;
	}

	public void setProsOper(ProspectoOperaciones prosOper) {
		this.prosOper = prosOper;
	}

	public List<VwOperDiffMensual> getMensuales() {
		return mensuales;
	}

	public void setMensuales(List<VwOperDiffMensual> mensuales) {
		this.mensuales = mensuales;
	}
	public List<FmatfTBitacoraTxns> getBita() {
		return bita;
	}
	public void setBita(List<FmatfTBitacoraTxns> bita) {
		this.bita = bita;
	}
	public String getNamePres() {
		if(operDB == null || operDB.getProspectoOperaciones() == null)
			return "";
		return Decora.getFullName(operDB.getProspectoOperaciones().getDatosPerNiveles());
	}
	
	public String getAgencia()
	{
		if(sol == null || sol.getOperBean() == null)
			return "";
		return sol.getOperBean().getNomProvAcc(1);
	}
	
	public String getAgenciaRfc()
	{
		if(sol == null || sol.getOperBean() == null)
			return "";
		return sol.getOperBean().getRfcProvAcc(1);
	}
	
	public String getAgenciaCuenta()
	{
		if(sol == null || sol.getOperBean() == null)
			return "";
		return sol.getOperBean().getCtaProvAcc(1);
	}
	
	public String getBancoProvAcc()
	{
		if(sol == null || sol.getOperBean() == null)
			return "";
		return sol.getOperBean().getBancoProvAcc(1);
	}	
	
	public String getMontoProvAcc()
	{
		if(sol == null || sol.getOperBean() == null)
			return "";
		return sol.getOperBean().getAgencyCash();
	}	
	

}
