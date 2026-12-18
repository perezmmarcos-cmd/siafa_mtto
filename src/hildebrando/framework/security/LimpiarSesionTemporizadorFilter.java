package hildebrando.framework.security;

import java.util.List;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.DAO.CatUsuariosDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;

public class LimpiarSesionTemporizadorFilter implements HttpSessionListener {
	
	@Override
	public void sessionCreated(HttpSessionEvent arg0) {
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent arg0) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			if(arg0.getSession().getAttribute("ctUsr")!= null){
				Long idUsuario = ((CatUsuarios) arg0.getSession().getAttribute("ctUsr")).getIdUsuario();
				CatUsuariosDAO dao = new CatUsuariosDAO();
				List<FmatfTBitacoraLogeo> bitacoraSesiones =  dao.findByPropertyBitacoraLogeoSesiones("catUsuarios.idUsuario", idUsuario);
				for (FmatfTBitacoraLogeo element : bitacoraSesiones) {
					element.setControlSesiones(SiafaConstantes.CERO_LONG);
					element.setControlPantallasPassword(null);
					element.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(SiafaConstantes.UNO_LONG));
					dao.attachDirtyBitacoraLogeoSesiones(element);
				}
				tx.commit();
			}
		} catch (Exception e) {
			tx.rollback();
		}finally{
			session.close();
		}
	}

	
}
