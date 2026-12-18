package finanmadrid.comun.dominio;

import hildebrando.framework.logging.Logger;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

public class StoreManejador {

	public boolean actualizaMaterealiza(String vista) {
		Logger.log(Logger.INFO, StoreManejador.class.getName() + " vw: " + vista);
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Connection con = session.connection();
		try {
			CallableStatement st = con.prepareCall("{call SP_MATERIALIZA_VISTA(?)}");
			st.setString(1, vista);
			boolean solve = st.execute();
			st.close();
			return solve;
		} catch (SQLException e) {
			Logger.log(Logger.ERROR, StoreManejador.class.getName() + " sqlError:actualizaMaterealiza " + e.getMessage());
			return false;
		} catch (Exception i) {
			Logger.log(Logger.ERROR, StoreManejador.class.getName() + " error:actualizaMaterealiza " + i.getMessage());
			return false;
		} finally {
			session.close();
		}
	}

	public boolean executeFitCarte(Long caso, Long idConta) 
	{
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Connection con = session.connection();
		try {
			CallableStatement st = con.prepareCall("{call FMATF_P_SANEA_CARTERA( ?, ?)}");
			st.setLong(1, caso);
			st.setLong(2, idConta);
			boolean solve = st.execute();
			st.close();
			return solve;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, StoreManejador.class.getName() + " error:executeFitCarte " + e.getMessage());
			return false;
		} finally {
			session.close();
		}
	}

}
