package finanmadrid.dominio.serverClients.ws;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.SiafaDAO;
import org.fmm.sc.ServerClientSetUp;
import org.fmm.sc.Servicio;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Clientes;
import finanmadrid.persistencia.pojo.CatParametros;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class ServerClientSetUpFMM extends ServerClientSetUp {
	
	private SiafaDAO siafaDAO;
	
	
	public ServerClientSetUpFMM() {
		super(WSConfiguracion.PRODUCCION);
	}

	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.sc.ServerClientSetUp#configurarWebService()
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void configurarAccesos() {
		
		List<Servicio> accesosList = new ArrayList<Servicio>();
		
		if (siafaDAO != null) {
			
			accesosList = (List<Servicio>) siafaDAO.findAll(Servicio.class);
			
			if (accesosList != null && !accesosList.isEmpty()) {
				getAccesosServidorList().addAll(accesosList);
			}
			
			CatParametros ambienteActivo = (CatParametros) siafaDAO.findById(WSConfiguracion.PARAM_AMBIENTE_ACTIVO, CatParametros.class);
			if (ambienteActivo != null) {
				setAmbiente(Long.valueOf(ambienteActivo.getValor()));
			}
			
		} 
		
		if (accesosList.isEmpty()) {
			agregarWebService(Clientes.WS_LORANTMS.getId(), WSConfiguracion.PRODUCCION,"https://grupo.lmsmexico.com.mx/wslmms/lmscover_serv1.asmx", "C:\\ArchivoSIAFA\\certificados\\keystore.jks");
			agregarWebService(Clientes.WS_DIEBOLD.getId(), WSConfiguracion.PRODUCCION,"http://10.1.101.55:8280/Service1.asmx");
			agregarWebService(Clientes.WS_MYSUITE.getId(), WSConfiguracion.PRODUCCION,"https://www.mysuitecfdi.com/mx.com.fact.wsfront/FactWSFront.asmx", "C:\\certificados\\keystore.jks");
			
			agregarWebService(Clientes.WS_LORANTMS.getId(), WSConfiguracion.DESARROLLO,"http://grupo.lmsmexico.com.mx/wspruebas/");
			agregarWebService(Clientes.WS_DIEBOLD.getId(), WSConfiguracion.DESARROLLO,"http://10.1.101.55:8280/Service1.asmx");
			agregarWebService(Clientes.WS_MYSUITE.getId(), WSConfiguracion.DESARROLLO,"https://www.mysuitecfdi.com/mx.com.fact.wsfront/FactWSFront.asmx", "C:\\certificados\\keystore.jks");
			
			String usuario = "";
			List<CatParametros> parametroUserLista = (List<CatParametros>) siafaDAO.findByProperties(CatParametros.class, "descripcion = ? ",SiafaConstantes.DOCUMENTUM_FTP_SERVER_USR);
			for (CatParametros parametro : parametroUserLista) {
				usuario = parametro.getValor();
			}
			String password = "";
			List<CatParametros> parametroPassLista = (List<CatParametros>) siafaDAO.findByProperties(CatParametros.class, "descripcion = ? ",SiafaConstantes.DOCUMENTUM_FTP_SERVER_PWD);
			for (CatParametros parametro : parametroPassLista) {
				password = parametro.getValor();
			}
			agregarFTP(Clientes.FTP_DIEBOLD.getId(), WSConfiguracion.PRODUCCION, "10.1.101.55", "", usuario, password);
			agregarFTP(Clientes.FTP_DIEBOLD.getId(), WSConfiguracion.DESARROLLO, "10.1.101.55", "", usuario, password);
			
		} 
		
		
	}



	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}

	
}
