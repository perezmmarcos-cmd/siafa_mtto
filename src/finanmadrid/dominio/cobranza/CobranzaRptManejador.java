package finanmadrid.dominio.cobranza;

import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.PagerInx;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.fmm.dao.HibernateSessionFactory;

import finanmadrid.beans.cobranza.StatCobraBean;
import finanmadrid.beans.cobranza.StatCobraBean.StatCobra;
import finanmadrid.beans.cobranza.StatCobraBean.TitleCarte;
import finanmadrid.comun.dominio.decora.AccionDeco;
import finanmadrid.comun.dominio.decora.CobranzaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.CobranzaReporteForm;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.filters.cobranza.AccionesCobranzaFilter;
import finanmadrid.persistencia.filters.cobranza.AccionesPendientesSqlFilter;
import finanmadrid.persistencia.filters.cobranza.CobranzaReporteConFilter;
import finanmadrid.persistencia.filters.cobranza.CobranzaRptFilter;
import finanmadrid.persistencia.filters.cobranza.CobranzaSegFilter;
import finanmadrid.persistencia.filters.cobranza.ReportesCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.AccionesCobranzaFilter.AccsCobranza;
import finanmadrid.persistencia.filters.cobranza.CobranzaFilter.DatosOper;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.RelCarteraEmpresa;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SqlAcciones;
import finanmadrid.persistencia.pojo.SqlAccionesCobranza;
import finanmadrid.persistencia.pojo.SqlAccionesPendientes;
import finanmadrid.persistencia.pojo.SqlDatos;
import finanmadrid.persistencia.pojo.SqlSiguePendiente;
import finanmadrid.persistencia.pojo.VwConsultaCobranza;
import finanmadrid.persistencia.pojo.VwStatCobranza;
import finanmadrid.persistencia.pojo.VwStatCobranzaCarte;
import finanmadrid.persistencia.pojo.VwStatCobranzaCom;
import finanmadrid.persistencia.pojo.VwStatCobranzaData;
import finanmadrid.persistencia.pojo.VwStatCobranzaId;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.cobranza.CobranzaXLSCons;
import finanmadrid.xls.cobranza.CobranzaXLSConsData;

@SuppressWarnings("unchecked")
public class CobranzaRptManejador extends CarteraManejador implements CobranzaRptService{
	//protected static transient final CarteraExtDAO cdao = new CarteraExtDAO();
	private FilterService filterService;
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public enum DatosRpt { DATA, DATA_ALL, SHORT, SHORT_ALL; }
	//manejador reportes	
	public List<SqlSiguePendiente> rptPendAccCobra(CobranzaReporteForm cobranzaReporteForm) {
		
		AccionesCobranzaFilter filter = new AccionesCobranzaFilter(cobranzaReporteForm.getContrato(),cobranzaReporteForm.getIdEmpresa(),cobranzaReporteForm.getIdCobrador(),
				cobranzaReporteForm.getIdsCarteras(),cobranzaReporteForm.getFechaInicio(),cobranzaReporteForm.getFechaFin(),cobranzaReporteForm.isAdministrador());
		filter.setAccCobranza(AccsCobranza.PENDIENTE);
		filter.getParametrosPendiente( filter,false,cobranzaReporteForm.getContrato(),cobranzaReporteForm.getIdEmpresa(),cobranzaReporteForm.getIdCobrador(),
		cobranzaReporteForm.getIdsCarteras(),cobranzaReporteForm.getFechaInicio(),cobranzaReporteForm.getFechaFin(),cobranzaReporteForm.isAdministrador());
		filter.setEntity(SqlSiguePendiente.class);
		return filter.construirSqlQuery(getSiafaDAO().getSesion()).list();
		
	
	}
	
	public List<SqlAccionesPendientes> rptAccionesPendientes(CobranzaReporteForm cobranzaReporteForm) throws FinanMadridException
	{
		AccionesPendientesSqlFilter accionesPendientes = new AccionesPendientesSqlFilter(cobranzaReporteForm.isAdministrador(),cobranzaReporteForm.getContrato(),cobranzaReporteForm.getFechaInicio(),cobranzaReporteForm.getFechaFin(),cobranzaReporteForm.getIdsCarteras(),cobranzaReporteForm.getIdEmpresa(),cobranzaReporteForm.getIdCobrador(),false );		
		List<SqlAccionesPendientes> lista = (List<SqlAccionesPendientes>) filterService.findBySqlFilter(accionesPendientes);		
		return lista;
	}

	public List<SqlAcciones> rptAcciones(CobranzaReporteForm cobranzaReporteForm) throws FinanMadridException
	{
		AccionesPendientesSqlFilter accionesPendientes = new AccionesPendientesSqlFilter(cobranzaReporteForm.isAdministrador(),cobranzaReporteForm.getContrato(),cobranzaReporteForm.getFechaInicio(),cobranzaReporteForm.getFechaFin(),cobranzaReporteForm.getIdsCarteras(),cobranzaReporteForm.getIdEmpresa(),cobranzaReporteForm.getIdCobrador(),true );		
		return (List<SqlAcciones>) filterService.findBySqlFilter(accionesPendientes);
	}
	
	/**
	 * buscar acciones cobranza operacion
	 * @return
	 */
	public List<SqlAccionesCobranza> rptAccCobra(CobranzaReporteForm cobranzaReporteForm) {
		AccionesCobranzaFilter filter = new AccionesCobranzaFilter(cobranzaReporteForm.getContrato(),cobranzaReporteForm.getIdEmpresa(),cobranzaReporteForm.getIdCobrador(),
				cobranzaReporteForm.getIdsCarteras(),cobranzaReporteForm.getFechaInicio(),cobranzaReporteForm.getFechaFin(),cobranzaReporteForm.isAdministrador());
		filter.setAccCobranza(AccsCobranza.SEGUIMIENTO);
		filter.getParametrosSeguimiento( filter,true,cobranzaReporteForm.getContrato(),cobranzaReporteForm.getIdEmpresa(),cobranzaReporteForm.getIdCobrador(),
				cobranzaReporteForm.getIdsCarteras(),cobranzaReporteForm.getFechaInicio(),cobranzaReporteForm.getFechaFin(),cobranzaReporteForm.isAdministrador());
		filter.setEntity(SqlAccionesCobranza.class);
		return  filter.construirSqlQuery(getSiafaDAO().getSesion()).list();
	}

	
	
	private CobranzaRptFilter mkFilter(CatUsuarios user) throws FinanMadridException
	{
		CobranzaRptFilter filter = new CobranzaRptFilter();
		filter.setTcarte(getLastCollect(CollectTrack.INIT));
		//addPerfilSrch(user, filter);
		return filter;
	}
	
//	private StatCobraBean statRpt(CatUsuarios user) throws FinanMadridException {
//		StatCobraBean bean = new StatCobraBean();
//		String sparams[] = { "CARTERA_JURIDICOS", "TRAMO_DET_COBRA", "COBRA_EMPRESA" };
//		List<Cartera> cartes;
//		for (String sparam : sparams) {
//			List<CatParametros> cparams = DataHard.getParams(sparam);
//			for (CatParametros param : cparams) {
//				if (Parser.isCad(param.getValor())) {
//					
//					if (sparam.equals("CARTERA_JURIDICOS")) {
//						
//						bean.setSaldosCarteraNJ(rptStatJnJ(StatCobra.NO_JURIDICO, param.getValor(), mkFilter(user)));
//						bean.setSaldosCarteraJ(rptStatJnJ(StatCobra.JURIDICO, param.getValor(), mkFilter(user)));
//					
//					} else if (sparam.equals("TRAMO_DET_COBRA")) {
//						
//						bean.setPgsDetail(new ArrayList<DetailZnBean>());
//						cartes = (List<Cartera>) findByProperties(Cartera.class, " catCartera.idTipoCartera = ? ", 2L)/*cdao.findZns()*/;
//						String tramos[] = param.getValor().split(";");
//						for (Cartera carte : cartes) {
//							for (String tramo : tramos) {
//								DetailZnBean dzb = new DetailZnBean();
//								dzb.setName(mkNameTrm(tramo));
//								dzb.setPage(rptStatZn(carte, tramo, mkFilter(user)));
//								bean.getPgsDetail().add(dzb);
//							}
//						}
//						
//					} else if (sparam.equals("COBRA_EMPRESA")) {
//						bean.setSaldosCom(rptStatCom(param.getValor(), mkFilter(user)));
//					}
//				}
//			}
//		}
//		
//		bean.setKarteVCarte(new HashMap<Short, Cartera>());
//		cartes = (List<Cartera>) getCatalogosService().findCatalog(Cartera.class);
//		for (Cartera carte : cartes) {
//			bean.getKarteVCarte().put(carte.getIdCartera(), carte);
//		}
//		bean.intSubTotal();
//		return bean;
//	}
	
	private PagerBean rptStatJnJ(StatCobra juridico, String valor, CobranzaRptFilter filter /*List<SqlBean> params*/){	
		SqlBean param = new SqlBean();
		param.setName("dc.id_cartera");
		switch(juridico)
		{
			case JURIDICO:
				param.setCond(SqlConds.EQ);
				break;
			case NO_JURIDICO:
				param.setCond(SqlConds.NE);
				break;
		}
		param.setVo(valor);
		filter.addOptional(param);
		filter.setProjection(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("selectStatCarte"));
		return rptStatCarte(filter);		
	}
	
	private PagerBean rptStatCarte(CobranzaRptFilter filter/*String ssql, List<SqlBean> params*/) //case cobranza
	{
		filter.setDatosOper(DatosOper.NO);
		filter.setGroup(" group by dc.id_cartera ");
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwStatCobranzaCarte.class);
	}

	private String mkNameTrm(String tramo) {
		if (!Parser.isCad(tramo))
			return "";
		Long dias = Parser.mkLong(tramo.substring(1));
		if (dias != null){
			dias *= 30;
		}
		if (tramo.startsWith("=")) {
			return dias + " Dias";
		}
		if (tramo.startsWith(">")) {
			return "Mayor de " + dias;
		}
		return "";
	}
	
	public List<Cartera> getCartesData(DatosRpt dr/*int tp*/) throws FinanMadridException{
		List<Cartera> cartes = (List<Cartera>) getCatalogosService().findCatalog(Cartera.class); //cdao.findAll();
		if (cartes == null)
			cartes = new ArrayList<Cartera>();
		switch(dr){
			case DATA:
			case SHORT:
				return cartes;
		}		
		Cartera segve = new Cartera();
		segve.setDescripcion("SEG VEHICULOS");
		cartes.add(segve);
		return cartes;
	}

	/**
	 * 
	 * @param filter
	 * @return
	 */
	private PagerBean rptSegveDlyData(CobranzaSegFilter filter/*List<SqlBean> params*/){	
		filter.setProjection(SourceSqlParameters.segCobranzaRDAO.getMessage("selectFollowCar") + ", id_domicilio, id_vehiculo, id_telefono_1, id_telefono_2 ");
		filter.setDatosOper(DatosOper.SI);
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwStatCobranzaData.class);
	}
	/**
	 * 
	 * @param carte
	 * @param user
	 * @param idEmpresa
	 * @param idCobrador
	 * @return
	 * @throws FinanMadridException
	 */
	public PagerBean statRptData(Cartera carte, CatUsuarios user,short idEmpresa,short idCobrador) throws FinanMadridException{
		if (carte.getIdCartera() == null) {
			CobranzaSegFilter filter = new CobranzaSegFilter();
			filter.setTcarte(getLastCollect(CollectTrack.INIT));
			//addPerfilSrch(user, filter);
			return rptSegveDlyData(filter);
		}
		CobranzaRptFilter filter = new CobranzaRptFilter();
		filter.setTcarte(getLastCollect(CollectTrack.INIT));
		//addPerfilSrch(user, filter);
		SqlBean param = new SqlBean();
		param.setName("dc.id_cartera");
		param.setCond(SqlConds.EQ);
		param.setVo(carte.getIdCartera());
		filter.addOptional(param);
	if(idEmpresa!=0){
			param = new SqlBean();
			param.setName("rco.id_empresa_cartera");
			param.setCond(SqlConds.EQ);
			param.setVo(idEmpresa);
			filter.addOptional(param);
		}
		if(idCobrador!=0){
			param = new SqlBean();
			param.setName("rco.id_cobrador");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobrador);
			filter.addOptional(param);
		}
		return rptCobraDlyData(filter);
	}
	/**
	 * 
	 * @param carte
	 * @param user
	 * @param idEmpresa
	 * @param idCobrador
	 * @return
	 * @throws FinanMadridException
	 */
	public PagerBean statRpt(Cartera carte, CatUsuarios user,short idEmpresa, short idCobrador) throws FinanMadridException
	{
		if (carte.getIdCartera() == null) 
		{
			CobranzaSegFilter filter = new CobranzaSegFilter();
			filter.setTcarte(getLastCollect(CollectTrack.INIT));
			//addPerfilSrch(user, filter);
			return rptSegveDly(filter);
		}
		CobranzaRptFilter filter = new CobranzaRptFilter();
		filter.setTcarte(getLastCollect(CollectTrack.INIT));
		SqlBean param = new SqlBean();
		param.setName("dc.id_cartera");
		param.setCond(SqlConds.EQ);
		param.setVo(carte.getIdCartera());
		filter.addOptional(param);
		//addPerfilSrch(user, filter);
		if(idEmpresa!=0){
			param = new SqlBean();
			param.setName("rco.id_empresa_cartera");
			param.setCond(SqlConds.EQ);
			param.setVo(idEmpresa);
			filter.addOptional(param);
		}
		if(idCobrador!=0){
			param = new SqlBean();
			param.setName("rco.id_cobrador");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobrador);
			filter.addOptional(param);
		}
		
		return rptCobraDly(filter);
	}
	
	private PagerBean rptSegveDly(CobranzaSegFilter filter/*List<SqlBean> params*/)
	{	
		filter.setProjection(SourceSqlParameters.segCobranzaRDAO.getMessage("selectFollowCar"));
		filter.setDatosOper(DatosOper.NO);
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwStatCobranza.class);
	}
	private PagerBean rptCobraDlyData(CobranzaRptFilter filter)
	{	
		filter.setProjection(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("baseSelectCDly") + ", id_domicilio, id_vehiculo, id_telefono_1, id_telefono_2 ");
		filter.setDatosOper(DatosOper.SI);
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwStatCobranzaData.class);
	}

	private PagerBean rptCobraDly(CobranzaRptFilter filter /*List<SqlBean> params*/)
	{
		filter.setProjection(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("baseSelectCDly"));
		filter.setDatosOper(DatosOper.NO);
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwStatCobranza.class);
	}

	public PagerBean rptStatCom(String ids, CobranzaRptFilter filter /*List<SqlBean> params*/)
	{
		SqlBean param = new SqlBean();
		param.setName("rco.id_empresa_cartera");
		param.setCond(SqlConds.IS_NOT);
		param.setVo("null");
		filter.addOptional(param);
		param = new SqlBean();
		param.setName("rco.id_empresa_cartera");
		param.setCond(SqlConds.IN);
		param.setVo("(" + ids + ")");
		filter.addOptional(param);
		filter.setProjection(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("selectStatCom"));
		filter.setDatosOper(DatosOper.NO);
		filter.setGroup(" group by dc.id_cartera, rco.id_empresa_cartera ");
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwStatCobranzaCom.class);
	}

	private PagerBean rptStatZn(Cartera carte, String tramo, CobranzaRptFilter filter /*List<SqlBean> params*/)
	{
		SqlBean param = new SqlBean();
		param.setName("dc.id_cartera");
		param.setCond(SqlConds.EQ);
		param.setVo(carte.getIdCartera());
		filter.addOptional(param);
		param = new SqlBean();
		param.setName("impagados");
		param.setCond(SqlConds.UNDEFINED);
		param.setVo(tramo);
		filter.addOptional(param);
		filter.setProjection(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("selectStatCarte"));
		return rptStatCarte(filter);
	}

	//reporte empresas cobranza
	@SuppressWarnings("deprecation")
	private void fitRowData(HSSFRow row, HSSFSheet sheet, VwStatCobranzaCarte stc, String carte, StatCobraBean bean, HSSFCellStyle style, HSSFCellStyle numStyle)
	{
		HSSFCell cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString(carte));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(CobranzaDeco.getImporte(stc));
		cell.setCellStyle(numStyle);
		cell = row.createCell( 2);
		cell.setCellValue(CobranzaDeco.getCobrado(stc));
		cell.setCellStyle(numStyle);
		cell = row.createCell( 3);
		cell.setCellValue(CobranzaDeco.getMoratorios(stc));
		cell.setCellStyle(numStyle);
		cell = row.createCell( 4);
		Double diferencia= CobranzaDeco.getImporte(stc) - CobranzaDeco.getCobrado(stc);
		cell.setCellValue(diferencia);
		cell.setCellStyle(numStyle);
		cell = row.createCell( 5);
		cell.setCellValue(CobranzaDeco.getPerCarte(stc));
		cell.setCellStyle(style);
	}
	
	private int prntStat(PagerBean pager, int iRow, HSSFSheet sheet, StatCobraBean bean, HSSFCellStyle style, HSSFCellStyle numStyle)
	{
		for (PagerInx page : pager.getPages())
		{
			List<VwStatCobranzaCarte> conta = (List<VwStatCobranzaCarte>) HqlFactory.contentPage(getSiafaDAO().getSesion(), pager.getHql(), page); 
			iRow = tableCarte(sheet, conta, iRow, bean, style, numStyle);
		}
		return iRow;
	}

	private int tableCarte(HSSFSheet sheet, List<VwStatCobranzaCarte> stsc, int irow, StatCobraBean bean, String detail, HSSFCellStyle style, HSSFCellStyle numStyle) 
	{
		for(VwStatCobranzaCarte stc : stsc)
		{
			if(stc == null)
				continue;
			fitRowData(sheet, irow, stc, CobranzaDeco.getCartera(stc), detail, bean, style, numStyle);
			irow++;
		}
		return irow;
	}

	private int tableCarte(HSSFSheet sheet, List<VwStatCobranzaCarte> stsc, int irow, StatCobraBean bean, HSSFCellStyle style, HSSFCellStyle numStyle) 
	{
		for(VwStatCobranzaCarte stc : stsc)
		{
			if(stc == null)
				continue;
			bean.addSubTotal(stc);
			HSSFRow row = sheet.createRow(irow);
			fitRowData(row, sheet, stc, CobranzaDeco.getCartera(stc), bean, style, numStyle);
			irow++;
		}
		return irow;
	}
	
	private void fitRowData(HSSFSheet sheet, int iRow, VwStatCobranzaCarte stc, String carte, String detail, StatCobraBean bean, HSSFCellStyle style, HSSFCellStyle numStyle)
	{
		HSSFRow row = sheet.createRow(iRow);
		fitRowData(row, sheet, stc, carte, bean, style, numStyle);
		HSSFCell cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString(detail));
		cell.setCellStyle(style);
	}

	private int tableCompa(HSSFSheet sheet, List<VwStatCobranzaCom> stsc, int irow, HSSFCellStyle style, HSSFCellStyle numStyle)//, StatCobraBean bean) 
	{
		HSSFRow row = null;
		HSSFCell cell = null;
		for(VwStatCobranzaCom stc : stsc)
		{
			if(stc == null)
				continue;
			row = sheet.createRow(irow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getEmpresasCartera(stc)));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(CobranzaDeco.getImporte(stc));
			cell.setCellStyle(numStyle);
			cell = row.createCell( 2);
			cell.setCellValue(CobranzaDeco.getCobrado(stc));
			cell.setCellStyle(numStyle);
			cell = row.createCell( 3);
			cell.setCellValue(CobranzaDeco.getMoratorios(stc));
			cell.setCellStyle(numStyle);
			cell = row.createCell( 4);
			Double diferencia= CobranzaDeco.getImporte(stc) - CobranzaDeco.getCobrado(stc);
			cell.setCellValue(diferencia);
			cell.setCellStyle(numStyle);
			cell = row.createCell( 5);
			cell.setCellValue(CobranzaDeco.getPerCarte(stc));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getCartera(stc)));
			cell.setCellStyle(style);
			irow++;
		}
		return irow;
	}

	private int prntStat(StatCobraBean bean, int irow, HSSFSheet sheet, HSSFCellStyle style, HSSFCellStyle numStyle)
	{
		return prntStat(bean.getSaldosCom(), irow, sheet, null, null, style, numStyle);
	}

	private int prntStat(PagerBean pager, int irow, HSSFSheet sheet, StatCobraBean bean, String detail, HSSFCellStyle style, HSSFCellStyle numStyle)
	{
		for (PagerInx page : pager.getPages())
		{
			List<?> conta = HqlFactory.contentPage(getSiafaDAO().getSesion() ,pager.getHql(), page);
			if(bean == null)
				irow = tableCompa(sheet, (List<VwStatCobranzaCom>)conta, irow, style, numStyle);
			else
				irow = tableCarte(sheet, (List<VwStatCobranzaCarte>)conta, irow, bean, detail, style, numStyle);
		}
		return irow;
	}

//	public int mkRptExcelCom(int irow, CatUsuarios user, HSSFSheet sheet, HSSFWorkbook wb, HSSFCellStyle style, HSSFCellStyle numStyle) throws FinanMadridException
//	{
//		StatCobraBean bean = statRpt(user);
//		irow = prntStat(bean.getSaldosCarteraNJ(), irow, sheet, bean, style, numStyle);
//		HSSFRow row = sheet.createRow(irow);
//		fitRowData(row, sheet, bean.getTotal(), "Totales", bean, style, numStyle);
//		//juridicos
//		irow = prntStat(bean.getSaldosCarteraJ(), irow + 2, sheet, bean, style, numStyle);
//		//empresas
//		irow++;
//		ComunItems.mkRowTitles(sheet, wb, mkLstTitles(TitleCarte.TLT_CARTE_COM), irow);
//		irow++;
//		irow = prntStat(bean, irow, sheet, style, numStyle);
//		//zonas
//		irow++;
//		ComunItems.mkRowTitles(sheet, wb, mkLstTitles(TitleCarte.TLT_CARTE_DETA), irow);
//		irow++;
//		for(DetailZnBean dzb : bean.getPgsDetail())
//		{
//			irow = prntStat(dzb.getPage(), irow, sheet, bean, dzb.getName(), style, numStyle);
//		}
//		return irow;
//	}

	public List<String> getTitlesCobraEmpresas(DatosRpt dr /*int tp*/) 
	{
		List<String> titles = new ArrayList<String>();
		titles.add("CONTRATO");
		titles.add("TITULAR");
		titles.add("RECIBO");
		titles.add("FECHA VENCIMIENTO");
		titles.add("IMPORTE");
		titles.add("COBRADO");
		titles.add("DEMORAS");
		titles.add("DIFERENCIA");
		titles.add("FECHA");
		titles.add("EMPRESA COBRANZA");
		titles.add("COBRADOR");
		return titles;
	}
	
	public List<String> getTitlesCobra(DatosRpt dr /*int tp*/) 
	{
		List<String> titles = new ArrayList<String>();
		titles.add("CONTRATO");
		titles.add("TITULAR");
		titles.add("RECIBO");
		titles.add("FECHA VENCIMIENTO");
		titles.add("IMPORTE");
		titles.add("COBRADO");
		titles.add("DEMORAS");
		titles.add("DIFERENCIA");
		titles.add("FECHA");
		titles.add("EMPRESA COBRANZA");
		titles.add("COBRADOR");
		switch(dr)
		{
			case DATA:
			case DATA_ALL:
				titles.add("Calle");
				titles.add("Colonia");
				titles.add("C.P.");
				titles.add("Poblacion");
				titles.add("Estado");
				titles.add("Telefono 1");
				titles.add("Telefono 2");
				titles.add("Año");
				titles.add("Marca");
				titles.add("Modelo");
				titles.add("PROPIETARIO");
				titles.add("OFICINA");

		}
		switch(dr)
		{
			case DATA_ALL:
			case SHORT_ALL:
				titles.add("Estatus");
		}
		return titles;
	}
	/**
	 * 
	 */
	public List<String> mkLstTitles(TitleCarte tc) {
		List<String> titles = new ArrayList<String>();
		switch(tc)
		{
			case TLT_CARTE_COM:
				titles.add("EMPRESA COBRANZA");
				break;
			default:
				titles.add("CARTERA");
				break;
		}
		titles.add("IMPORTE");
		titles.add("COBRADO");
		titles.add("DEMORAS");
		titles.add("DIFERENCIA");
		titles.add("PORCENTAJE RECUPERADO");
		switch(tc)
		{
			case TLT_CARTE_DETA:
				titles.add("DETALLE");
				break;
			case TLT_CARTE_COM:
				titles.add("CARTERA");
				break;
		}
		return titles;
	}
	///cobranza xls
	public void mkRptCobranza(Cartera carte, Object vo, HSSFWorkbook wb, HSSFSheet sheet)
	{
		PagerBean pager = searchRpt(vo, carte);
		int iRow = 2;
		int ipage = 0;
		for (PagerInx page : pager.getPages())
		{
			List<VwConsultaCobranza> conta = (List<VwConsultaCobranza>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page); 
			iRow = creaTabla(sheet, wb, conta, iRow);
			ipage ++;
		}
	}
	/**
	 * 
	 * @param sheet
	 * @param wb
	 * @param cobranza
	 * @param iRow
	 * @return
	 */
	public int creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<VwConsultaCobranza> cobranza, int iRow) 
	{
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		HSSFRow row = null;
		HSSFCell cell = null;
		for(VwConsultaCobranza carte : cobranza)
		{
			if(carte == null)
				continue;
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			Double contra = CobranzaDeco.getContrato(carte);
			if(contra != null)
				cell.setCellValue(contra);
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getCliente(carte)));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(CobranzaDeco.getAdeudo(carte));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(carte.getCobro());
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(CobranzaDeco.getCobroInteres(carte));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(CobranzaDeco.getPenalizaciones(carte));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getFechaCobro(carte)));
			cell.setCellStyle(style);

			iRow = iRow +1;
		}
		return iRow;
	}	
	
	/**
	 * 
	 * @param sheet
	 * @param wb
	 * @param stsc
	 * @param iRow
	 * @param who
	 * @return
	 */
	private int tableCarte(HSSFSheet sheet, HSSFWorkbook wb, List<VwStatCobranza> stsc, int iRow, DatosRpt who) 
	{
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		HSSFRow row = null;
		HSSFCell cell = null;
		for(VwStatCobranza stc : stsc)
		{
			if(stc == null)
				continue;
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			Double contra = CobranzaDeco.getContrato(stc);
			if(contra != null)
				cell.setCellValue(contra);
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getCliente(stc)));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(CobranzaDeco.getRecibo(stc));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getExigibilidad(stc)));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(CobranzaDeco.getImporte(stc));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(CobranzaDeco.getCobrado(stc));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(CobranzaDeco.getMoratorios(stc));
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			Double diferencia = CobranzaDeco.getImporte(stc) - CobranzaDeco.getCobrado(stc);
			cell.setCellValue(diferencia);
			cell.setCellStyle(style);
			cell = row.createCell( 8);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getUltimoCobro(stc)));
			cell.setCellStyle(style);
			cell = row.createCell( 9);
			String data = "";
			switch(who)
			{ 
				case SHORT_ALL: 
					data = getEmpresaNext(stc.getId()); 
					break;
				default:
					data = CobranzaDeco.getEmpresasCartera(stc);
			}
			cell.setCellValue(new HSSFRichTextString(data));
			cell.setCellStyle(style);
			cell = row.createCell( 10);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getCobrador(stc)));
			cell.setCellStyle(style);
			switch(who)
			{ 
				case SHORT_ALL: 
					cell = row.createCell( 11);
					cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getStatus(stc)));
					cell.setCellStyle(style);
			}
			
			iRow = iRow +1;
		}
		return iRow;
	}
	
	private String getEmpresaNext(VwStatCobranzaId id)
	{
		SqlFilterProperties filter = new SqlFilterProperties(RelDetalleCartera.class, SourceSqlParameters.cobranzaRDAO, "empresaFollow");
		try{
			List<RelDetalleCartera> dcs = (List<RelDetalleCartera>)getFilterService().findBySqlFilter(filter); 
			for(RelDetalleCartera dc : dcs)
			{
				if(dc.getEmpresasCartera() != null && Parser.isCad(dc.getEmpresasCartera().getNombre()))
				{
					return dc.getEmpresasCartera().getNombre();
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			//Logger.log(Logger.ERROR, "");
		}
		return "";
	}
	/**
	 * 
	 * @param wb
	 * @param sheet
	 * @param stsc
	 * @param iRow
	 * @param who
	 * @return
	 */
	public int tableCarte(HSSFWorkbook wb, HSSFSheet sheet, List<SqlDatos> stsc, int iRow, DatosRpt who) 
	{
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		HSSFRow row = null;
		HSSFCell cell = null;		
		for(SqlDatos stc : stsc){						
			if(stc == null)
				continue;
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			//Double contra = CobranzaDeco.getContrato(stc);
			//if(contra != null)
				cell.setCellValue(new HSSFRichTextString(stc.getId().getNumeroContrato()));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(stc.getTitular()));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(stc.getId().getRecibo());
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(Parser.shDate(stc.getFechaVencimiento())));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(stc.getImporte());
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(stc.getCobrado());
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(stc.getDemoras());
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			cell.setCellValue(stc.getDiferencia());
			cell.setCellStyle(style);
			cell = row.createCell( 8);
			
//			if(stc.getFecha()!=null){
//				if(new Long(45L).equals(stc.getIdBanco()) && new Long(2L).equals(stc.getIdTipoCobro())){
//					cell.setCellValue(new HSSFRichTextString(Parser.shDate(Parser.sumarRestarDiasFecha(stc.getFecha(),-1))));
//				}else{
//					cell.setCellValue(new HSSFRichTextString(Parser.shDate(stc.getFecha())));
//				}
//			}else{
				cell.setCellValue(new HSSFRichTextString(Parser.shDate(stc.getFecha())));
//			}
			
			cell.setCellStyle(style);
			cell = row.createCell( 9);
			cell.setCellValue(new HSSFRichTextString(stc.getEmpresaCobranza()));
			cell.setCellStyle(style);
			cell = row.createCell( 10);
			cell.setCellValue(new HSSFRichTextString(stc.getCobrador()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 11);
			cell.setCellValue(new HSSFRichTextString((stc.getCalle()==null)?"":stc.getCalle()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 12);
			cell.setCellValue(new HSSFRichTextString((stc.getColonia()==null)?"":stc.getColonia()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 13);
			cell.setCellValue(new HSSFRichTextString((stc.getCp()==null)?"":stc.getCp()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 14);
			cell.setCellValue(new HSSFRichTextString((stc.getPoblacion()==null)?"":stc.getPoblacion()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 15);
			cell.setCellValue(new HSSFRichTextString((stc.getEstado()==null)?"":stc.getEstado()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 16);
			cell.setCellValue(new HSSFRichTextString((stc.getTelefono1()==null)?"":stc.getTelefono1()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 17);
			cell.setCellValue(new HSSFRichTextString((stc.getTelefono2()==null)?"":stc.getTelefono2()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 18);
			cell.setCellValue(new HSSFRichTextString((stc.getAnio()==null)?"":stc.getAnio()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 19);
			cell.setCellValue(new HSSFRichTextString((stc.getMarca()==null)?"":stc.getMarca()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 20);
			cell.setCellValue(new HSSFRichTextString((stc.getModelo()==null)?"":stc.getModelo()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 21);
			cell.setCellValue(new HSSFRichTextString((stc.getNombrePropietario()==null)?"":stc.getNombrePropietario()+""));
			cell.setCellStyle(style);
			cell = row.createCell( 22);
			cell.setCellValue(new HSSFRichTextString((stc.getNombrePropietario()==null)?"":stc.getOficina()+""));
			
			switch(who)
			{
				case DATA_ALL: 
					cell = row.createCell( 23);
					cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getStatus(stc)));
					cell.setCellStyle(style);			
			}
			iRow = iRow +1;
		}
		return iRow;
	}
	
	//reporte acciones cobranza
	public void mkRptActionsCollect(final HSSFWorkbook wb,final  HSSFSheet sheet,final CobranzaReporteForm cobranzaReporteForm)
	{
		//List<SqlAccionesCobranza> conta = rptAccCobra(cobranzaReporteForm);
		try{
		List<SqlAcciones> conta = rptAcciones(cobranzaReporteForm);
		
		int iRow = 1;
		int ipage = 0;
		//for (PagerInx page : pager.getPages())
		//{
			//conta = (List<SqlAccionesCobranza>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page); 
			iRow = mkTable(sheet, wb, conta, iRow);
			ipage ++;
		//}
		}catch(FinanMadridException e){
			e.printStackTrace();
		}
		
	}
	
	private int mkTable(final HSSFSheet sheet,final HSSFWorkbook wb,final List<SqlAcciones> accs, int iRow) //SqlAccionesCobranza
	{
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		HSSFRow row = null;
		HSSFCell cell = null;
		for(SqlAcciones acc : accs)
		{
			
			/*if(acc == null || !AccionDeco.isRptAcciones(acc))
				continue;*/
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getContratoAcciones(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getPersonaAcciones(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(acc.getAccionesCobranza().getCatActividadCobranza().getDescripcion() ));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getRespuestaClienteAcciones(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getRespuestaSeguimientoAcciones(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getComentarioAcciones(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getFechaGestionAcciones(acc)) );
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			cell.setCellValue(new HSSFRichTextString(acc.getCobrador().getCatUsuarios().getUsuario()));
			cell.setCellStyle(style);
			cell = row.createCell( 8);
			cell.setCellValue(AccionDeco.getPagoAcciones(acc));
			cell.setCellStyle(style);
			cell = row.createCell( 9);
			cell.setCellValue(AccionDeco.getReversoAcciones(acc));
			cell.setCellStyle(style);
			cell = row.createCell( 10);
			cell.setCellValue(AccionDeco.getMontoCarteAcciones(acc.getRelDetalleCartera() ) );
			cell.setCellStyle(style);
			cell = row.createCell( 11);
			cell.setCellValue(  new HSSFRichTextString(acc.getCartera().getDescripcion()));
			cell.setCellStyle(style);
			cell = row.createCell( 12);
			cell.setCellValue(new HSSFRichTextString(acc.getEmpresaCartera().getNombre()));
			cell.setCellStyle(style);
			cell = row.createCell( 13);
			cell.setCellValue(new HSSFRichTextString(acc.getNombrePropietario()));
			iRow = iRow +1;

		}
		return iRow;
	}
	
	public List<String> getTitlesRptAccCobra() 
	{
		List<String> titles = new ArrayList<String>();
		titles.add("NUMERO CONTRATO");
		titles.add("TITULAR");
		titles.add("ACCION COBRANZA");
		titles.add("RESPUESTA CLIENTE");
		titles.add("SEGUIMIENTO");
		titles.add("COMENTARIOS");
		titles.add("FECHA GESTION");
		titles.add("USUARIO");
		titles.add("PAGO");
		titles.add("REVERSO");
		titles.add("IMPORTE CARTERA");
		titles.add("CARTERA");
		titles.add("EMPRESA");
		titles.add("PROPIETARIO");
		return titles;
	}
	
	public List<String> getTitlesPendAccCobra() 
	{
		List<String> titles = new ArrayList<String>();
		titles.add("NUMERO CONTRATO");
		titles.add("TITULAR");
		titles.add("CARTERA");
		titles.add("EMPRESA");
		titles.add("USUARIO"); // cobrador
		titles.add("FECHA GESTION");
		titles.add("PROPIETARIO");
		
		return titles;
	}
	
	//reporte acciones cobranza pendientes
	public void mkRptDelayActionsCollect(HSSFWorkbook wb, HSSFSheet sheet,CobranzaReporteForm cobranzaReporteForm)
	{
		//List<SqlSiguePendiente> conta = rptPendAccCobra(cobranzaReporteForm);
		try{
		List<SqlAccionesPendientes> conta = rptAccionesPendientes(cobranzaReporteForm);
		
		int iRow = 1;
		int ipage = 0;
		//for (PagerInx page : pager.getPages()){
			//List<SqlSiguePendiente> conta = (List<SqlSiguePendiente>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page); 
			iRow = mkTableDAC(sheet, wb, conta, iRow);
			ipage ++;
		//}
		}catch(FinanMadridException e){
			e.printStackTrace();
		}
		
			
	}
	/**
	 * 
	 * @param sheet
	 * @param wb
	 * @param accs
	 * @param iRow
	 * @return
	 */
	private int mkTableDAC(HSSFSheet sheet, HSSFWorkbook wb, List<SqlAccionesPendientes> accs, int iRow)//  SqlSiguePendiente
	{
		try{
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		HSSFRow row = null;
		HSSFCell cell = null;
		for(SqlAccionesPendientes acc : accs){
			if(acc == null)
				continue;
			
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getContratoPendientes(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getPersonaPendientes(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getCarteraPendientes(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getEmpresaPendientes(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getUsuarioPendientes(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getFechaGestionPendientes(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString((acc.getNombrePropietario()==null)?"":acc.getNombrePropietario()));
			cell.setCellStyle(style);
			iRow = iRow +1;
		}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return iRow;
	}
	/**
	 * 
	 */
	public List<Cartera> getCartera(CatUsuarios catUsuarios){
		 List<Cobradores> cobradores=(List<Cobradores>) findByProperties(Cobradores.class, "catUsuarios.idUsuario = ? ", catUsuarios.getIdUsuario());
		
		
		 List <Cartera> carteras=new ArrayList();
		 for(Cobradores cobradorTem:cobradores ){
			EmpresasCartera  empresaCartera= cobradorTem.getEmpresasCartera();
			empresaCartera.getRelCarteraEmpresas();
			List<RelCarteraEmpresa> listTem= new ArrayList<RelCarteraEmpresa>((Set) empresaCartera.getRelCarteraEmpresas());
			for(RelCarteraEmpresa relCartera:listTem ){
				carteras.add(relCartera.getId().getCartera());
			}			
		 }
		 return carteras;
	}

	/**
	 * 
	 */
	public int mkRptCobranzaStat(int irow, CatUsuarios user, Cartera carte, HSSFWorkbook wb, HSSFSheet sheet,short idEmpresa, short idCobrador) throws FinanMadridException
	{
		PagerBean pager = statRpt(carte, user,idEmpresa,idCobrador);
		for (PagerInx page : pager.getPages())
		{
			List<VwStatCobranza> conta = (List<VwStatCobranza>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page);
			irow = tableCarte(
				sheet, 
				wb, 
				conta, 
				irow, 
				carte.getIdCartera() == null ? DatosRpt.SHORT_ALL : DatosRpt.SHORT);
		}
		return irow;
	}
	//reporte cobranza data
	public int mkRptCobranzaData(int irow, HSSFWorkbook wb, CatUsuarios user, Cartera carte, HSSFSheet sheet,short idEmpresa,short idCotizador,String idCobranza) throws FinanMadridException{
		
		ReportesCobranzaSqlFilter filter= new  ReportesCobranzaSqlFilter(carte.getIdCartera(),idEmpresa,idCotizador,idCobranza);
		List <SqlDatos> conta = (List <SqlDatos>) filterService.findBySqlFilter(filter);
			irow = tableCarte(
				wb, 
				sheet, 
				conta, 
				irow, 
				carte.getIdCartera() == null ? DatosRpt.DATA_ALL : DatosRpt.DATA);	
		return irow;
	}


	public int mkRptCobranzaConData(int irow, HSSFWorkbook wb,
			CatUsuarios user, Cartera carte, HSSFSheet sheet ,short idEmpresa,short idCobrador,boolean datos, String periodo)
			throws FinanMadridException {
		CobranzaReporteConFilter cobranzaReporteConFilter =new 	CobranzaReporteConFilter(getLastCollect(CollectTrack.INIT),carte.getIdCartera(),  idEmpresa, idCobrador,periodo);
		if(datos){
			cobranzaReporteConFilter.setDatos(true);
		}

		//List list= cobranzaReporteConFilter.construirSqlQuery(getSiafaDAO().getSesion()).list();
		List list= cobranzaReporteConFilter.construirSqlQuery(getSiafaDAO().getSesion()).list();
		
		if(datos){
			CobranzaXLSConsData cobranzaXLSConsData=new CobranzaXLSConsData();	
			cobranzaXLSConsData.tableCarte(sheet, wb, list, irow);
		}else{
			CobranzaXLSCons cobranzaXLSCons=new CobranzaXLSCons();	
			cobranzaXLSCons.tableCarte(sheet, wb, list, irow);
		}
		return irow;
	}

	/**
	 * 
	 */
	public List<String> getTitlesCobraCon(DatosRpt dr,boolean datos) {
		List<String> titles = new ArrayList<String>();		
		titles.add("CONTRATO");
		titles.add("TITULAR");				
		titles.add("IMPORTE");
		titles.add("COBRADO");
		titles.add("DEMORAS");
		titles.add("DIFERENCIA");
		titles.add("FECHA GESTION");		
		titles.add("EMPRESA COBRANZA");
		titles.add("COBRADOR");
		titles.add("PROPIETARIO");
		if(datos){
			getTitlesCobraConData(titles);
		}		
		return titles;

	}
	/**
	 * 
	 * @param titles
	 * @return
	 */
	public List<String> getTitlesCobraConData(List titles) {
		
		titles.add("CALLE");
		titles.add("COLONIA");				
		titles.add("CP");
		titles.add("CIUDAD");
		titles.add("ESTADO");
		titles.add("TELEFONO");
		titles.add("TELEFONO 2");		
		titles.add("ANIO");
		titles.add("MARCA");
		titles.add("MODELO");
		titles.add("PROPIETARIO");
		titles.add("ESTATUS");
		
		return titles;

	}
	

}