package hildebrando.framework.cron;

import java.util.HashMap;

import org.quartz.CronExpression;
import org.quartz.CronTrigger;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.impl.StdSchedulerFactory;

public class FacturaCron {
	
private HashMap<String, Scheduler> schedules;
	
	public FacturaCron()
	{
		schedules = new HashMap<String, Scheduler>();	
	}
	
	public void task(Class<?> vo, String cron, String group, String job, String time) throws SchedulerException 
	{		
		SchedulerFactory factory = new StdSchedulerFactory();
		if(!schedules.containsKey(cron)){
			schedules.put(cron, factory.getScheduler());			
		}
		Scheduler schedule = schedules.get(cron);
		JobDetail detail = new JobDetail(job, group, vo);
		CronTrigger trigger = new CronTrigger(cron, group);
		try{
			trigger.setCronExpression(new CronExpression(time));
			schedule.scheduleJob(detail,trigger);
			schedule.start();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void finish() throws SchedulerException
	{
		for(Scheduler schedule : schedules.values())
		{
			schedule.shutdown();
		}
	}
	

}
