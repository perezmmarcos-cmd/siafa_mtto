package hildebrando.framework.logging;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.fmm.dao.HibernateSessionFactory;

public class LogDB implements ServletContextListener	
{

	//public static long applicationInitialized =	0L;

	/* Application Startup Event */
	public void	contextInitialized(ServletContextEvent ce) {
	    HibernateSessionFactory.getSession();

	}

	/* Application Shutdown	Event */
	public void	contextDestroyed(ServletContextEvent ce) {}
}