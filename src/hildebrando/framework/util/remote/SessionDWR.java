package hildebrando.framework.util.remote;

import org.directwebremoting.WebContext;
import org.directwebremoting.WebContextFactory;

public class SessionDWR 
{
	protected Object getSession(String att)
	{
		WebContext wctx = WebContextFactory.get();
        try
        {
        	return wctx.getSession().getAttribute(att);
		}catch(Exception e){
			return null;
		}
	}
	
	protected Object getRequest(String att)
	{
		WebContext wctx = WebContextFactory.get();
        try
        {
        	return wctx.getHttpServletRequest().getAttribute(att);
		}catch(Exception e){
			return null;
		}
	}
}
