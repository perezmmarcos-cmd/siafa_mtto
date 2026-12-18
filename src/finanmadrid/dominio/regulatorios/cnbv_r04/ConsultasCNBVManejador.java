package finanmadrid.dominio.regulatorios.cnbv_r04;

import hildebrando.framework.util.FechaUtil;
import hildebrando.framework.util.StringUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.cat.CATGenerico;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04411EprcComSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04411EprcConSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04411ScSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04411SpSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04411SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04415SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04417SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044191SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044192SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044193SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044194SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044195SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044196SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044197SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044198SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte044199SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntE1E2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntE1E3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntE2E1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntE2E3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntE3E1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntE3E2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntIntE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntIntE2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntIntE3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntNvoSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoEntReesE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoFinE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoFinE2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoFinSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoIniE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoIniE2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoIniSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalE1E2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalE1E3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalE2E1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalE2E3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalE3E1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalE3E2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalFallE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalFallE2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalFallE3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalLiqE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalLiqE2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalLiqE3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalVenE1SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalVenE2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420424SaldoSalVenE3SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04420v2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04424v2SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04470SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte0465SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte04660471SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte432SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte433SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte434SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte437SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte438SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte440SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte442SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.Reporte443SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte0463SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte04640469SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte04670472SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte0468SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte430SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.cnbv.SqlReporte431SqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSegurosDetalle;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4111;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4112;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4113;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4114;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE1E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE1E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE3E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntNvo;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntReesE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE1E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE1E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE2E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0415;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0417;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419F;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419G;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419H;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419I;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419T;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_4;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_5;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_6;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_7;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0420;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04630468;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04640469;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0465;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04660471;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04670472;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0470;
import finanmadrid.persistencia.pojo.reportes.SqlReporte430;
import finanmadrid.persistencia.pojo.reportes.SqlReporte431;
import finanmadrid.persistencia.pojo.reportes.SqlReporte432;
import finanmadrid.persistencia.pojo.reportes.SqlReporte433;
import finanmadrid.persistencia.pojo.reportes.SqlReporte434;
import finanmadrid.persistencia.pojo.reportes.SqlReporte437;
import finanmadrid.persistencia.pojo.reportes.SqlReporte438;
import finanmadrid.persistencia.pojo.reportes.SqlReporte440;
import finanmadrid.persistencia.pojo.reportes.SqlReporte442;
import finanmadrid.persistencia.pojo.reportes.SqlReporte443;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasCNBVManejador extends SiafaManejador implements ConsultasCNBVService {
	private static Log log = LogFactory.getLog(ConsultasCNBVManejador.class);
	
	private FilterService filterService;
	private SegurosService segurosManejador;
	private Rpt443Service rpt443Manejador;


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04411(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0411> consultarContenido04411(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0411...");
		try {
			SqlFilter sqlFilterSc = new Reporte04411ScSqlFilter(idPeriodo);
			SqlFilter sqlFilterSp = new Reporte04411SpSqlFilter(idPeriodo);
			SqlFilter sqlFilterEprcCon = new Reporte04411EprcConSqlFilter(idPeriodo);
			SqlFilter sqlFilterEprcCom = new Reporte04411EprcComSqlFilter(idPeriodo);
			
			List<SqlReporte4111> contenidoListSc = new ArrayList<SqlReporte4111>();
			contenidoListSc = (List<SqlReporte4111>) filterService.findBySqlFilter(sqlFilterSc);			
			List<SqlReporte4112> contenidoListSp = new ArrayList<SqlReporte4112>();
			contenidoListSp = (List<SqlReporte4112>) filterService.findBySqlFilter(sqlFilterSp);
			List<SqlReporte4113> contenidoListCon = new ArrayList<SqlReporte4113>();
			contenidoListCon = (List<SqlReporte4113>) filterService.findBySqlFilter(sqlFilterEprcCon);
			List<SqlReporte4114> contenidoListCom = new ArrayList<SqlReporte4114>();
			contenidoListCom = (List<SqlReporte4114>) filterService.findBySqlFilter(sqlFilterEprcCom);
			
			List<SqlReporte0411> contenidoList = new ArrayList<SqlReporte0411>();

			Double totalSaldoCarteraEtapa10 = contenidoListCom.get(0).getTotalEtapa1() + contenidoListCon.get(0).getTotalEtapa1();
			Double totalSaldoCarteraEtapa20 = contenidoListCom.get(0).getTotalEtapa2() + contenidoListCon.get(0).getTotalEtapa2();
			Double totalSaldoCarteraEtapa30 = contenidoListCom.get(0).getTotalEtapa3() + contenidoListCon.get(0).getTotalEtapa3();
			Double totalCapitalEtapa10 = contenidoListCom.get(0).getCapitalEtapa1() + contenidoListCon.get(0).getCapitalEtapa1();
			Double totalCapitalEtapa20 = contenidoListCom.get(0).getCapitalEtapa2() + contenidoListCon.get(0).getCapitalEtapa2();
			Double totalCapitalEtapa30 = contenidoListCom.get(0).getCapitalEtapa3() + contenidoListCon.get(0).getCapitalEtapa3();
			Double totalInteresesEtapa10 = contenidoListCom.get(0).getInteresEtapa1() + contenidoListCon.get(0).getInteresEtapa1();
			Double totalInteresesEtapa20 = contenidoListCom.get(0).getInteresEtapa2() + contenidoListCon.get(0).getInteresEtapa2();
			Double totalInteresesEtapa30 = contenidoListCom.get(0).getInteresEtapa3() + contenidoListCon.get(0).getInteresEtapa3();
			Long totalInteresesMesEtapa1 = contenidoListSc.get(0).getInteresMesEtapa1();
			Long totalInteresesMesEtapa2 = contenidoListSc.get(0).getInteresMesEtapa2();
			Long totalInteresesMesEtapa3 = contenidoListSc.get(0).getInteresMesEtapa3();
			//Long totalComisionAperturaEtapa1 = contenidoListSc.get(0).getComisionEtapa1();
			Long totalComisionAperturaEtapa1 = 0L;
			if(idPeriodo.equals(205L)) {
				totalComisionAperturaEtapa1 = 12419772L;
			}else {
				totalComisionAperturaEtapa1 = contenidoListSc.get(0).getComisionEtapa1();
			}
			
			Long totalComisionAperturaEtapa2 = contenidoListSc.get(0).getComisionEtapa2();
			Long totalComisionAperturaEtapa3 = contenidoListSc.get(0).getComisionEtapa3();
			Long totalSaldoPromedioEtapa1 = contenidoListSp.get(0).getSaldoPromedioEtapa1();
			Long totalSaldoPromedioEtapa2 = contenidoListSp.get(0).getSaldoPromedioEtapa2();
			Long totalSaldoPromedioEtapa3 = contenidoListSp.get(0).getSaldoPromedioEtapa3();
			
			//Long totalSaldoCarteraEtapa1 = (long) Math.round(totalSaldoCarteraEtapa10.longValue());
			Long totalSaldoCarteraEtapa1 = Math.round(totalSaldoCarteraEtapa10);
			Long totalSaldoCarteraEtapa2 = Math.round(totalSaldoCarteraEtapa20);
			Long totalSaldoCarteraEtapa3 = Math.round(totalSaldoCarteraEtapa30);
			Long totalCapitalEtapa1 = Math.round(totalCapitalEtapa10);
			Long totalCapitalEtapa2 = Math.round(totalCapitalEtapa20);
			Long totalCapitalEtapa3 = Math.round(totalCapitalEtapa30);
			Long totalInteresesEtapa1 = Math.round(totalInteresesEtapa10);
			Long totalInteresesEtapa2 = Math.round(totalInteresesEtapa20);
			Long totalInteresesEtapa3 = Math.round(totalInteresesEtapa30);
			
			//Comprobación de totales
			if(!totalSaldoCarteraEtapa1.equals(totalCapitalEtapa1 + totalInteresesEtapa1)) {
				Long diftE1 = (totalCapitalEtapa1 + totalInteresesEtapa1) - totalSaldoCarteraEtapa1;
				if(diftE1.equals(1L)) {
					totalSaldoCarteraEtapa1 = totalSaldoCarteraEtapa1 + 1L;
				}else {
					totalSaldoCarteraEtapa1 = totalSaldoCarteraEtapa1 - 1L;
				}
				
			}
			if(!totalSaldoCarteraEtapa2.equals(totalCapitalEtapa2 + totalInteresesEtapa2)) {
				Long diftE2 = (totalCapitalEtapa2 + totalInteresesEtapa2) - totalSaldoCarteraEtapa2;
				if(diftE2.equals(1L)) {
					totalSaldoCarteraEtapa2 = totalSaldoCarteraEtapa2 + 1L;					
				}else {
					totalSaldoCarteraEtapa2 = totalSaldoCarteraEtapa2 - 1L;
				}
				
			}
			if(!totalSaldoCarteraEtapa3.equals(totalCapitalEtapa3 + totalInteresesEtapa3)) {
				Long diftE3 = (totalCapitalEtapa3 + totalInteresesEtapa3) - totalSaldoCarteraEtapa3;
				if(diftE3.equals(1L)) {
					totalSaldoCarteraEtapa3 = totalSaldoCarteraEtapa3 + 1L;
				}else {
					totalSaldoCarteraEtapa3 = totalSaldoCarteraEtapa3 - 1L;
				}
			}			

			SqlReporte0411 total = new SqlReporte0411(new Long(3L), totalSaldoCarteraEtapa1, totalCapitalEtapa1, totalInteresesEtapa1, totalInteresesMesEtapa1, totalComisionAperturaEtapa1, totalSaldoPromedioEtapa1, 
					totalSaldoCarteraEtapa2, totalCapitalEtapa2, totalInteresesEtapa2, totalInteresesMesEtapa2, totalComisionAperturaEtapa2, totalSaldoPromedioEtapa2, 
					totalSaldoCarteraEtapa3,	totalCapitalEtapa3, totalInteresesEtapa3, totalInteresesMesEtapa3, totalComisionAperturaEtapa3, totalSaldoPromedioEtapa3);
			
			Long comSaldoCarteraEtapa1 = Math.round(contenidoListCom.get(0).getTotalEtapa1());
			Long comSaldoCarteraEtapa2 = Math.round(contenidoListCom.get(0).getTotalEtapa2());
			Long comSaldoCarteraEtapa3 = Math.round(contenidoListCom.get(0).getTotalEtapa3());
			Long comCapitalEtapa1 = Math.round(contenidoListCom.get(0).getCapitalEtapa1());
			Long comCapitalEtapa2 = Math.round(contenidoListCom.get(0).getCapitalEtapa2());
			Long comCapitalEtapa3 = Math.round(contenidoListCom.get(0).getCapitalEtapa3());
			Long comInteresesEtapa1 = Math.round(contenidoListCom.get(0).getInteresEtapa1());
			Long comInteresesEtapa2 = Math.round(contenidoListCom.get(0).getInteresEtapa2());
			Long comInteresesEtapa3 = Math.round(contenidoListCom.get(0).getInteresEtapa3());
			Long comInteresesMesEtapa1 = contenidoListSc.get(1).getInteresMesEtapa1();
			Long comInteresesMesEtapa2 = contenidoListSc.get(1).getInteresMesEtapa2();
			Long comInteresesMesEtapa3 = contenidoListSc.get(1).getInteresMesEtapa3();
			//Long comComisionAperturaEtapa1 = contenidoListSc.get(1).getComisionEtapa1();
			Long comComisionAperturaEtapa1 = 0L;
			if(idPeriodo.equals(205L)) {
				comComisionAperturaEtapa1 = 299754L;
			}else {
				comComisionAperturaEtapa1 = contenidoListSc.get(1).getComisionEtapa1();
			}
			
			Long comComisionAperturaEtapa2 = contenidoListSc.get(1).getComisionEtapa2();
			Long comComisionAperturaEtapa3 = contenidoListSc.get(1).getComisionEtapa3();
			Long comSaldoPromedioEtapa1 = contenidoListSp.get(1).getSaldoPromedioEtapa1();
			Long comSaldoPromedioEtapa2 = contenidoListSp.get(1).getSaldoPromedioEtapa2();
			Long comSaldoPromedioEtapa3 = contenidoListSp.get(1).getSaldoPromedioEtapa3();

			if(!comSaldoCarteraEtapa1.equals(comCapitalEtapa1 + comInteresesEtapa1)) {
				Long difcmE1 = (comCapitalEtapa1 + comInteresesEtapa1) - comSaldoCarteraEtapa1;
				if(difcmE1.equals(1L)) {
					comSaldoCarteraEtapa1 = comSaldoCarteraEtapa1 + 1L;
				}else {
					comSaldoCarteraEtapa1 = comSaldoCarteraEtapa1 - 1L;
				}				
			}
			if(!comSaldoCarteraEtapa2.equals(comCapitalEtapa2 + comInteresesEtapa2)) {
				Long difcmE2 = (comCapitalEtapa2 + comInteresesEtapa2) - comSaldoCarteraEtapa2;
				if(difcmE2.equals(1L)) {
					comSaldoCarteraEtapa2 = comSaldoCarteraEtapa2 + 1L;
				}else {
					comSaldoCarteraEtapa2 = comSaldoCarteraEtapa2 - 1L;
				}
			}
			if(!comSaldoCarteraEtapa3.equals(comCapitalEtapa3 + comInteresesEtapa3)) {
				Long difcmE3 = (comCapitalEtapa3 + comInteresesEtapa3) - comSaldoCarteraEtapa3;
				if(difcmE3.equals(1L)) {
					comSaldoCarteraEtapa3 = comSaldoCarteraEtapa3 + 1L;
				}else {
					comSaldoCarteraEtapa3 = comSaldoCarteraEtapa3 - 1L;
				}
			}
			
			SqlReporte0411 comercial = new SqlReporte0411(new Long(2L), comSaldoCarteraEtapa1, comCapitalEtapa1, comInteresesEtapa1, comInteresesMesEtapa1, comComisionAperturaEtapa1, comSaldoPromedioEtapa1, 
					comSaldoCarteraEtapa2, comCapitalEtapa2, comInteresesEtapa2, comInteresesMesEtapa2, comComisionAperturaEtapa2, comSaldoPromedioEtapa2, 
					comSaldoCarteraEtapa3,	comCapitalEtapa3, comInteresesEtapa3, comInteresesMesEtapa3, comComisionAperturaEtapa3, comSaldoPromedioEtapa3);			
			
			Long conSaldoCarteraEtapa1 = Math.round(contenidoListCon.get(0).getTotalEtapa1());
			Long conSaldoCarteraEtapa2 = Math.round(contenidoListCon.get(0).getTotalEtapa2());
			Long conSaldoCarteraEtapa3 = Math.round(contenidoListCon.get(0).getTotalEtapa3());
			Long conCapitalEtapa1 = Math.round(contenidoListCon.get(0).getCapitalEtapa1());
			Long conCapitalEtapa2 = Math.round(contenidoListCon.get(0).getCapitalEtapa2());
			Long conCapitalEtapa3 = Math.round(contenidoListCon.get(0).getCapitalEtapa3());
			Long conInteresesEtapa1 = Math.round(contenidoListCon.get(0).getInteresEtapa1());
			Long conInteresesEtapa2 = Math.round(contenidoListCon.get(0).getInteresEtapa2());
			Long conInteresesEtapa3 = Math.round(contenidoListCon.get(0).getInteresEtapa3());
			Long conInteresesMesEtapa1 = contenidoListSc.get(2).getInteresMesEtapa1();
			Long conInteresesMesEtapa2 = contenidoListSc.get(2).getInteresMesEtapa2();
			Long conInteresesMesEtapa3 = contenidoListSc.get(2).getInteresMesEtapa3();
			//Long conComisionAperturaEtapa1 = contenidoListSc.get(2).getComisionEtapa1();
			Long conComisionAperturaEtapa1 = 0L;
			if(idPeriodo.equals(205L)) {
				conComisionAperturaEtapa1 = 12120018L;
			}else {
				conComisionAperturaEtapa1 = contenidoListSc.get(2).getComisionEtapa1();
			}
				
			Long conComisionAperturaEtapa2 = contenidoListSc.get(2).getComisionEtapa2();
			Long conComisionAperturaEtapa3 = contenidoListSc.get(2).getComisionEtapa3();
			Long conSaldoPromedioEtapa1 = contenidoListSp.get(2).getSaldoPromedioEtapa1();
			Long conSaldoPromedioEtapa2 = contenidoListSp.get(2).getSaldoPromedioEtapa2();
			Long conSaldoPromedioEtapa3 = contenidoListSp.get(2).getSaldoPromedioEtapa3();
			
			if(!conSaldoCarteraEtapa1.equals(conCapitalEtapa1 + conInteresesEtapa1)) {
				Long difcoE1 = (conCapitalEtapa1 + conInteresesEtapa1) - conSaldoCarteraEtapa1;
				if(difcoE1.equals(1L)) {
					conSaldoCarteraEtapa1 = conSaldoCarteraEtapa1 + 1L;
				}else {
					conSaldoCarteraEtapa1 = conSaldoCarteraEtapa1 - 1L;
				}
			}
			if(!conSaldoCarteraEtapa2.equals(conCapitalEtapa2 + conInteresesEtapa2)) {
				Long difcoE2 = (conCapitalEtapa2 + conInteresesEtapa2) - conSaldoCarteraEtapa2;
				if(difcoE2.equals(1L)) {
					conSaldoCarteraEtapa2 = conSaldoCarteraEtapa2 + 1L;
				}else {
					conSaldoCarteraEtapa2 = conSaldoCarteraEtapa2 - 1L;
				}
			}
			if(!conSaldoCarteraEtapa3.equals(conCapitalEtapa3 + conInteresesEtapa3)) {
				Long difcoE3 = (conCapitalEtapa3 + conInteresesEtapa3) - conSaldoCarteraEtapa3;
				if(difcoE3.equals(1L)) {
					conSaldoCarteraEtapa3 = conSaldoCarteraEtapa3 + 1L;
				}else {
					conSaldoCarteraEtapa3 = conSaldoCarteraEtapa3 - 1L;
				}
			}
			
			SqlReporte0411 consumo = new SqlReporte0411(new Long(1L), conSaldoCarteraEtapa1, conCapitalEtapa1, conInteresesEtapa1, conInteresesMesEtapa1, conComisionAperturaEtapa1, conSaldoPromedioEtapa1, 
					conSaldoCarteraEtapa2, conCapitalEtapa2, conInteresesEtapa2, conInteresesMesEtapa2, conComisionAperturaEtapa2, conSaldoPromedioEtapa2, 
					conSaldoCarteraEtapa3,	conCapitalEtapa3, conInteresesEtapa3, conInteresesMesEtapa3, conComisionAperturaEtapa3, conSaldoPromedioEtapa3);			
			
			contenidoList.add(total);
			contenidoList.add(comercial);
			contenidoList.add(consumo);
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0411");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04411(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0411> consultarContenido04411Sc(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0411...");
		try {
			SqlFilter sqlFilterSc = new Reporte04411ScSqlFilter(idPeriodo);
			List<SqlReporte0411> contenidoListSc = new ArrayList<SqlReporte0411>();
			contenidoListSc = (List<SqlReporte0411>) filterService.findBySqlFilter(sqlFilterSc);
			
			return contenidoListSc;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0411");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04411(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0411> consultarContenido04411Sp(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0411...");
		try {
			SqlFilter sqlFilterSp = new Reporte04411SpSqlFilter(idPeriodo);
			List<SqlReporte0411> contenidoListSp = new ArrayList<SqlReporte0411>();
			contenidoListSp = (List<SqlReporte0411>) filterService.findBySqlFilter(sqlFilterSp);
			
			return contenidoListSp;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0411");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04411(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0411> consultarContenido04411EprcCon(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0411...");
		try {
			SqlFilter sqlFilterEprcCon = new Reporte04411EprcConSqlFilter(idPeriodo);
			List<SqlReporte0411> contenidoListEprcCon = new ArrayList<SqlReporte0411>();
			contenidoListEprcCon = (List<SqlReporte0411>) filterService.findBySqlFilter(sqlFilterEprcCon);
			
			return contenidoListEprcCon;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0411");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04411(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0411> consultarContenido04411EprcCom(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0411...");
		try {
			SqlFilter sqlFilterEprcCom = new  Reporte04411EprcComSqlFilter(idPeriodo);
			List<SqlReporte0411> contenidoListEprcCom = new ArrayList<SqlReporte0411>();
			contenidoListEprcCom = (List<SqlReporte0411>) filterService.findBySqlFilter(sqlFilterEprcCom);
			
			return contenidoListEprcCom;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0411");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04415(java.lang.Long, boolean)
	 */
	@Override
	public List<SqlReporte0415> consultarContenido04415(Long idPeriodo, boolean detalle) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0415...");
		try {
			
			SqlFilter sqlFilter = new Reporte04415SqlFilter(idPeriodo,false,detalle);
			List<SqlReporte0415> contenidoList = (List<SqlReporte0415>) filterService.findBySqlFilter(sqlFilter);
			
			if (!detalle) {
				sqlFilter = new Reporte04415SqlFilter(idPeriodo,true,false);
				List<SqlReporte0415> contenidoTotalesList = (List<SqlReporte0415>) filterService.findBySqlFilter(sqlFilter);				
				contenidoList.addAll(contenidoTotalesList);
			}	
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0415");
		}
	}
	
	
	@Override
	public List<SqlReporte0417> consultarContenido04417(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0417...");
		try {
			SqlFilter sqlFilter = new Reporte04417SqlFilter(idPeriodo);
			List<SqlReporte0417> contenidoList = (List<SqlReporte0417>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0417");
		}
	}
	
	@Override
	public List<SqlReporte0419> consultarContenido04419(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			SqlFilter sqlFilter = new Reporte044191SqlFilter(idPeriodo);
			List<SqlReporte0419> contenidoList = (List<SqlReporte0419>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419> consultarContenido04419A(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			SqlFilter sqlFilter = new Reporte044199SqlFilter(idPeriodo);
			List<SqlReporte0419> contenidoList = (List<SqlReporte0419>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}	
	
	@Override
	public List<SqlReporte0419_7> consultarContenido044191(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			SqlFilter sqlFilter = new Reporte044192SqlFilter(idPeriodo);
			List<SqlReporte0419_7> contenidoVenta = (List<SqlReporte0419_7>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoVenta;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419_6> consultarContenido044192(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			SqlFilter sqlFilter = new Reporte044193SqlFilter(idPeriodo);
			List<SqlReporte0419_6> contenidoFallido = (List<SqlReporte0419_6>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoFallido;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419_1> consultarContenido044193(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			SqlFilter sqlFilter = new Reporte044194SqlFilter(idPeriodo);
			List<SqlReporte0419_1> contenidoCalif = (List<SqlReporte0419_1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoCalif;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419> consultarContenido044194(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			SqlFilter sqlFilterCN = new Reporte044195SqlFilter(idPeriodo);
			List<SqlReporte0419_2> contenidoCalifNuevos = (List<SqlReporte0419_2>) filterService.findBySqlFilter(sqlFilterCN);
			
			List<SqlReporte0419> contenidoTotal = new ArrayList<SqlReporte0419>();
			//contenidoTotal = contenidoTotal.addAll(contenidoCalifNuevos);
			
			if(!contenidoCalifNuevos.isEmpty()){
				for(SqlReporte0419_2 reporteDatos : contenidoCalifNuevos){
					SqlReporte0419 newPojo = new SqlReporte0419();
					newPojo.setIdTipoCartera(reporteDatos.getIdTipoCartera());
					newPojo.setReserva(reporteDatos.getReserva());
					contenidoTotal.add(newPojo);
				}
			}
			
			return contenidoTotal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419> consultarContenido044195(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
			
			SqlFilter sqlFilterCL = new Reporte044196SqlFilter(idPeriodo);
			List<SqlReporte0419_3> contenidoCalifLiq = (List<SqlReporte0419_3>) filterService.findBySqlFilter(sqlFilterCL);
			
			List<SqlReporte0419> contenidoTotal = new ArrayList<SqlReporte0419>();
			
			if(!contenidoCalifLiq.isEmpty()){
				for(SqlReporte0419_3 reporteDatos : contenidoCalifLiq){
					SqlReporte0419 newPojo = new SqlReporte0419();
					newPojo.setIdTipoCartera(reporteDatos.getIdTipoCartera());
					newPojo.setReserva(reporteDatos.getReserva());
					contenidoTotal.add(newPojo);
				}
			}
			
			return contenidoTotal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419> consultarContenido044196(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
		
			SqlFilter sqlFilterCB = new Reporte044197SqlFilter(idPeriodo);
			List<SqlReporte0419_4> contenidoCalifBajaRes = (List<SqlReporte0419_4>) filterService.findBySqlFilter(sqlFilterCB);

			List<SqlReporte0419> contenidoTotal = new ArrayList<SqlReporte0419>();
			
			if(!contenidoCalifBajaRes.isEmpty()){
				for(SqlReporte0419_4 reporteDatos : contenidoCalifBajaRes){
					SqlReporte0419 newPojo = new SqlReporte0419();
					newPojo.setIdTipoCartera(reporteDatos.getIdTipoCartera());
					newPojo.setReserva(reporteDatos.getReserva());
					newPojo.setReservaAnterior(reporteDatos.getReservaAnterior());
					contenidoTotal.add(newPojo);
				}
			}
			
			return contenidoTotal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419> consultarContenido044197(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0419...");
		try {
		
			SqlFilter sqlFilterCB = new Reporte044198SqlFilter(idPeriodo);
			List<SqlReporte0419_5> contenidoCalifBajaRes = (List<SqlReporte0419_5>) filterService.findBySqlFilter(sqlFilterCB);

			List<SqlReporte0419> contenidoTotal = new ArrayList<SqlReporte0419>();
			
			if(!contenidoCalifBajaRes.isEmpty()){
				for(SqlReporte0419_5 reporteDatos : contenidoCalifBajaRes){
					SqlReporte0419 newPojo = new SqlReporte0419();
					newPojo.setIdTipoCartera(reporteDatos.getIdTipoCartera());
					newPojo.setReserva(reporteDatos.getReserva());
					newPojo.setReservaAnterior(reporteDatos.getReservaAnterior());
					contenidoTotal.add(newPojo);
				}
			}
			
			return contenidoTotal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0419");
		}
	}
	
	@Override
	public List<SqlReporte0419T> consultarContenido04419T(Long idPeriodo) throws FinanMadridException {
		
		try {
			List<SqlReporte0419T> reporteTotal = new ArrayList<SqlReporte0419T>();
			
			List<SqlReporte0419> contenidoList = consultarContenido04419(idPeriodo);
			List<SqlReporte0419_7> contenidoVenta = consultarContenido044191(idPeriodo);
			List<SqlReporte0419_6> contenidoFallidos = consultarContenido044192(idPeriodo);
			List<SqlReporte0419_1> contenidoCalif = consultarContenido044193(idPeriodo);
			List<SqlReporte0419> contenidoCancelacionN = consultarContenido044194(idPeriodo);
			List<SqlReporte0419> contenidoCancelacionL = consultarContenido044195(idPeriodo);
			List<SqlReporte0419> contenidoCancelacionB = consultarContenido044196(idPeriodo);
			List<SqlReporte0419> contenidoCancelacionA = consultarContenido044197(idPeriodo);
			List<SqlReporte0419> contenidoCancelacion = new ArrayList<SqlReporte0419>();
			SqlReporte0419F reservaAnterior = new SqlReporte0419F();
			SqlReporte0419I reservaActual = new SqlReporte0419I();
			SqlReporte0419I reservaVentaTotal = new SqlReporte0419I();
			SqlReporte0419I reservaFallidosTotal = new SqlReporte0419I();
			SqlReporte0419I reservaCalCargoTotal = new SqlReporte0419I();
			SqlReporte0419I reservaCalAbonoTotal = new SqlReporte0419I();
			SqlReporte0419I reservaCancelacionTotal = new SqlReporte0419I();
			SqlReporte0419I reservaCancelacionTotalCon = new SqlReporte0419I();
			SqlReporte0419I reservaCancelacionTotalCom = new SqlReporte0419I();
			SqlReporte0419I reservaCargos = new SqlReporte0419I();
			SqlReporte0419I reservaAbonos = new SqlReporte0419I();
			SqlReporte0419I reservaOtrosAbonos = new SqlReporte0419I();
			BigDecimal importeReservaTot = new BigDecimal("0.0");
			BigDecimal importeReservaVentaCom = new BigDecimal("0.0");
			BigDecimal importeReservaVentaCon = new BigDecimal("0.0");
			BigDecimal importeReservaFallido = new BigDecimal("0.0");
			BigDecimal importeReservaFallidoCom = new BigDecimal("0.0");
			BigDecimal importeReservaFallidoCon = new BigDecimal("0.0");
			BigDecimal importeReservaCalCargo = new BigDecimal("0.0");
			BigDecimal importeReservaCalCargoCom = new BigDecimal("0.0");
			BigDecimal importeReservaCalCargoCon = new BigDecimal("0.0");
			BigDecimal importeReservaCalAbono = new BigDecimal("0.0");
			BigDecimal importeReservaCalAbonoCom = new BigDecimal("0.0");
			BigDecimal importeReservaCalAbonoCon = new BigDecimal("0.0");
			BigDecimal importeReservaCancelacion = new BigDecimal("0.0");
			BigDecimal importeReservaCancelacionCom = new BigDecimal("0.0");
			BigDecimal importeReservaCancelacionCon = new BigDecimal("0.0");
			BigDecimal importeReservaNuevos = new BigDecimal("0.0");
			BigDecimal importeReservaAumento = new BigDecimal("0.0");
			BigDecimal importeReservaAnulado = new BigDecimal("0.0");
			BigDecimal importeReservaAnuladoCon = new BigDecimal("0.0");
			BigDecimal importeReservaAnuladoCom = new BigDecimal("0.0");
			
			for(SqlReporte0419 reporte0419 : contenidoList){
				reservaAnterior.setIdTipoCartera(reporte0419.getIdTipoCartera());
				reservaAnterior.setReservaAnterior(reporte0419.getReservaAnterior());
				reservaActual.setIdTipoCartera(reporte0419.getIdTipoCartera());
				reservaActual.setReserva(reporte0419.getReserva());
			}
			
			if(!contenidoVenta.isEmpty()){
				for(SqlReporte0419_7 reporte0419 : contenidoVenta){
					if(reporte0419.getIdTipoCartera().equals(1L)){
						importeReservaVentaCon = importeReservaVentaCon.add(new BigDecimal(reporte0419.getReservaAnterior()));
					}else{
						importeReservaVentaCom = importeReservaVentaCom.add(new BigDecimal(reporte0419.getReservaAnterior()));
					}
				}
			}
			
			importeReservaTot = importeReservaTot.add(importeReservaVentaCom).add(importeReservaVentaCon);
					
			if(!contenidoFallidos.isEmpty()){
				for(SqlReporte0419_6 reporte0419 : contenidoFallidos){
					if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && reporte0419.getSqlReporteId().getEstatus().equals("58")){
						importeReservaFallidoCon = importeReservaFallidoCon.add(new BigDecimal(reporte0419.getReserva()));
					}else if (reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && reporte0419.getSqlReporteId().getEstatus().equals("24")){
						importeReservaAnuladoCon = importeReservaAnuladoCon.add(new BigDecimal(reporte0419.getReserva()));
					}else if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(2L) && reporte0419.getSqlReporteId().getEstatus().equals("58")){
						importeReservaFallidoCom = importeReservaFallidoCom.add(new BigDecimal(reporte0419.getReserva()));
					}else{
						importeReservaAnuladoCom = importeReservaAnuladoCom.add(new BigDecimal(reporte0419.getReserva()));
					}
				}
			}

			importeReservaFallido = importeReservaFallido.add(importeReservaFallidoCom).add(importeReservaFallidoCon);
			importeReservaAnulado = importeReservaAnulado.add(importeReservaAnuladoCom).add(importeReservaAnuladoCon);
			
			if(!contenidoCalif.isEmpty()){
				for(SqlReporte0419_1 reporte0419 : contenidoCalif){
					if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && reporte0419.getSqlReporteId().getDiferencia().equals("MEJORO")){
						importeReservaCalCargoCon = importeReservaCalCargoCon.add(new BigDecimal(reporte0419.getReserva()).abs());
					}else if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(2L) && reporte0419.getSqlReporteId().getDiferencia().equals("MEJORO")){
						importeReservaCalCargoCom = importeReservaCalCargoCom.add(new BigDecimal(reporte0419.getReserva()).abs());
					}
				}
			}

			importeReservaCalCargo = importeReservaCalCargo.add(importeReservaCalCargoCom).add(importeReservaCalCargoCon.abs());
			
			if(!contenidoCalif.isEmpty()){
				for(SqlReporte0419_1 reporte0419 : contenidoCalif){
					if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && reporte0419.getSqlReporteId().getDiferencia().equals("EMPEORO")){
						importeReservaCalAbonoCon = importeReservaCalAbonoCon.add(new BigDecimal(reporte0419.getReserva()).abs());
					}else if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(2L) && reporte0419.getSqlReporteId().getDiferencia().equals("EMPEORO")){
						importeReservaCalAbonoCom = importeReservaCalAbonoCom.add(new BigDecimal(reporte0419.getReserva()).abs());
					}
				}
			}
			
			importeReservaCalAbono = importeReservaCalAbono.add(importeReservaCalAbonoCom).add(importeReservaCalAbonoCon.abs());
			
			//contenidoCancelacion.addAll(contenidoCancelacionN);
			contenidoCancelacion.addAll(contenidoCancelacionL);
			contenidoCancelacion.addAll(contenidoCancelacionB);
			
			if(!contenidoCancelacion.isEmpty()){
				for(SqlReporte0419 reporte : contenidoCancelacion){
					if(reporte.getIdTipoCartera().equals(1L)){
						importeReservaCancelacionCon = importeReservaCancelacionCon.add(new BigDecimal(reporte.getReserva()));
					}
					else if(reporte.getIdTipoCartera().equals(2L)){
						importeReservaCancelacionCom = importeReservaCancelacionCom.add(new BigDecimal(reporte.getReserva()));
					}
				}
			}
			
			if(!contenidoCancelacionN.isEmpty()){
				for(SqlReporte0419 reporte : contenidoCancelacionN){
					importeReservaNuevos = importeReservaNuevos.add(new BigDecimal(reporte.getReserva()));
				}
			}
			
			if(!contenidoCancelacionA.isEmpty()){
				for(SqlReporte0419 reporte : contenidoCancelacionA){
					importeReservaAumento = importeReservaAumento.add(new BigDecimal(reporte.getReserva()));
				}
			}
			
			if(!importeReservaCancelacionCon.equals("0.0")){
				reservaCancelacionTotalCon.setIdTipoCartera(1L);
				reservaCancelacionTotalCon.setReserva(importeReservaCancelacionCon.toString());

			}
			
			if(!importeReservaCancelacionCom.equals("0.0")){
				reservaCancelacionTotalCom.setIdTipoCartera(2L);
				reservaCancelacionTotalCom.setReserva(importeReservaCancelacionCom.toString());

			}
			
			importeReservaCancelacion = importeReservaCancelacion.add(importeReservaCancelacionCom);
			importeReservaCancelacion = importeReservaCancelacion.add(importeReservaCancelacionCon);
			
			//CARGOS
			reservaCargos.setIdTipoCartera(3L);
			reservaCargos.setReserva(importeReservaFallido.add(importeReservaTot).add(importeReservaCalCargo).add(importeReservaCancelacion).add(importeReservaAnulado).toString());

			//ABONOS
			reservaAbonos.setIdTipoCartera(3L);
			reservaAbonos.setReserva(importeReservaCalAbono.add(importeReservaNuevos.add(importeReservaAumento.abs())).toString());
			
			//Venta de Cartera
			reservaVentaTotal.setIdTipoCartera(3L);
			reservaVentaTotal.setReserva(importeReservaTot.toString());
			
			//Cambio Estatus a Fallidos
			reservaFallidosTotal.setIdTipoCartera(3L);
			reservaFallidosTotal.setReserva(importeReservaFallido.toString());
			
			//Cancelacion de estimaciones por calificaci�n (CARGOS)
			reservaCalCargoTotal.setIdTipoCartera(3L);
			reservaCalCargoTotal.setReserva(importeReservaCalCargo.toString());
			
			//Creaci�n de estimaciones por calificaci�n (ABONOS)
			reservaCalAbonoTotal.setIdTipoCartera(3L);
			reservaCalAbonoTotal.setReserva(importeReservaCalAbono.toString());
			
			//Cancelaci�n de estimaciones por cobro de cartera
			reservaCancelacionTotal.setIdTipoCartera(3L);
			reservaCancelacionTotal.setReserva(importeReservaCancelacion.toString());
		
			//Otros Abonos (Venta de Cartera)
			reservaOtrosAbonos.setIdTipoCartera(3L);
			reservaOtrosAbonos.setReserva(importeReservaNuevos.add(importeReservaAumento.abs()).toString());
			
			reporteTotal.add(new SqlReporte0419T(3L,"Saldo inicial del mes",reservaAnterior.getReservaAnterior()));
			reporteTotal.add(new SqlReporte0419T(3L,"CARGOS",reservaCargos.getReserva()));
			reporteTotal.add(new SqlReporte0419T(3L,"Castigos",reservaFallidosTotal.getReserva()));
			reporteTotal.add(new SqlReporte0419T(2L,"Castigos Comercial",importeReservaFallidoCom.toString()));
			reporteTotal.add(new SqlReporte0419T(1L,"Castigos Consumo",importeReservaFallidoCon.toString()));
			reporteTotal.add(new SqlReporte0419T(3L,"Otros Castigos","0"));
			reporteTotal.add(new SqlReporte0419T(3L,"Venta Cartera",importeReservaTot.toString()));
			reporteTotal.add(new SqlReporte0419T(2L,"Venta Cartera Comercial",importeReservaVentaCom.toString()));
			reporteTotal.add(new SqlReporte0419T(1L,"Venta Cartera Consumo",importeReservaVentaCon.toString()));
			reporteTotal.add(new SqlReporte0419T(3L,"Cancelacion Cobro Cartera",importeReservaCancelacion.toString()));
			reporteTotal.add(new SqlReporte0419T(2L,"Cancelacion Cobro Cartera Comercial",importeReservaCancelacionCom.toString()));
			reporteTotal.add(new SqlReporte0419T(1L,"Cancelacion Cobro Cartera Consumo",importeReservaCancelacionCon.toString()));
			reporteTotal.add(new SqlReporte0419T(3L,"Cancelacion Calificacion",importeReservaCalCargo.toString()));
			reporteTotal.add(new SqlReporte0419T(2L,"Cancelacion Calificacion Comercial",importeReservaCalCargoCom.toString()));
			reporteTotal.add(new SqlReporte0419T(1L,"Cancelacion Calificacion Consumo",importeReservaCalCargoCon.toString()));
			reporteTotal.add(new SqlReporte0419T(3L,"Otros Cargos",importeReservaAnulado.toString()));
			reporteTotal.add(new SqlReporte0419T(3L,"ABONOS",reservaAbonos.getReserva()));
			reporteTotal.add(new SqlReporte0419T(3L,"Creacion Estimaciones Calificacion",importeReservaCalAbono.toString()));
			reporteTotal.add(new SqlReporte0419T(2L,"Creacion Estimaciones Calificacion Comercial",importeReservaCalAbonoCom.toString()));
			reporteTotal.add(new SqlReporte0419T(1L,"Creacion Estimaciones Calificacion Consumo",importeReservaCalAbonoCon.toString()));
			reporteTotal.add(new SqlReporte0419T(3L,"Creacion Estimaciones Adicionales","0"));
			reporteTotal.add(new SqlReporte0419T(3L,"Derivadas Adquisiciones","0"));
			reporteTotal.add(new SqlReporte0419T(2L,"Derivadas Adquisiciones Comercial","0"));
			reporteTotal.add(new SqlReporte0419T(1L,"Derivadas Adquisiciones Consumo","0"));
			reporteTotal.add(new SqlReporte0419T(3L,"Otros Abonos",reservaOtrosAbonos.getReserva()));
			reporteTotal.add(new SqlReporte0419T(3L,"Saldo final del mes",reservaActual.getReserva()));
			//reporteTotal.add(new SqlReporte0419T(3L,"Otros Movimientos","0"));
			
			return reporteTotal;
			
		}catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0419");
		}
		
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04420(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0420> consultarContenido04420(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0420...");
		try {
			SqlFilter sqlFilter = new Reporte04420v2SqlFilter(idPeriodo);
			List<SqlReporte0420> contenidoList = (List<SqlReporte0420>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#consultarContenido04424(java.lang.Long)
	 */
	@Override
	public List<SqlReporte0420> consultarContenido04424(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0424...");
		try {
			SqlFilter sqlFilter = new Reporte04424v2SqlFilter(idPeriodo);
			List<SqlReporte0420> contenidoList = (List<SqlReporte0420>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0424");
		}
	}
	
	//420 ETAPA 3 INICIO
	@Override
	public List<SqlReporte420424SiE3> consultarContenido04420Si(Long idPeriodo, Long etapa) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SiE3> contenidoListSi = new ArrayList<SqlReporte420424SiE3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoIniSqlFilter(idPeriodo, etapa);
			contenidoListSi = (List<SqlReporte420424SiE3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSi;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SEntE1E3> consultarContenido04420SE1E3(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntE1E3> contenidoListSEntE1E3 = new ArrayList<SqlReporte420424SEntE1E3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntE1E3SqlFilter(idPeriodo);
			contenidoListSEntE1E3 = (List<SqlReporte420424SEntE1E3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntE1E3;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SEntE2E3> consultarContenido04420SE2E3(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntE2E3> contenidoListSEntE2E3 = new ArrayList<SqlReporte420424SEntE2E3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntE2E3SqlFilter(idPeriodo);
			contenidoListSEntE2E3 = (List<SqlReporte420424SEntE2E3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntE2E3;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SEntIntE3> consultarContenido04420SEntIntE3(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntIntE3> contenidoListSEntIntE3 = new ArrayList<SqlReporte420424SEntIntE3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntIntE3SqlFilter(idPeriodo);
			contenidoListSEntIntE3 = (List<SqlReporte420424SEntIntE3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntIntE3;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SSalLiqE3> consultarContenido04420SSalLiqE3(Long idPeriodo)	throws FinanMadridException {
		List<SqlReporte420424SSalLiqE3> contenidoListLiqE3 = new ArrayList<SqlReporte420424SSalLiqE3>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalLiqE3SqlFilter(idPeriodo);
		contenidoListLiqE3 = (List<SqlReporte420424SSalLiqE3>) filterService.findBySqlFilter(sqlFilter);
		return contenidoListLiqE3;
	}

	@Override
	public List<SqlReporte420424SSalFallE3> consultarContenido04420SSalFallE3(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalFallE3> contenidoListFallE3 = new ArrayList<SqlReporte420424SSalFallE3>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalFallE3SqlFilter(idPeriodo);
		contenidoListFallE3 = (List<SqlReporte420424SSalFallE3>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListFallE3;
	}
	
	@Override
	public List<SqlReporte420424SSalVenE3> consultarContenido04420SSalVenE3(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalVenE3> contenidoListVenE3 = new ArrayList<SqlReporte420424SSalVenE3>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalVenE3SqlFilter(idPeriodo);
		contenidoListVenE3 = (List<SqlReporte420424SSalVenE3>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListVenE3;
	}

	@Override
	public List<SqlReporte420424SSalE3E1> consultarContenido04420SSalE3E1(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalE3E1> contenidoListE3E1 = new ArrayList<SqlReporte420424SSalE3E1>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalE3E1SqlFilter(idPeriodo);
		contenidoListE3E1 = (List<SqlReporte420424SSalE3E1>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListE3E1;
	}

	@Override
	public List<SqlReporte420424SSalE3E2> consultarContenido04420SSalE3E2(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalE3E2> contenidoListE3E2 = new ArrayList<SqlReporte420424SSalE3E2>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalE3E2SqlFilter(idPeriodo);
		contenidoListE3E2 = (List<SqlReporte420424SSalE3E2>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListE3E2;
	}	
	
	@Override
	public List<SqlReporte420424SfE3> consultarContenido04420Sf(Long idPeriodo, Long etapa) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SfE3> contenidoListSf = new ArrayList<SqlReporte420424SfE3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoFinSqlFilter(idPeriodo, etapa);
			contenidoListSf = (List<SqlReporte420424SfE3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSf;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	//420 ETAPA 3 FIN
	
	//424 ETAPA 1 INICIO
	@Override
	public List<SqlReporte420424SiE1> consultarContenido04420SiE1(Long idPeriodo, Long etapa) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SiE1> contenidoListSiE1 = new ArrayList<SqlReporte420424SiE1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoIniE1SqlFilter(idPeriodo, etapa);
			contenidoListSiE1 = (List<SqlReporte420424SiE1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSiE1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	public List<SqlReporte420424SEntNvo> consultarContenido04420SEntNvo(Long idPeriodo) throws FinanMadridException{
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntNvo> contenidoListSEntNvo = new ArrayList<SqlReporte420424SEntNvo>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntNvoSqlFilter(idPeriodo);
			contenidoListSEntNvo = (List<SqlReporte420424SEntNvo>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntNvo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SEntE2E1> consultarContenido04420SE2E1(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntE2E1> contenidoListSEntE2E1 = new ArrayList<SqlReporte420424SEntE2E1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntE2E1SqlFilter(idPeriodo);
			contenidoListSEntE2E1 = (List<SqlReporte420424SEntE2E1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntE2E1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SEntE3E1> consultarContenido04420SE3E1(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntE3E1> contenidoListSEntE3E1 = new ArrayList<SqlReporte420424SEntE3E1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntE3E1SqlFilter(idPeriodo);
			contenidoListSEntE3E1 = (List<SqlReporte420424SEntE3E1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntE3E1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SEntIntE1> consultarContenido04420SEntIntE1(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntIntE1> contenidoListSEntIntE1 = new ArrayList<SqlReporte420424SEntIntE1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntIntE1SqlFilter(idPeriodo);
			contenidoListSEntIntE1 = (List<SqlReporte420424SEntIntE1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntIntE1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SEntReesE1> consultarContenido04420SEntReesE1(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			CatPeriodosContables periodo = (CatPeriodosContables)findById(idPeriodo, CatPeriodosContables.class);
			String mes = periodo.getPeriodo().substring(4,6);
			String anio = periodo.getPeriodo().substring(0,4);
			String fechaInicio = "01/"+mes+"/"+anio;
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
			Date fechaIni = format.parse(fechaInicio);
			Date fechaFin = FechaUtil.ultimoDiaMes(fechaIni);
			String fechaFinal = format.format(fechaFin);
			
			List<SqlReporte420424SEntReesE1> contenidoListSEntReesE1 = new ArrayList<SqlReporte420424SEntReesE1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntReesE1SqlFilter(idPeriodo, fechaInicio, fechaFinal);
			contenidoListSEntReesE1 = (List<SqlReporte420424SEntReesE1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntReesE1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SSalLiqE1> consultarContenido04420SSalLiqE1(Long idPeriodo)	throws FinanMadridException {
		List<SqlReporte420424SSalLiqE1> contenidoListLiqE1 = new ArrayList<SqlReporte420424SSalLiqE1>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalLiqE1SqlFilter(idPeriodo);
		contenidoListLiqE1 = (List<SqlReporte420424SSalLiqE1>) filterService.findBySqlFilter(sqlFilter);
		return contenidoListLiqE1;
	}

	@Override
	public List<SqlReporte420424SSalFallE1> consultarContenido04420SSalFallE1(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalFallE1> contenidoListFallE1 = new ArrayList<SqlReporte420424SSalFallE1>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalFallE1SqlFilter(idPeriodo);
		contenidoListFallE1 = (List<SqlReporte420424SSalFallE1>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListFallE1;
	}

	@Override
	public List<SqlReporte420424SSalVenE1> consultarContenido04420SSalVenE1(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalVenE1> contenidoListVenE1 = new ArrayList<SqlReporte420424SSalVenE1>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalVenE1SqlFilter(idPeriodo);
		contenidoListVenE1 = (List<SqlReporte420424SSalVenE1>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListVenE1;
	}
	
	@Override
	public List<SqlReporte420424SSalE1E2> consultarContenido04420SSalE1E2(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SSalE1E2> contenidoListSSalE1E2 = new ArrayList<SqlReporte420424SSalE1E2>();
			SqlFilter sqlFilter = new Reporte04420424SaldoSalE1E2SqlFilter(idPeriodo);
			contenidoListSSalE1E2 = (List<SqlReporte420424SSalE1E2>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSSalE1E2;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SSalE1E3> consultarContenido04420SSalE1E3(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SSalE1E3> contenidoListSSalE1E3 = new ArrayList<SqlReporte420424SSalE1E3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoSalE1E3SqlFilter(idPeriodo);
			contenidoListSSalE1E3 = (List<SqlReporte420424SSalE1E3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSSalE1E3;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SfE1> consultarContenido04420SfE1(Long idPeriodo, Long etapa) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SfE1> contenidoListSfE1 = new ArrayList<SqlReporte420424SfE1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoFinE1SqlFilter(idPeriodo, etapa);
			contenidoListSfE1 = (List<SqlReporte420424SfE1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSfE1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	//424 ETAPA 1 FIN
	
	//424 ETAPA 2 INICIO
	@Override
	public List<SqlReporte420424SiE2> consultarContenido04420SiE2(Long idPeriodo, Long etapa) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SiE2> contenidoListSiE2 = new ArrayList<SqlReporte420424SiE2>();
			SqlFilter sqlFilter = new Reporte04420424SaldoIniE2SqlFilter(idPeriodo, etapa);
			contenidoListSiE2 = (List<SqlReporte420424SiE2>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSiE2;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SEntE1E2> consultarContenido04420SE1E2(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntE1E2> contenidoListSEntE1E2 = new ArrayList<SqlReporte420424SEntE1E2>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntE1E2SqlFilter(idPeriodo);
			contenidoListSEntE1E2 = (List<SqlReporte420424SEntE1E2>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntE1E2;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SEntE3E2> consultarContenido04420SE3E2(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntE3E2> contenidoListSEntE3E2 = new ArrayList<SqlReporte420424SEntE3E2>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntE3E2SqlFilter(idPeriodo);
			contenidoListSEntE3E2 = (List<SqlReporte420424SEntE3E2>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntE3E2;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SEntIntE2> consultarContenido04420SEntIntE2(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SEntIntE2> contenidoListSEntIntE2 = new ArrayList<SqlReporte420424SEntIntE2>();
			SqlFilter sqlFilter = new Reporte04420424SaldoEntIntE2SqlFilter(idPeriodo);
			contenidoListSEntIntE2 = (List<SqlReporte420424SEntIntE2>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSEntIntE2;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}
	
	@Override
	public List<SqlReporte420424SSalLiqE2> consultarContenido04420SSalLiqE2(Long idPeriodo)	throws FinanMadridException {
		List<SqlReporte420424SSalLiqE2> contenidoListLiqE2 = new ArrayList<SqlReporte420424SSalLiqE2>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalLiqE2SqlFilter(idPeriodo);
		contenidoListLiqE2 = (List<SqlReporte420424SSalLiqE2>) filterService.findBySqlFilter(sqlFilter);
		return contenidoListLiqE2;
	}

	@Override
	public List<SqlReporte420424SSalFallE2> consultarContenido04420SSalFallE2(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalFallE2> contenidoListFallE2 = new ArrayList<SqlReporte420424SSalFallE2>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalFallE2SqlFilter(idPeriodo);
		contenidoListFallE2 = (List<SqlReporte420424SSalFallE2>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListFallE2;
	}
	
	@Override
	public List<SqlReporte420424SSalVenE2> consultarContenido04420SSalVenE2(Long idPeriodo) throws FinanMadridException {
		List<SqlReporte420424SSalVenE2> contenidoListVenE2 = new ArrayList<SqlReporte420424SSalVenE2>();
		SqlFilter sqlFilter = new Reporte04420424SaldoSalVenE2SqlFilter(idPeriodo);
		contenidoListVenE2 = (List<SqlReporte420424SSalVenE2>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoListVenE2;
	}
	
	
	@Override
	public List<SqlReporte420424SSalE2E1> consultarContenido04420SSalE2E1(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SSalE2E1> contenidoListSSalE2E1 = new ArrayList<SqlReporte420424SSalE2E1>();
			SqlFilter sqlFilter = new Reporte04420424SaldoSalE2E1SqlFilter(idPeriodo);
			contenidoListSSalE2E1 = (List<SqlReporte420424SSalE2E1>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSSalE2E1;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SSalE2E3> consultarContenido04420SSalE2E3(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SSalE2E3> contenidoListSSalE2E3 = new ArrayList<SqlReporte420424SSalE2E3>();
			SqlFilter sqlFilter = new Reporte04420424SaldoSalE2E3SqlFilter(idPeriodo);
			contenidoListSSalE2E3 = (List<SqlReporte420424SSalE2E3>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSSalE2E3;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	
	@Override
	public List<SqlReporte420424SfE2> consultarContenido04420SfE2(Long idPeriodo, Long etapa) throws FinanMadridException {
		log.debug("Consultando saldos de reporte R04 A-0420-A-0424...");
		try {
			
			List<SqlReporte420424SfE2> contenidoListSfE2 = new ArrayList<SqlReporte420424SfE2>();
			SqlFilter sqlFilter = new Reporte04420424SaldoFinE2SqlFilter(idPeriodo, etapa);
			contenidoListSfE2 = (List<SqlReporte420424SfE2>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoListSfE2;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0420-A-0424");
		}
	}	
	//424 ETAPA 2 FIN
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04442(java.lang.Long)
	 */
	@Override
	public List<SqlReporte442> ejecutarConsultaContenido04442(Long idPeriodo) throws FinanMadridException {
		log.debug("Generando reporte R04-442...");
		try {

			Reporte442SqlFilter filter = new Reporte442SqlFilter(idPeriodo);
			List<SqlReporte442> eprcList = (List<SqlReporte442>) filterService.findBySqlFilter(filter);
			VwFechaPeriodoConta fechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);			
			Long maxConsecutivo = (Long) findUniqueByProperty(UniqueOperation.max("consecutivoCnbv"), "fmatfTCatPropietario.idPropietario", Propietario.FINANMADRID.getId(), Operaciones.class);
			 
			for (SqlReporte442 registro : eprcList) {
				
				Operaciones operacion  = (Operaciones) findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ?", registro.getIdentCredito());
				if (operacion.getConsecutivoCnbv() == null && operacion.getIdentificadorCnbv() == null ) {
					operacion.setConsecutivoCnbv(++maxConsecutivo);
					String identificadorCnbv = "2068029" + fechaPeriodo.getPeriodo() + StringUtils.fill(operacion.getProspectoOperaciones().getRfc() , "_", 13, true); 				
					operacion.setIdentificadorCnbv(identificadorCnbv);
					registro.setIdentCreditoCnbv(identificadorCnbv+operacion.getConsecutivoCnbv());					
					fusionar(operacion);
				}
			} 

			return eprcList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al generar reporte R04-442 ");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04443(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlReporte443> consultarContenido04443(final Long idPeriodo, final Long idUsuario) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0443...");
		try {
			
			List<SqlReporte443> contenidoList = new ArrayList<SqlReporte443>();
			SqlFilter sqlFilter = new Reporte443SqlFilter(idPeriodo);
			contenidoList = (List<SqlReporte443>) filterService.findBySqlFilter(sqlFilter);						
			
			rpt443Manejador.guardarReporte(idPeriodo, contenidoList, idUsuario);
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0443");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04463(java.lang.Long)
	 */
	@Override
	public List<SqlReporte430> consultarContenido04463(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0430...");
		try {
			List<SqlReporte430> contenidoList = new ArrayList<SqlReporte430>();

			SqlFilter sqlFilter = new SqlReporte430SqlFilter(idPeriodo);
			contenidoList = (List<SqlReporte430>) filterService.findBySqlFilter(sqlFilter);
			
			for(SqlReporte430 sqlReporte : contenidoList){
				String numeroContrato = sqlReporte.getIdCreditoAsignadoSoc();
				Long idOper = Long.parseLong(numeroContrato.substring(numeroContrato.length()-5, numeroContrato.length()));
				Operaciones oper = (Operaciones) findById(idOper, Operaciones.class);
				VwProsVehiculoCotizacion prosCoti = (VwProsVehiculoCotizacion) findById(oper.getProspectoOperaciones().getIdProsOper(), VwProsVehiculoCotizacion.class);
				Cotizaciones cot = (Cotizaciones)findById(prosCoti.getCotizaciones().getIdCotizacion(), Cotizaciones.class);
				
				SqlSegurosDetalle segurosDetalle = segurosManejador.obtenerdetalleSeguros(idOper);
				Date vigenciaAuto = CATGenerico.obtenerVigenciaSeguro(cot.getPlazo().intValue(), segurosDetalle.getInicioPolizas(), segurosDetalle.getTipoPolizaAuto());
				BigDecimal seguroAuto =  CATGenerico.calcularMontoAnualSeguro(segurosDetalle.getMontoAuto(), segurosDetalle.getInicioPolizas(), vigenciaAuto);
				
				sqlReporte.setMontoPrimasAnuales(seguroAuto.doubleValue());
			}
			
			return contenidoList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0430");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04464(java.lang.Long)
	 */
	@Override
	public List<SqlReporte431> consultarContenido04464(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0431...");
		try {
			CatPeriodosContables cp = new CatPeriodosContables();
			cp = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
			int anio = 0;
			int mes = 0;
			int diaMes = 0;
			String mesanio = "";
			String cada = "";
			String cadm = "";
			String fechaFin = "";
			
			if(cp.getPeriodo() != null){
				mesanio = cp.getPeriodo();
				cadm = mesanio.substring(4, 6);
				cada = mesanio.substring(0, 4);
				mes = Integer.parseInt(cadm);
				anio = Integer.parseInt(cada);
				diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
				fechaFin = diaMes+"/"+cadm+"/"+cada;
			}
			
			List<SqlReporte431> contenidoList = new ArrayList<SqlReporte431>();			
			SqlFilter sqlFilter = new SqlReporte431SqlFilter(idPeriodo, fechaFin);
			contenidoList = (List<SqlReporte431>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0464");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04465(java.lang.Long)
	 */
	@Override
	public List<SqlReporte432> consultarContenido04465(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0432...");
		try {
			SqlFilter sqlFilter = new SqlReporte432SqlFilter(idPeriodo);
			List<SqlReporte432> contenidoList = (List<SqlReporte432>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0432");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04466(java.lang.Long)
	 */
	@Override
	public List<SqlReporte433> consultarContenido04466(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0433...");
		try {
			
			CatPeriodosContables cp = new CatPeriodosContables();
			cp = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
			int anio = 0;
			int mes = 0;
			int diaMes = 0;
			String mesanio = "";
			String cada = "";
			String cadm = "";
			String fechaFin = "";
			
			if(cp.getPeriodo() != null){
				mesanio = cp.getPeriodo();
				cadm = mesanio.substring(4, 6);
				cada = mesanio.substring(0, 4);
				mes = Integer.parseInt(cadm);
				anio = Integer.parseInt(cada);
				diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
				fechaFin = diaMes+"/"+cadm+"/"+cada;
			}			
			
			SqlFilter sqlFilter = new SqlReporte433SqlFilter(idPeriodo,fechaFin);
			List<SqlReporte433>  contenidoList = (List<SqlReporte433>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0466");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04467(java.lang.Long)
	 */
	@Override
	public List<SqlReporte434> consultarContenido04467(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0467...");
		try {

			CatPeriodosContables cp = new CatPeriodosContables();
			cp = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
			int anio = 0;
			int mes = 0;
			int diaMes = 0;
			String mesanio = "";
			String cada = "";
			String cadm = "";
			String fechaFin = "";
			
			if(cp.getPeriodo() != null){
				mesanio = cp.getPeriodo();
				cadm = mesanio.substring(4, 6);
				cada = mesanio.substring(0, 4);
				mes = Integer.parseInt(cadm);
				anio = Integer.parseInt(cada);
				diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
				fechaFin = diaMes+"/"+cadm+"/"+cada;
			}				
			
		List<SqlReporte434> contenidoList = new ArrayList<SqlReporte434>();			
		SqlFilter sqlFilter = new SqlReporte434SqlFilter(idPeriodo, fechaFin);

		contenidoList = (List<SqlReporte434>) filterService.findBySqlFilter(sqlFilter);
		
		return contenidoList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0467");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04468(java.lang.Long)
	 */
	@Override
	public List<SqlReporte04630468> consultarContenido04468(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0468...");
		try {
			List<SqlReporte04630468> contenidoList = new ArrayList<SqlReporte04630468>();

			SqlFilter sqlFilter = new SqlReporte0468SqlFilter(idPeriodo);
			
			contenidoList = (List<SqlReporte04630468>) filterService.findBySqlFilter(sqlFilter);
			
			for(SqlReporte04630468 sqlReporte : contenidoList){
				String numeroContrato = sqlReporte.getIdCreditoAsignadoSoc();
				Long idOper = Long.parseLong(numeroContrato.substring(numeroContrato.length()-5, numeroContrato.length()));
				Operaciones oper = (Operaciones) findById(idOper, Operaciones.class);
				VwProsVehiculoCotizacion prosCoti = (VwProsVehiculoCotizacion) findById(oper.getProspectoOperaciones().getIdProsOper(), VwProsVehiculoCotizacion.class);
				Cotizaciones cot = (Cotizaciones)findById(prosCoti.getCotizaciones().getIdCotizacion(), Cotizaciones.class);
				
				SqlSegurosDetalle segurosDetalle = segurosManejador.obtenerdetalleSeguros(idOper);
				Date vigenciaAuto = CATGenerico.obtenerVigenciaSeguro(cot.getPlazo().intValue(), segurosDetalle.getInicioPolizas(), segurosDetalle.getTipoPolizaAuto());
				BigDecimal seguroAuto =  CATGenerico.calcularMontoAnualSeguro(segurosDetalle.getMontoAuto(), segurosDetalle.getInicioPolizas(), vigenciaAuto);
				
				sqlReporte.setMontoPrimasAnuales(seguroAuto.doubleValue());
			}
			
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0468");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04469(java.lang.Long)
	 */
	@Override
	public List<SqlReporte04640469> consultarContenido04469(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 C-0469...");
		try {
			CatPeriodosContables cp = new CatPeriodosContables();
			cp = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
			int anio = 0;
			int mes = 0;
			int diaMes = 0;
			String mesanio = "";
			String cada = "";
			String cadm = "";
			String fechaFin = "";
			
			if(cp.getPeriodo() != null){
				mesanio = cp.getPeriodo();
				cadm = mesanio.substring(4, 6);
				cada = mesanio.substring(0, 4);
				mes = Integer.parseInt(cadm);
				anio = Integer.parseInt(cada);
				diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
				fechaFin = diaMes+"/"+cadm+"/"+cada;
			}
			
			Long reporte = SiafaConstantes.REPORTE04069;
			List<SqlReporte04640469> contenidoList = new ArrayList<SqlReporte04640469>();			
			SqlFilter sqlFilter = new SqlReporte04640469SqlFilter(idPeriodo, reporte, fechaFin);

			contenidoList = (List<SqlReporte04640469>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 C-0469");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04470(java.lang.Long)
	 */
	@Override
	public List<SqlReporte437> consultarContenido04470(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 C-0437...");
		try {
			SqlFilter sqlFilter = new SqlReporte437SqlFilter(idPeriodo);
			List<SqlReporte437> contenidoList = (List<SqlReporte437>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 C-0437");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04471(java.lang.Long)
	 */
	@Override
	public List<SqlReporte438> consultarContenido04471(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0438...");
		try {
			SqlFilter sqlFilter = new SqlReporte438SqlFilter(idPeriodo);
			List<SqlReporte438>  contenidoList = (List<SqlReporte438>) filterService.findBySqlFilter(sqlFilter);
			return contenidoList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0471");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService#consultarContenido04472(java.lang.Long)
	 */
	@Override
	public List<SqlReporte440> consultarContenido04473(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando contenido de reporte R04 A-0440...");
		try {
			List<SqlReporte440> contenidoList = new ArrayList<SqlReporte440>();			
			SqlFilter sqlFilter = new SqlReporte440SqlFilter(idPeriodo);

			contenidoList = (List<SqlReporte440>) filterService.findBySqlFilter(sqlFilter);
			
			return contenidoList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al consultar contenido de reporte R04 A-0440");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setRpt443Manejador(Rpt443Service rpt443Manejador) {
		this.rpt443Manejador = rpt443Manejador;
	}

	@Override
	public List<SqlReporte04670472> consultarContenido04472(Long idPeriodo) throws FinanMadridException {
		// TODO Auto-generated method stub
		return null;
	}
	
}
