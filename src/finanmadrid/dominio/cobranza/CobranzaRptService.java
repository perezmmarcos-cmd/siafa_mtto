package finanmadrid.dominio.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import finanmadrid.beans.cobranza.StatCobraBean.TitleCarte;
import finanmadrid.dominio.cobranza.CobranzaRptManejador.DatosRpt;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.CobranzaReporteForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlAccionesCobranza;
import finanmadrid.persistencia.pojo.SqlSiguePendiente;

public interface CobranzaRptService extends CarteraService
{
	public List<SqlSiguePendiente> rptPendAccCobra(CobranzaReporteForm cobranzaReporteForm);
	public List<SqlAccionesCobranza> rptAccCobra(CobranzaReporteForm cobranzaReporteForm);
	public List<String> getTitlesPendAccCobra();
	public List<String> getTitlesRptAccCobra();
	public void mkRptActionsCollect(final HSSFWorkbook wb,final HSSFSheet sheet,final CobranzaReporteForm cobranzaReporteForm);
	public void mkRptCobranza(Cartera carte, Object vo, HSSFWorkbook wb, HSSFSheet sheet);
	public List<Cartera> getCartesData(DatosRpt dr/*int tp*/) throws FinanMadridException;
//	public int mkRptExcelCom(int irow, CatUsuarios user, HSSFSheet sheet, HSSFWorkbook wb, HSSFCellStyle style, HSSFCellStyle numStyle) throws FinanMadridException;
	public List<String> mkLstTitles(TitleCarte tc/*int tp*/);
	public List<String> getTitlesCobra(DatosRpt dr/*int tp*/);
	public List<String> getTitlesCobraCon(DatosRpt dr/*int tp*/,boolean dato);
	public List<String> getTitlesCobraEmpresas(DatosRpt dr/*int tp*/);

	
	public int mkRptCobranzaData(int irow, HSSFWorkbook wb, CatUsuarios user, Cartera carte, HSSFSheet sheet,short idEmpresa,short idCobrador, String idCobranza ) throws FinanMadridException;
	public int mkRptCobranzaConData(int irow, HSSFWorkbook wb, CatUsuarios user, Cartera carte,  HSSFSheet sheet , short idEmpresa, short idCobrador,boolean datos,String periodo) throws FinanMadridException;
	public int mkRptCobranzaStat(int irow, CatUsuarios user, Cartera carte, HSSFWorkbook wb, HSSFSheet sheet,short idEmpresa, short idCobrador) throws FinanMadridException;
	public List<Cartera> getCartera(CatUsuarios catUsuarios);		
	public void mkRptDelayActionsCollect(HSSFWorkbook wb, HSSFSheet sheet,CobranzaReporteForm cobranzaReporteForm);
	
	//public StatCobraBean statRpt(CatUsuarios user) throws FinanMadridException;
	//public PagerBean statRptData(Cartera carte, CatUsuarios user) throws FinanMadridException;
	//public PagerBean statRpt(Cartera carte, CatUsuarios user) throws FinanMadridException;
	//public PagerBean searchRpt(Object vo, Cartera carte);
}
