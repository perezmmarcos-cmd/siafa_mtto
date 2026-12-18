package hildebrando.framework.util.hql;

import java.util.List;

import org.hibernate.Query;

public class PagerBean {
	private Query hql;
	private List<PagerInx>pages;
	
	public Query getHql() {
		return hql;
	}
	public void setHql(Query hql) {
		this.hql = hql;
	}
	public List<PagerInx> getPages() {
		return pages;
	}
	public void setPages(List<PagerInx> pages) {
		this.pages = pages;
	}
}
