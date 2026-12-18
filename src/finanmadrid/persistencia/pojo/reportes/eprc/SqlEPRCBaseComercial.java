package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCBaseComercial implements Serializable, ObjetoLoteable {
	
	
	private Long idOper;
	private Long idPersona;
	private Long tp;
	private String NOMBRE_CLIENTE;
	private String NUMERO_CLIENTE;
	private Long   NUM_CREDITOS;
	private Double VALOR_BIEN;
	private Long   PLAZO;
	private Double CAPITAL;
	private Double INTERES;
	private Double CARTERA_TOTAL;
	private Double BK12_CLEAN;
	private Double BK12_NUM_CRED;
	private Double BK12_NUM_TC_ACT;
	private Double NBK12_NUM_CRED;
	private Double BK12_NUM_EXP_PAIDONTIME;
	private Double BK12_PCT_PROMT;
	private Double NBK12_PCT_PROMT;
	private Double BK12_PCT_SAT;
	private Double NBK12_PCT_SAT;
	private Double BK24_PCT_60PLUS;
	private Double NBK24_PCT_60PLUS;
	private Double NBK12_COMM_PCT_PLUS;
	private Double BK12_PCT_90PLUS;
	private Double BK12_DPD_PROM;
	private Double BK12_IND_QCRA;
	private Double BK12_MAX_CREDIT_AMT;
	private Long   MONTHS_ON_FILE_BANKING;
	private Long MONTHS_SINCE_LAST_OPEN_BANKING;
	private Double BK_IND_PMOR;
	private Double BK24_IND_EXP;
	private Double BK_12_INST;
	private Double BK_DEUDA_TOT;
	private Double BK_DEUDA_CP;
	private Double NBK_DEUDA_TOT;
	private Double NBK_DEUDA_CP;
	private Double DEUDA_TOT;
	private Double DEUDA_TOT_CP;
	private Date   FECHA_EDO_FINAN;
	private Long   AUDITADOS;
	private Double VENTAS_ANUALES;
	private Double UTILIDAD_OPERATIVA;
	private Double GASTOS_FINANCIEROS;
	private Double UTILIDAD_NETA;
	private Double ACTIVO_TOTAL;
	private Double ACTIVO_CIRCULANTE;
	private Double PASIVO_TOTAL;
	private Double PASIVO_CIRCULANTE;
	private Double CAPITAL_CONTABLE;
	private Long   SCIAN;
	private Double CTAS_Y_DOCS_POR_COBRAR;
	private Double EFECTIVO;
	private Double GASTOS_POR_INTERESES;
	private Double INVERSIONES_A_CORTO;
	private Double PROPIEDAD_PLANTA_EQUIPO;
	private Double PROVEEDORES;
	private Double PRESTAMOS_A_CORTO;
	private Double COSTO_DE_VENTAS;
	private Double UTILIDAD_BRUTA;
	
	private Long AGENCIAS_CALIF;
	private Long ESTAB_ECONOMICA;	
	private Long CARACT_COMPETEN;
	private Long CONCENTR_CLIENTES;
	private Long CONCENTR_PROVEEDOR;
	private Long INDEPEND_CONSEJO_ADMN;
	private Long ESTRUCTURA_ORGA;
	private Long COMP_ACCIONARIA;	
	private Long FINANCIEROS_AUDITADOS;
	
	private Double udi; 
	
	private Long recibosImpagados;

	private Long   etapa;
	private Double tasaInteres;
	private String fechaVencimiento;
	
	private String fechaVtoActual;
	private String fechaVtoPago;
	private Integer diasAtraso;	
	
	public SqlEPRCBaseComercial() {
	}
	
	public SqlEPRCBaseComercial(Long idOper, Long idPersona, Long tp,
			String nOMBRE_CLIENTE, String nUMERO_CLIENTE, Long nUM_CREDITOS,
			Double vALOR_BIEN, Long pLAZO, Double cAPITAL, Double iNTERES,
			Double cARTERA_TOTAL, Double bK12_CLEAN, Double bK12_NUM_CRED,
			Double bK12_NUM_TC_ACT, Double nBK12_NUM_CRED,
			Double bK12_NUM_EXP_PAIDONTIME, Double bK12_PCT_PROMT,
			Double nBK12_PCT_PROMT, Double bK12_PCT_SAT, Double nBK12_PCT_SAT,
			Double bK24_PCT_60PLUS, Double nBK24_PCT_60PLUS,
			Double nBK12_COMM_PCT_PLUS, Double bK12_PCT_90PLUS,
			Double bK12_DPD_PROM, Double bK12_IND_QCRA,
			Double bK12_MAX_CREDIT_AMT, Long mONTHS_ON_FILE_BANKING,
			Long mONTHS_SINCE_LAST_OPEN_BANKING, Double bK_IND_PMOR,
			Double bK24_IND_EXP, Double bK_12_INST, Double bK_DEUDA_TOT,
			Double bK_DEUDA_CP, Double nBK_DEUDA_TOT, Double nBK_DEUDA_CP,
			Double dEUDA_TOT, Double dEUDA_TOT_CP, Date fECHA_EDO_FINAN,
			Long aUDITADOS, Double vENTAS_ANUALES, Double uTILIDAD_OPERATIVA,
			Double gASTOS_FINANCIEROS, Double uTILIDAD_NETA,
			Double aCTIVO_TOTAL, Double aCTIVO_CIRCULANTE, Double pASIVO_TOTAL,
			Double pASIVO_CIRCULANTE, Double cAPITAL_CONTABLE,
			Long aGENCIAS_CALIF, Long eSTAB_ECONOMICA, Long cARACT_COMPETEN,
			Long cONCENTR_CLIENTES, Long cONCENTR_PROVEEDOR,
			Long iNDEPEND_CONSEJO_ADMN, Long eSTRUCTURA_ORGA,
			Long cOMP_ACCIONARIA, Long fINANCIEROS_AUDITADOS,
			Long sCIAN, Double cTAS_Y_DOCS_POR_COBRAR, Double eFECTIVO,
			Double gASTOS_POR_INTERESES, Double iNVERSIONES_A_CORTO, Double pROPIEDAD_PLANTA_EQUIPO,
			Double pROVEEDORES, Double pRESTAMOS_A_CORTO, Double cOSTO_DE_VENTAS, Double uTILIDAD_BRUTA,
			Double udi, Long recibosImpagados, Long etapa, Double tasaInteres, String fechaVencimiento,
			String fechaVtoActual, String fechaVtoPago,	Integer diasAtraso) {
		super();
		this.idOper = idOper;
		this.idPersona = idPersona;
		this.tp = tp;
		NOMBRE_CLIENTE = nOMBRE_CLIENTE;
		NUMERO_CLIENTE = nUMERO_CLIENTE;
		NUM_CREDITOS = nUM_CREDITOS;
		VALOR_BIEN = vALOR_BIEN;
		PLAZO = pLAZO;
		CAPITAL = cAPITAL;
		INTERES = iNTERES;
		CARTERA_TOTAL = cARTERA_TOTAL;
		BK12_CLEAN = bK12_CLEAN;
		BK12_NUM_CRED = bK12_NUM_CRED;
		BK12_NUM_TC_ACT = bK12_NUM_TC_ACT;
		NBK12_NUM_CRED = nBK12_NUM_CRED;
		BK12_NUM_EXP_PAIDONTIME = bK12_NUM_EXP_PAIDONTIME;
		BK12_PCT_PROMT = bK12_PCT_PROMT;
		NBK12_PCT_PROMT = nBK12_PCT_PROMT;
		BK12_PCT_SAT = bK12_PCT_SAT;
		NBK12_PCT_SAT = nBK12_PCT_SAT;
		BK24_PCT_60PLUS = bK24_PCT_60PLUS;
		NBK24_PCT_60PLUS = nBK24_PCT_60PLUS;
		NBK12_COMM_PCT_PLUS = nBK12_COMM_PCT_PLUS;
		BK12_PCT_90PLUS = bK12_PCT_90PLUS;
		BK12_DPD_PROM = bK12_DPD_PROM;
		BK12_IND_QCRA = bK12_IND_QCRA;
		BK12_MAX_CREDIT_AMT = bK12_MAX_CREDIT_AMT;
		MONTHS_ON_FILE_BANKING = mONTHS_ON_FILE_BANKING;
		MONTHS_SINCE_LAST_OPEN_BANKING = mONTHS_SINCE_LAST_OPEN_BANKING;
		BK_IND_PMOR = bK_IND_PMOR;
		BK24_IND_EXP = bK24_IND_EXP;
		BK_12_INST = bK_12_INST;
		BK_DEUDA_TOT = bK_DEUDA_TOT;
		BK_DEUDA_CP = bK_DEUDA_CP;
		NBK_DEUDA_TOT = nBK_DEUDA_TOT;
		NBK_DEUDA_CP = nBK_DEUDA_CP;
		DEUDA_TOT = dEUDA_TOT;
		DEUDA_TOT_CP = dEUDA_TOT_CP;
		FECHA_EDO_FINAN = fECHA_EDO_FINAN;
		AUDITADOS = aUDITADOS;
		VENTAS_ANUALES = vENTAS_ANUALES;
		UTILIDAD_OPERATIVA = uTILIDAD_OPERATIVA;
		GASTOS_FINANCIEROS = gASTOS_FINANCIEROS;
		UTILIDAD_NETA = uTILIDAD_NETA;
		ACTIVO_TOTAL = aCTIVO_TOTAL;
		ACTIVO_CIRCULANTE = aCTIVO_CIRCULANTE;
		PASIVO_TOTAL = pASIVO_TOTAL;
		PASIVO_CIRCULANTE = pASIVO_CIRCULANTE;
		CAPITAL_CONTABLE = cAPITAL_CONTABLE;
		AGENCIAS_CALIF = aGENCIAS_CALIF;
		ESTAB_ECONOMICA = eSTAB_ECONOMICA;
		CARACT_COMPETEN = cARACT_COMPETEN;
		CONCENTR_CLIENTES = cONCENTR_CLIENTES;
		CONCENTR_PROVEEDOR = cONCENTR_PROVEEDOR;
		INDEPEND_CONSEJO_ADMN = iNDEPEND_CONSEJO_ADMN;
		ESTRUCTURA_ORGA = eSTRUCTURA_ORGA;
		COMP_ACCIONARIA = cOMP_ACCIONARIA;
		FINANCIEROS_AUDITADOS = fINANCIEROS_AUDITADOS;
		SCIAN = sCIAN;
		CTAS_Y_DOCS_POR_COBRAR = cTAS_Y_DOCS_POR_COBRAR;
		EFECTIVO = eFECTIVO;
		GASTOS_POR_INTERESES = gASTOS_POR_INTERESES;
		INVERSIONES_A_CORTO = iNVERSIONES_A_CORTO;
		PROPIEDAD_PLANTA_EQUIPO = pROPIEDAD_PLANTA_EQUIPO;
		PROVEEDORES = pROVEEDORES;
		PRESTAMOS_A_CORTO = pRESTAMOS_A_CORTO;
		COSTO_DE_VENTAS = cOSTO_DE_VENTAS;
		UTILIDAD_BRUTA = uTILIDAD_BRUTA;
		this.udi = udi;
		this.recibosImpagados = recibosImpagados;
		this.etapa = etapa;
		this.tasaInteres = tasaInteres;
		this.fechaVencimiento = fechaVencimiento;
		this.fechaVtoActual = fechaVtoActual;
		this.fechaVtoPago = fechaVtoPago;
		this.diasAtraso = diasAtraso;
	}





	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="id_persona")
	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	@Column(name="tp")
	public Long getTp() {
		return tp;
	}

	public void setTp(Long tp) {
		this.tp = tp;
	}

	@Column(name="NOMBRE_CLIENTE")
	public String getNOMBRE_CLIENTE() {
		return NOMBRE_CLIENTE;
	}

	public void setNOMBRE_CLIENTE(String nOMBRE_CLIENTE) {
		NOMBRE_CLIENTE = nOMBRE_CLIENTE;
	}

	@Column(name="NUMERO_CLIENTE")
	public String getNUMERO_CLIENTE() {
		return NUMERO_CLIENTE;
	}

	public void setNUMERO_CLIENTE(String nUMERO_CLIENTE) {
		NUMERO_CLIENTE = nUMERO_CLIENTE;
	}

	@Column(name="NUM_CREDITOS")		
	public Long getNUM_CREDITOS() {
		return NUM_CREDITOS;
	}

	public void setNUM_CREDITOS(Long nUM_CREDITOS) {
		NUM_CREDITOS = nUM_CREDITOS;
	}

	@Column(name="VALOR_BIEN")
	public Double getVALOR_BIEN() {
		return VALOR_BIEN;
	}

	public void setVALOR_BIEN(Double vALOR_BIEN) {
		VALOR_BIEN = vALOR_BIEN;
	}

	@Column(name="PLAZO")
	public Long getPLAZO() {
		return PLAZO;
	}

	public void setPLAZO(Long pLAZO) {
		PLAZO = pLAZO;
	}

	@Column(name="CAPITAL")
	public Double getCAPITAL() {
		return CAPITAL;
	}

	public void setCAPITAL(Double cAPITAL) {
		CAPITAL = cAPITAL;
	}

	@Column(name="INTERES")
	public Double getINTERES() {
		return INTERES;
	}

	public void setINTERES(Double iNTERES) {
		INTERES = iNTERES;
	}

	@Column(name="CARTERA_TOTAL")
	public Double getCARTERA_TOTAL() {
		return CARTERA_TOTAL;
	}

	public void setCARTERA_TOTAL(Double cARTERA_TOTAL) {
		CARTERA_TOTAL = cARTERA_TOTAL;
	}

	@Column(name="BK12_CLEAN")
	public Double getBK12_CLEAN() {
		return BK12_CLEAN;
	}

	public void setBK12_CLEAN(Double bK12_CLEAN) {
		BK12_CLEAN = bK12_CLEAN;
	}

	@Column(name="BK12_NUM_CRED")
	public Double getBK12_NUM_CRED() {
		return BK12_NUM_CRED;
	}

	public void setBK12_NUM_CRED(Double bK12_NUM_CRED) {
		BK12_NUM_CRED = bK12_NUM_CRED;
	}

	@Column(name="BK12_NUM_TC_ACT")
	public Double getBK12_NUM_TC_ACT() {
		return BK12_NUM_TC_ACT;
	}

	public void setBK12_NUM_TC_ACT(Double bK12_NUM_TC_ACT) {
		BK12_NUM_TC_ACT = bK12_NUM_TC_ACT;
	}

	@Column(name="NBK12_NUM_CRED")
	public Double getNBK12_NUM_CRED() {
		return NBK12_NUM_CRED;
	}

	public void setNBK12_NUM_CRED(Double nBK12_NUM_CRED) {
		NBK12_NUM_CRED = nBK12_NUM_CRED;
	}

	@Column(name="BK12_NUM_EXP_PAIDONTIME")
	public Double getBK12_NUM_EXP_PAIDONTIME() {
		return BK12_NUM_EXP_PAIDONTIME;
	}

	public void setBK12_NUM_EXP_PAIDONTIME(Double bK12_NUM_EXP_PAIDONTIME) {
		BK12_NUM_EXP_PAIDONTIME = bK12_NUM_EXP_PAIDONTIME;
	}

	@Column(name="BK12_PCT_PROMT")
	public Double getBK12_PCT_PROMT() {
		return BK12_PCT_PROMT;
	}

	public void setBK12_PCT_PROMT(Double bK12_PCT_PROMT) {
		BK12_PCT_PROMT = bK12_PCT_PROMT;
	}

	@Column(name="NBK12_PCT_PROMT")
	public Double getNBK12_PCT_PROMT() {
		return NBK12_PCT_PROMT;
	}

	public void setNBK12_PCT_PROMT(Double nBK12_PCT_PROMT) {
		NBK12_PCT_PROMT = nBK12_PCT_PROMT;
	}

	@Column(name="BK12_PCT_SAT")
	public Double getBK12_PCT_SAT() {
		return BK12_PCT_SAT;
	}

	public void setBK12_PCT_SAT(Double bK12_PCT_SAT) {
		BK12_PCT_SAT = bK12_PCT_SAT;
	}

	@Column(name="NBK12_PCT_SAT")
	public Double getNBK12_PCT_SAT() {
		return NBK12_PCT_SAT;
	}

	public void setNBK12_PCT_SAT(Double nBK12_PCT_SAT) {
		NBK12_PCT_SAT = nBK12_PCT_SAT;
	}

	@Column(name="BK24_PCT_60PLUS")
	public Double getBK24_PCT_60PLUS() {
		return BK24_PCT_60PLUS;
	}

	public void setBK24_PCT_60PLUS(Double bK24_PCT_60PLUS) {
		BK24_PCT_60PLUS = bK24_PCT_60PLUS;
	}

	@Column(name="NBK24_PCT_60PLUS")
	public Double getNBK24_PCT_60PLUS() {
		return NBK24_PCT_60PLUS;
	}

	public void setNBK24_PCT_60PLUS(Double nBK24_PCT_60PLUS) {
		NBK24_PCT_60PLUS = nBK24_PCT_60PLUS;
	}

	@Column(name="NBK12_COMM_PCT_PLUS")
	public Double getNBK12_COMM_PCT_PLUS() {
		return NBK12_COMM_PCT_PLUS;
	}

	public void setNBK12_COMM_PCT_PLUS(Double nBK12_COMM_PCT_PLUS) {
		NBK12_COMM_PCT_PLUS = nBK12_COMM_PCT_PLUS;
	}

	@Column(name="BK12_PCT_90PLUS")
	public Double getBK12_PCT_90PLUS() {
		return BK12_PCT_90PLUS;
	}

	public void setBK12_PCT_90PLUS(Double bK12_PCT_90PLUS) {
		BK12_PCT_90PLUS = bK12_PCT_90PLUS;
	}

	@Column(name="BK12_DPD_PROM")
	public Double getBK12_DPD_PROM() {
		return BK12_DPD_PROM;
	}

	public void setBK12_DPD_PROM(Double bK12_DPD_PROM) {
		BK12_DPD_PROM = bK12_DPD_PROM;
	}

	@Column(name="BK12_IND_QCRA")
	public Double getBK12_IND_QCRA() {
		return BK12_IND_QCRA;
	}

	public void setBK12_IND_QCRA(Double bK12_IND_QCRA) {
		BK12_IND_QCRA = bK12_IND_QCRA;
	}

	@Column(name="BK12_MAX_CREDIT_AMT")
	public Double getBK12_MAX_CREDIT_AMT() {
		return BK12_MAX_CREDIT_AMT;
	}

	public void setBK12_MAX_CREDIT_AMT(Double bK12_MAX_CREDIT_AMT) {
		BK12_MAX_CREDIT_AMT = bK12_MAX_CREDIT_AMT;
	}

	@Column(name="MONTHS_ON_FILE_BANKING")
	public Long getMONTHS_ON_FILE_BANKING() {
		return MONTHS_ON_FILE_BANKING;
	}

	public void setMONTHS_ON_FILE_BANKING(Long mONTHS_ON_FILE_BANKING) {
		MONTHS_ON_FILE_BANKING = mONTHS_ON_FILE_BANKING;
	}

	@Column(name="MONTHS_SINCE_LAST_OPEN_BANKING")
	public Long getMONTHS_SINCE_LAST_OPEN_BANKING() {
		return MONTHS_SINCE_LAST_OPEN_BANKING;
	}

	public void setMONTHS_SINCE_LAST_OPEN_BANKING(Long mONTHS_SINCE_LAST_OPEN_BANKING) {
		MONTHS_SINCE_LAST_OPEN_BANKING = mONTHS_SINCE_LAST_OPEN_BANKING;
	}

	@Column(name="BK_IND_PMOR")
	public Double getBK_IND_PMOR() {
		return BK_IND_PMOR;
	}

	public void setBK_IND_PMOR(Double bK_IND_PMOR) {
		BK_IND_PMOR = bK_IND_PMOR;
	}

	@Column(name="BK24_IND_EXP")
	public Double getBK24_IND_EXP() {
		return BK24_IND_EXP;
	}

	public void setBK24_IND_EXP(Double bK24_IND_EXP) {
		BK24_IND_EXP = bK24_IND_EXP;
	}

	@Column(name="BK_12_INST")
	public Double getBK_12_INST() {
		return BK_12_INST;
	}

	public void setBK_12_INST(Double bK_12_INST) {
		BK_12_INST = bK_12_INST;
	}

	@Column(name="BK_DEUDA_TOT")
	public Double getBK_DEUDA_TOT() {
		return BK_DEUDA_TOT;
	}

	public void setBK_DEUDA_TOT(Double bK_DEUDA_TOT) {
		BK_DEUDA_TOT = bK_DEUDA_TOT;
	}

	@Column(name="BK_DEUDA_CP")
	public Double getBK_DEUDA_CP() {
		return BK_DEUDA_CP;
	}

	public void setBK_DEUDA_CP(Double bK_DEUDA_CP) {
		BK_DEUDA_CP = bK_DEUDA_CP;
	}

	@Column(name="NBK_DEUDA_TOT")
	public Double getNBK_DEUDA_TOT() {
		return NBK_DEUDA_TOT;
	}

	public void setNBK_DEUDA_TOT(Double nBK_DEUDA_TOT) {
		NBK_DEUDA_TOT = nBK_DEUDA_TOT;
	}
	@Column(name="NBK_DEUDA_CP")
	public Double getNBK_DEUDA_CP() {
		return NBK_DEUDA_CP;
	}

	public void setNBK_DEUDA_CP(Double nBK_DEUDA_CP) {
		NBK_DEUDA_CP = nBK_DEUDA_CP;
	}
	@Column(name="DEUDA_TOT")
	public Double getDEUDA_TOT() {
		return DEUDA_TOT;
	}

	public void setDEUDA_TOT(Double dEUDA_TOT) {
		DEUDA_TOT = dEUDA_TOT;
	}
	@Column(name="DEUDA_TOT_CP")
	public Double getDEUDA_TOT_CP() {
		return DEUDA_TOT_CP;
	}

	public void setDEUDA_TOT_CP(Double dEUDA_TOT_CP) {
		DEUDA_TOT_CP = dEUDA_TOT_CP;
	}
	@Column(name="FECHA_EDO_FINAN")
	public Date getFECHA_EDO_FINAN() {
		return FECHA_EDO_FINAN;
	}

	public void setFECHA_EDO_FINAN(Date fECHA_EDO_FINAN) {
		FECHA_EDO_FINAN = fECHA_EDO_FINAN;
	}
	@Column(name="AUDITADOS")
	public Long getAUDITADOS() {
		return AUDITADOS;
	}

	public void setAUDITADOS(Long aUDITADOS) {
		AUDITADOS = aUDITADOS;
	}
	@Column(name="VENTAS_ANUALES")
	public Double getVENTAS_ANUALES() {
		return VENTAS_ANUALES;
	}

	public void setVENTAS_ANUALES(Double vENTAS_ANUALES) {
		VENTAS_ANUALES = vENTAS_ANUALES;
	}
	@Column(name="UTILIDAD_OPERATIVA")
	public Double getUTILIDAD_OPERATIVA() {
		return UTILIDAD_OPERATIVA;
	}

	public void setUTILIDAD_OPERATIVA(Double uTILIDAD_OPERATIVA) {
		UTILIDAD_OPERATIVA = uTILIDAD_OPERATIVA;
	}
	@Column(name="GASTOS_FINANCIEROS")
	public Double getGASTOS_FINANCIEROS() {
		return GASTOS_FINANCIEROS;
	}

	public void setGASTOS_FINANCIEROS(Double gASTOS_FINANCIEROS) {
		GASTOS_FINANCIEROS = gASTOS_FINANCIEROS;
	}
	@Column(name="UTILIDAD_NETA")
	public Double getUTILIDAD_NETA() {
		return UTILIDAD_NETA;
	}

	public void setUTILIDAD_NETA(Double uTILIDAD_NETA) {
		UTILIDAD_NETA = uTILIDAD_NETA;
	}
	@Column(name="ACTIVO_TOTAL")
	public Double getACTIVO_TOTAL() {
		return ACTIVO_TOTAL;
	}

	public void setACTIVO_TOTAL(Double aCTIVO_TOTAL) {
		ACTIVO_TOTAL = aCTIVO_TOTAL;
	}
	@Column(name="ACTIVO_CIRCULANTE")
	public Double getACTIVO_CIRCULANTE() {
		return ACTIVO_CIRCULANTE;
	}

	public void setACTIVO_CIRCULANTE(Double aCTIVO_CIRCULANTE) {
		ACTIVO_CIRCULANTE = aCTIVO_CIRCULANTE;
	}
	@Column(name="PASIVO_TOTAL")
	public Double getPASIVO_TOTAL() {
		return PASIVO_TOTAL;
	}

	public void setPASIVO_TOTAL(Double pASIVO_TOTAL) {
		PASIVO_TOTAL = pASIVO_TOTAL;
	}
	@Column(name="PASIVO_CIRCULANTE")
	public Double getPASIVO_CIRCULANTE() {
		return PASIVO_CIRCULANTE;
	}

	public void setPASIVO_CIRCULANTE(Double pASIVO_CIRCULANTE) {
		PASIVO_CIRCULANTE = pASIVO_CIRCULANTE;
	}
	@Column(name="CAPITAL_CONTABLE")
	public Double getCAPITAL_CONTABLE() {
		return CAPITAL_CONTABLE;
	}

	public void setCAPITAL_CONTABLE(Double cAPITAL_CONTABLE) {
		CAPITAL_CONTABLE = cAPITAL_CONTABLE;
	}
	@Column(name="ESTAB_ECONOMICA")
	public Long getESTAB_ECONOMICA() {
		return ESTAB_ECONOMICA;
	}

	public void setESTAB_ECONOMICA(Long eSTAB_ECONOMICA) {
		ESTAB_ECONOMICA = eSTAB_ECONOMICA;
	}
	@Column(name="AGENCIAS_CALIF")
	public Long getAGENCIAS_CALIF() {
		return AGENCIAS_CALIF;
	}

	public void setAGENCIAS_CALIF(Long aGENCIAS_CALIF) {
		AGENCIAS_CALIF = aGENCIAS_CALIF;
	}
	@Column(name="CARACT_COMPETEN")
	public Long getCARACT_COMPETEN() {
		return CARACT_COMPETEN;
	}

	public void setCARACT_COMPETEN(Long cARACT_COMPETEN) {
		CARACT_COMPETEN = cARACT_COMPETEN;
	}
	@Column(name="CONCENTR_CLIENTES")
	public Long getCONCENTR_CLIENTES() {
		return CONCENTR_CLIENTES;
	}

	public void setCONCENTR_CLIENTES(Long cONCENTR_CLIENTES) {
		CONCENTR_CLIENTES = cONCENTR_CLIENTES;
	}
	@Column(name="CONCENTR_PROVEEDOR")
	public Long getCONCENTR_PROVEEDOR() {
		return CONCENTR_PROVEEDOR;
	}

	public void setCONCENTR_PROVEEDOR(Long cONCENTR_PROVEEDOR) {
		CONCENTR_PROVEEDOR = cONCENTR_PROVEEDOR;
	}
	@Column(name="INDEPEND_CONSEJO_ADMN")
	public Long getINDEPEND_CONSEJO_ADMN() {
		return INDEPEND_CONSEJO_ADMN;
	}

	public void setINDEPEND_CONSEJO_ADMN(Long iNDEPEND_CONSEJO_ADMN) {
		INDEPEND_CONSEJO_ADMN = iNDEPEND_CONSEJO_ADMN;
	}
	@Column(name="ESTRUCTURA_ORGA")
	public Long getESTRUCTURA_ORGA() {
		return ESTRUCTURA_ORGA;
	}

	public void setESTRUCTURA_ORGA(Long eSTRUCTURA_ORGA) {
		ESTRUCTURA_ORGA = eSTRUCTURA_ORGA;
	}
	@Column(name="COMP_ACCIONARIA")
	public Long getCOMP_ACCIONARIA() {
		return COMP_ACCIONARIA;
	}

	public void setCOMP_ACCIONARIA(Long cOMP_ACCIONARIA) {
		COMP_ACCIONARIA = cOMP_ACCIONARIA;
	}
	
	@Column(name="SCIAN")
	public Long getSCIAN() {
		return SCIAN;
	}

	public void setSCIAN(Long sCIAN) {
		SCIAN = sCIAN;
	}

	@Column(name="CTAS_Y_DOCS_POR_COBRAR")
	public Double getCTAS_Y_DOCS_POR_COBRAR() {
		return CTAS_Y_DOCS_POR_COBRAR;
	}

	public void setCTAS_Y_DOCS_POR_COBRAR(Double cTASYDOCSPORCOBRAR) {
		CTAS_Y_DOCS_POR_COBRAR = cTASYDOCSPORCOBRAR;
	}

	@Column(name="EFECTIVO")
	public Double getEFECTIVO() {
		return EFECTIVO;
	}

	public void setEFECTIVO(Double eFECTIVO) {
		EFECTIVO = eFECTIVO;
	}

	@Column(name="GASTOS_POR_INTERESES")
	public Double getGASTOS_POR_INTERESES() {
		return GASTOS_POR_INTERESES;
	}

	public void setGASTOS_POR_INTERESES(Double gASTOSPORINTERESES) {
		GASTOS_POR_INTERESES = gASTOSPORINTERESES;
	}

	@Column(name="INVERSIONES_A_CORTO")
	public Double getINVERSIONES_A_CORTO() {
		return INVERSIONES_A_CORTO;
	}

	public void setINVERSIONES_A_CORTO(Double iNVERSIONESACORTO) {
		INVERSIONES_A_CORTO = iNVERSIONESACORTO;
	}

	@Column(name="PROPIEDAD_PLANTA_EQUIPO")
	public Double getPROPIEDAD_PLANTA_EQUIPO() {
		return PROPIEDAD_PLANTA_EQUIPO;
	}

	public void setPROPIEDAD_PLANTA_EQUIPO(Double pROPIEDADPLANTAEQUIPO) {
		PROPIEDAD_PLANTA_EQUIPO = pROPIEDADPLANTAEQUIPO;
	}

	@Column(name="PROVEEDORES")
	public Double getPROVEEDORES() {
		return PROVEEDORES;
	}

	public void setPROVEEDORES(Double pROVEEDORES) {
		PROVEEDORES = pROVEEDORES;
	}

	@Column(name="PRESTAMOS_A_CORTO")
	public Double getPRESTAMOS_A_CORTO() {
		return PRESTAMOS_A_CORTO;
	}

	public void setPRESTAMOS_A_CORTO(Double pRESTAMOSACORTO) {
		PRESTAMOS_A_CORTO = pRESTAMOSACORTO;
	}

	@Column(name="COSTO_DE_VENTAS")
	public Double getCOSTO_DE_VENTAS() {
		return COSTO_DE_VENTAS;
	}

	public void setCOSTO_DE_VENTAS(Double cOSTODEVENTAS) {
		COSTO_DE_VENTAS = cOSTODEVENTAS;
	}

	@Column(name="UTILIDAD_BRUTA")
	public Double getUTILIDAD_BRUTA() {
		return UTILIDAD_BRUTA;
	}

	public void setUTILIDAD_BRUTA(Double uTILIDADBRUTA) {
		UTILIDAD_BRUTA = uTILIDADBRUTA;
	}

	@Column(name="FINANCIEROS_AUDITADOS")
	public Long getFINANCIEROS_AUDITADOS() {
		return FINANCIEROS_AUDITADOS;
	}

	public void setFINANCIEROS_AUDITADOS(Long fINANCIEROSAUDITADOS) {
		FINANCIEROS_AUDITADOS = fINANCIEROSAUDITADOS;
	}

	@Column(name="UDI")
	public Double getUdi() {
		return udi;
	}

	public void setUdi(Double udi) {
		this.udi = udi;
	}


	@Column(name="recibos_impagados")
	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	@Column(name="etapa")
	public Long getEtapa() {
		return etapa;
	}

	public void setEtapa(Long etapa) {
		this.etapa = etapa;
	}	
	
	@Column(name="tasa_interes")
	public Double getTasaInteres() {
		return tasaInteres;
	}

	@Column(name="fecha_fin")
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}	
	
	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}
	
	@Column(name="fecha_fin_actual")
	public String getFechaVtoActual() {
		return fechaVtoActual;
	}

	public void setFechaVtoActual(String fechaVtoActual) {
		this.fechaVtoActual = fechaVtoActual;
	}

	@Column(name="ria")
	public String getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(String fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	@Column(name="dias_atraso")
	public Integer getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}	
	
	@Override
	public String identificador() {
		return this.idOper+"";
	}


}
