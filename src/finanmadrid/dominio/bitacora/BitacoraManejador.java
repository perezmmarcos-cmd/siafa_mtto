package finanmadrid.dominio.bitacora;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.activacion.BaseActivacionManejador;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.ext.dao.CatUsuariosExtDAO;
import finanmadrid.persistencia.ext.dao.FmatfTBitacoraTxnsExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;
import finanmadrid.persistencia.pojo.FmatfTTipoTxn;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class BitacoraManejador extends BaseActivacionManejador {

	private final transient FmatfTBitacoraTxnsExtDAO fmatfTBitacoraTxnsExtDAO = new FmatfTBitacoraTxnsExtDAO();
	private final transient ProspectoOperacionesExtDAO prospectoOperacionesExtDAO = new ProspectoOperacionesExtDAO();
	private final transient CatUsuariosExtDAO udao = new CatUsuariosExtDAO();
	private static final Log log = LogFactory.getLog(ProspectoOperacionesDAO.class);
	
	public void logEstatusSolicitud(Object usuario, ProspectoOperaciones prospecto){
		
		
		FmatfTBitacoraTxns fmatfTBitacoraTxns= new FmatfTBitacoraTxns();
		
		log.debug("Registrando estatus de solicitud en Bitacora; save(prospectoOperaciones), save(FMATF_T_BITACORA_TXNS)");
		try {
			if 	(prospecto.getIdProsOper() == null){
				prospecto.setIdProsOper(new Long(prospectoOperacionesExtDAO.maxIdProspectoOperaciones()));
			}
			prospectoOperacionesExtDAO.getSession().saveOrUpdate(prospecto);
			
			//Construir registro de bitacora
			fmatfTBitacoraTxns.setFechaTxn(new Date());
			fmatfTBitacoraTxns.setDescripcion("prosOper-"+prospecto.getIdProsOper());
			fmatfTBitacoraTxns.setComportamientoInicial(prospecto.getCatStatusOperacion().getDescripcion());
			fmatfTBitacoraTxns.setComportamientoFinal(prospecto.getCatStatusOperacion().getDescripcion());
			/*CatUsuarios catUsuario= new CatUsuarios();
			catUsuario.setIdUsuario();*/
			if(usuario == null)
				return;
			fmatfTBitacoraTxns.setCatUsuarios(udao.findById((usuario instanceof Long ? (Long)usuario : 
					(usuario instanceof CatUsuarios ? ((CatUsuarios)usuario).getIdUsuario() : 
					null))));
			FmatfTTipoTxn fmatfTTipoTxn= new FmatfTTipoTxn();
			fmatfTTipoTxn.setIdTipoTxn(1l);
			fmatfTBitacoraTxns.setFmatfTTipoTxn(fmatfTTipoTxn);
			
			fmatfTBitacoraTxnsExtDAO.save(fmatfTBitacoraTxns);

		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
		
	}
	
}
