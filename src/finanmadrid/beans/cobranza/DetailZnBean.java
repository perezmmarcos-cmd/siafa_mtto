package finanmadrid.beans.cobranza;

import hildebrando.framework.util.hql.PagerBean;

public class DetailZnBean 
{
	private String name;
	private PagerBean page;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public PagerBean getPage() {
		return page;
	}
	public void setPage(PagerBean page) {
		this.page = page;
	}
	
}
