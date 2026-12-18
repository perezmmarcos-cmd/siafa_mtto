package hildebrando.framework.ui.tags;

import java.util.List;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.BodyContent;
import javax.servlet.jsp.tagext.BodyTagSupport;

import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class BotonCobranzaPendTag extends BodyTagSupport {
	public static final String REQUEST_CONTEXT_PAGE_ATTRIBUTE = "org.springframework.web.servlet.tags.REQUEST_CONTEXT";

	private static final long serialVersionUID = 1L;
	private static FilterService filterService;

	public int doAfterBody() throws JspException {
		try {

			BodyContent bodycontent = getBodyContent();
			String body = bodycontent.getString();
			JspWriter out = bodycontent.getEnclosingWriter();
			SqlFilterProperties filter = new SqlFilterProperties(SaldosImpagados.class, SourceSqlParameters.cobranzaRDAO, "pendCollect");
			List<SaldosImpagados> sis = (List<SaldosImpagados>) filterService.findBySqlFilter(filter);
			if (!sis.isEmpty() && body != null) {
				out.print(body);
			}
		} catch(Exception e) {
			throw new JspException("Error:" + e.getMessage());
		}
		return SKIP_BODY;
	}
	
	public void setFilterService(FilterService filterService) {
		BotonCobranzaPendTag.filterService = filterService;
	}
}
