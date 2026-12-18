package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;

/**
 *  Regresa una lista de todas las solicitudes asignadas a uno analista o N analistas, filtradas por  SolicitudAsignadaBean.
 *  
 * @author amarroqu
 */
public class ConsultaSolicitudesAperturaSqlFilter extends SqlFilter {

	private SolicitudBean solicitudBean;
	private PrescriptorBean prescriptorBean;
	private ClienteBean clienteBean;
	private DatosPerNiveles nivelesUsuario;
	private boolean restringeOficina;
	

	

	public ConsultaSolicitudesAperturaSqlFilter(SolicitudBean solicitudBean, PrescriptorBean prescriptorBean, ClienteBean clienteBean, final DatosPerNiveles nivelesUsuario, final boolean restringeOficina) {
		super();
		this.solicitudBean = solicitudBean;
		this.prescriptorBean = prescriptorBean;
		this.clienteBean = clienteBean;
		this.nivelesUsuario = nivelesUsuario;
		this.restringeOficina = restringeOficina;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select po.fecha_entrada ");
		stringSqlQuery.append(", po.id_pros_oper ");
		stringSqlQuery.append(", case when dpnPre.Paterno is null then dpnPre.Nombre else dpnPre.Nombre || ' ' ||dpnPre.Paterno || ' ' ||dpnPre.materno end prescriptor ");  
		stringSqlQuery.append(", vcp.id_persona ");
		stringSqlQuery.append(", vcp.tp ");
		stringSqlQuery.append(", case when vcp.Paterno is null then vcp.Nombre else vcp.Nombre || ' ' ||vcp.Paterno || ' ' ||vcp.materno end cliente ");    
		stringSqlQuery.append(", nvl(vmf.monto,0) importe_financiado ");
		stringSqlQuery.append(", po.cve_status ");
		stringSqlQuery.append(", cso.descripcion estatus ");     
		stringSqlQuery.append(", (CASE WHEN NVL(cvo.hv, 0) > 0 THEN 'S' ELSE 'N' END) observaciones ");
		stringSqlQuery.append(", (CASE WHEN NVL(cvo.ex, 0) <> NVL(cvo.hv, 0) THEN 'S' ELSE 'N' END) pendientes ");   
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from Prospecto_Operaciones po "); 
		stringSqlQuery.append("inner join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel "); 
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status "); 
		stringSqlQuery.append("inner join Vw_Clientes_Prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left outer join Vw_Monto_Financiado vmf on po.id_pros_oper = vmf.ID_PROS_OPER "); 
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("SELECT vo.ID_PROS_OPER, COUNT(*) hv ");
			stringSqlQuery.append(", SUM(CASE WHEN vo.status_activo = 'S' THEN 1 ELSE 0 END) ex ");
			stringSqlQuery.append("FROM VW_OBSERVACIONES vo ");
			stringSqlQuery.append("GROUP BY vo.id_pros_oper ");
		stringSqlQuery.append(")cvo ON po.id_pros_oper = cvo.ID_PROS_OPER ");
		stringSqlQuery.append("where vcp.tp = :tipoPersona ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if (nivelesUsuario.getCatNivel1() != null) {
			if (nivelesUsuario.getCatNivel2() == null){
				stringSqlQuery.append("and dpnPre.id_nivel_1 = :idNivel1 ");
			}
			else if (nivelesUsuario.getCatNivel3() == null){
				if(restringeOficina){
					stringSqlQuery.append("and dpnPre.id_nivel_1 = :idNivel1  ");
				}else
				stringSqlQuery.append("and dpnPre.id_nivel_1 = :idNivel1 and dpnPre.id_nivel_2 = :idNivel2 ");
			}
			else if (nivelesUsuario.getCatNivel4() == null){
				stringSqlQuery.append("and dpnPre.id_nivel_1 = :idNivel1 and dpnPre.id_nivel_2 = :idNivel2 and dpnPre.id_nivel_3 = :idNivel3 ");
			}
			else if (nivelesUsuario.getCatNivel5() == null){
				stringSqlQuery.append("and dpnPre.id_nivel_1 = :idNivel1 and dpnPre.id_nivel_2 = :idNivel2 and dpnPre.id_nivel_3 = :idNivel3 and dpnPre.id_nivel_4 = :idNivel4 ");
			}
			else {
				stringSqlQuery.append("and dpnPre.id_nivel_1 = :idNivel1 and dpnPre.id_nivel_2 = :idNivel2 and dpnPre.id_nivel_3 = :idNivel3 and dpnPre.id_nivel_4 = :idNivel4 and dpnPre.id_nivel_5 = :idNivel5 ");
			}
		}
		
		if (solicitudBean != null) {
			if (solicitudBean.getIdProsOper() != null) {
				stringSqlQuery.append("and po.id_pros_oper = :idProsOper ");
			}
			if (StringUtils.isNotEmpty(solicitudBean.getFechaEntrada()) && StringUtils.isNotEmpty(solicitudBean.getFechaFinal())) {
				stringSqlQuery.append("and trunc(po.fecha_entrada) between trunc(:fechaInicial) and trunc(:fechaFinal) ");
			}
			if (solicitudBean.getEstatusId() != null && !solicitudBean.getEstatusId().equals(0L)) {
				stringSqlQuery.append("and po.cve_status = :estatusSolicitud ");
			}else{
				stringSqlQuery.append("and po.cve_status in ( 4,5,28,27,17,30,26,11)");
			}
				
		}

		if (clienteBean != null) {
			if (StringUtils.isNotEmpty(clienteBean.getPaterno())) {
				stringSqlQuery.append("and lower(vcp.paterno) like lower(:paternoCliente) ");
			}
			if (StringUtils.isNotEmpty(clienteBean.getMaterno())) {
				stringSqlQuery.append("and lower(vcp.materno) like lower(:maternoCliente) ");

			}
			if (StringUtils.isNotEmpty(clienteBean.getNombre())) {
				stringSqlQuery.append("and lower(vcp.nombre) like lower(:nombreCliente) ");

			}			
			if (StringUtils.isNotEmpty(clienteBean.getRfc())) {
				stringSqlQuery.append("and lower(vcp.rfc) like lower(:rfcCliente) ");
			}
		}
		
		if (prescriptorBean != null) {
			if (StringUtils.isNotEmpty(prescriptorBean.getPaterno())) {
				stringSqlQuery.append("and lower(dpnPre.paterno) like lower(:paternoPrescritor) ");

			}
			if (StringUtils.isNotEmpty(prescriptorBean.getMaterno())) {
				stringSqlQuery.append("and lower(dpnPre.materno) like lower(:maternoPrescritor) ");

			}
			if (StringUtils.isNotEmpty(prescriptorBean.getNombre())) {
				stringSqlQuery.append("and lower(dpnPre.nombre) like lower(:nombrePrescritor) ");

			}

			if (StringUtils.isNotEmpty(prescriptorBean.getRfc())) {
				stringSqlQuery.append("and lower(dpnPre.rfc) like lower(:rfcPrescritor) ");

			}
		}
		
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
			
		if (solicitudBean != null) {
			if (solicitudBean.getIdProsOper() != null) {
				query.setParameter("idProsOper", solicitudBean.getIdProsOper());
			}
			if (StringUtils.isNotEmpty(solicitudBean.getFechaEntrada())) {
				query.setParameter("fechaInicial", Parser.mkDate(solicitudBean.getFechaEntrada(), "dd/MM/yyyy"));
			}
			if (StringUtils.isNotEmpty(solicitudBean.getFechaFinal())) {
				query.setParameter("fechaFinal", Parser.mkDate(solicitudBean.getFechaFinal(), "dd/MM/yyyy"));
			}

			if (solicitudBean.getEstatusId() != null && !solicitudBean.getEstatusId().equals(0L)) {
				query.setParameter("estatusSolicitud", solicitudBean.getEstatusId());
			}
		}

		if (clienteBean != null) {
			query.setParameter("tipoPersona", clienteBean.getTipoPersona());
			
			if (StringUtils.isNotEmpty(clienteBean.getPaterno())) {
				query.setParameter("paternoCliente", "%" + clienteBean.getPaterno().trim() + "%");
			}
			if (StringUtils.isNotEmpty(clienteBean.getMaterno())) {
				query.setParameter("maternoCliente", "%" + clienteBean.getMaterno().trim() + "%");
			}
			if (StringUtils.isNotEmpty(clienteBean.getNombre())) {
				query.setParameter("nombreCliente", "%" + clienteBean.getNombre().trim() + "%");
			}
			if (StringUtils.isNotEmpty(clienteBean.getRfc())) {
				query.setParameter("rfcCliente", "%" + clienteBean.getRfc().trim() + "%");
			}
		}

		if (prescriptorBean != null) {
			if (StringUtils.isNotEmpty(prescriptorBean.getPaterno())) {
				query.setParameter("paternoPrescritor", "%" + prescriptorBean.getPaterno().trim() + "%");
			}
			if (StringUtils.isNotEmpty(prescriptorBean.getMaterno())) {
				query.setParameter("maternoPrescritor", "%" + prescriptorBean.getMaterno().trim() + "%");
			}
			if (StringUtils.isNotEmpty(prescriptorBean.getNombre())) {
				query.setParameter("nombrePrescritor", "%" + prescriptorBean.getNombre().trim() + "%");
			}
			if (!Str.esVacio(prescriptorBean.getRfc())) {
				query.setParameter("rfcPrescritor", "%" + prescriptorBean.getRfc().trim() + "%");
			}
		}
		
		if (nivelesUsuario != null) {
			
			if (nivelesUsuario.getCatNivel1() != null && nivelesUsuario.getCatNivel2() == null){
				query.setParameter("idNivel1", nivelesUsuario.getCatNivel1().getId().getIdNivel1());				
			}
			else if (nivelesUsuario.getCatNivel2() != null && nivelesUsuario.getCatNivel3() == null){
				if(restringeOficina){
					query.setParameter("idNivel1", nivelesUsuario.getCatNivel1().getId().getIdNivel1());
				}else{
					query.setParameter("idNivel1", nivelesUsuario.getCatNivel1().getId().getIdNivel1());
					query.setParameter("idNivel2", nivelesUsuario.getCatNivel2().getId().getIdNivel2());	
				}
					
				
			}
			else if (nivelesUsuario.getCatNivel3() != null && nivelesUsuario.getCatNivel4() == null){
				query.setParameter("idNivel1", nivelesUsuario.getCatNivel1().getId().getIdNivel1());
				query.setParameter("idNivel2", nivelesUsuario.getCatNivel2().getId().getIdNivel2());
				query.setParameter("idNivel3", nivelesUsuario.getCatNivel3().getId().getIdNivel3());
			}
			else if (nivelesUsuario.getCatNivel4() != null && nivelesUsuario.getCatNivel5() == null){
				query.setParameter("idNivel1", nivelesUsuario.getCatNivel1().getId().getIdNivel1());
				query.setParameter("idNivel2", nivelesUsuario.getCatNivel2().getId().getIdNivel2());
				query.setParameter("idNivel3", nivelesUsuario.getCatNivel3().getId().getIdNivel3());				
				query.setParameter("idNivel4", nivelesUsuario.getCatNivel4().getId().getIdNivel4());
			}
			else if (nivelesUsuario.getCatNivel5() != null){
				query.setParameter("idNivel1", nivelesUsuario.getCatNivel1().getId().getIdNivel1());
				query.setParameter("idNivel2", nivelesUsuario.getCatNivel2().getId().getIdNivel2());
				query.setParameter("idNivel3", nivelesUsuario.getCatNivel3().getId().getIdNivel3());				
				query.setParameter("idNivel4", nivelesUsuario.getCatNivel4().getId().getIdNivel4());
				query.setParameter("idNivel5", nivelesUsuario.getCatNivel5().getId().getIdNivel5());
			}
			
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAperturaConsulta.class);
	}

}
