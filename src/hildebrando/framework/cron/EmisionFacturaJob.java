package hildebrando.framework.cron;

import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

public class EmisionFacturaJob extends QuartzJobBean
{
	private EmisionFactura emisionFactura;

	public EmisionFactura getEmisionFactura() {
		return emisionFactura;
	}

	public void setEmisionFactura(EmisionFactura emisionFactura) {
		this.emisionFactura = emisionFactura;
	}

	@Override
	protected void executeInternal(JobExecutionContext arg0) throws JobExecutionException {		
		//emisionFactura.executeInternal();
	}

}
