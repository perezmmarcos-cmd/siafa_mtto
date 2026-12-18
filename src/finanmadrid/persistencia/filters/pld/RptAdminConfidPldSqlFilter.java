package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptAdminConfid;

public class RptAdminConfidPldSqlFilter extends SqlFilter{
	private Long numeroReporte;
	private String fechaInicial;
	private String fechaFinal;
	private Long tipoReporte;
	private Long estatus;
	
	

	public RptAdminConfidPldSqlFilter(Long numeroReporte, String fechaInicial,
			String fechaFinal, Long tipoReporte, Long estatus) {
		super();
		this.numeroReporte = numeroReporte;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.tipoReporte = tipoReporte;
		this.estatus = estatus;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptAdminConfid.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
			 if (getNumeroReporte() != null){
				 query.setParameter("ID_BITACORA_CONF","" + getNumeroReporte() + "");
			 }
			 if (StringUtils.isNotEmpty(getFechaInicial())) {
				query.setParameter("fechaInicial", Parser.mkDate(getFechaInicial(), "dd/MM/yyyy"));
			 }
			 if (StringUtils.isNotEmpty(getFechaFinal())) {
				query.setParameter("fechaFinal", Parser.mkDate(getFechaFinal(), "dd/MM/yyyy"));
			 }
			 if (getTipoReporte() != null){
				 query.setParameter("id_rpt_confidencial","" + getTipoReporte() + "");
			 }
			 if (getEstatus() != null){
				 query.setParameter("id_califica_estatus","" + getEstatus() + "");
			 }
			 
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String prefix = " and ";
		if (getNumeroReporte() != null ){
			stringSqlQuery.append(prefix + "A.ID_BITACORA_CONF = :ID_BITACORA_CONF ");
		}
		if (getFechaInicial() != null && getFechaFinal() != null ){
			if(!"".equals(getFechaInicial()) && !"".equals(getFechaFinal()) ){
				stringSqlQuery.append("and trunc(A.fecha) between trunc(:fechaInicial) and trunc(:fechaFinal) ");
			}
		}
		if (getTipoReporte() != null ){
			stringSqlQuery.append(prefix + "A.id_rpt_confidencial = :id_rpt_confidencial ");
		}	
		if (getEstatus() != null ){
			stringSqlQuery.append(prefix + "A.id_califica_estatus = :id_califica_estatus ");
		}

		stringSqlQuery.append(" order by A.ID_BITACORA_CONF  desc ");
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append("  A.ID_BITACORA_CONF id_bitacora_conf ");
		stringSqlQuery.append(" ,A.FECHA            fecha  ");
		stringSqlQuery.append(" ,B.DESCRIPCION      rpt_Confidencial ");
		stringSqlQuery.append(" ,D.DESCRIPCION      estatus ");
		
		stringSqlQuery.append(" ,A.ID_RPT_CONFIDENCIAL ");
		stringSqlQuery.append(" ,B.TIPO_CONDUCTA ");
		stringSqlQuery.append(" ,A.NUMERO_CONTRATO ");
		stringSqlQuery.append(" ,A.Solicitud ");
		stringSqlQuery.append(" ,A.DESCRIPCION ");
		stringSqlQuery.append(" ,A.ID_CALIFICA_ESTATUS ");
		stringSqlQuery.append(" ,C.DESCRIPCION inusualidad ");
		stringSqlQuery.append(" ,A.dictamen_resultado ");
		stringSqlQuery.append(" ,to_char(A.FECHA_DICTAMEN, 'dd/mm/yyyy HH24:MI:SS') FECHA_DICTAMEN ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM FMATF_T_BITACORA_RPT_CONF A ");
		stringSqlQuery.append(" INNER JOIN FMATF_T_CAT_RPT_CONFIDENCIAL B ON A.ID_RPT_CONFIDENCIAL = B.ID_RPT_CONFIDENCIAL ");
		stringSqlQuery.append(" INNER JOIN FMATF_T_CAT_INUSUALIDAD_PRINCI C ON A.ID_INUSUALIDAD_PRINCI = C.ID_INUSUALIDAD_PRINCI ");
		stringSqlQuery.append(" LEFT  JOIN FMATF_T_CAT_CALIFICA_ESTATUS D ON A.ID_CALIFICA_ESTATUS = D.ID_CALIFICA_ESTATUS ");
		stringSqlQuery.append(" where A.Id_Bitacora_Conf is not null  ");
		
		
	}

	public Long getNumeroReporte() {
		return numeroReporte;
	}
	public void setNumeroReporte(Long numeroReporte) {
		this.numeroReporte = numeroReporte;
	}
	public Long getTipoReporte() {
		return tipoReporte;
	}
	public void setTipoReporte(Long tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	public Long getEstatus() {
		return estatus;
	}
	public void setEstatus(Long estatus) {
		this.estatus = estatus;
	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	
	
}
