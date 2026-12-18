package finanmadrid.forms;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.constantes.AutorizacionesConstantes;

public class Paginador implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private Integer index;
	private Integer currentPage;
	private String paramPage;
	private Integer pageSize;
	private Integer maxRows;
	
	private List<?> elementList;
	
	public Paginador(String paramPage) {
		super();
		this.paramPage = paramPage;
		this.init();
	}
	
	public Paginador(String paramPage, Integer pageSize) {
		super();
		this.init();
		this.paramPage = paramPage;
		this.pageSize = pageSize;
		
	}

	/**
	 * 
	 * @param request
	 * @param maxRows
	 * @param analistasList
	 */
	public void init(){
		this.setIndex(0);
		this.setPageSize(AutorizacionesConstantes.SIZE);
		this.setCurrentPage(0);
		this.setMaxRows(0);
		this.elementList = new ArrayList();
	}
	
	/**
	 * 
	 * @param request
	 * @param paramId
	 */
	public void updateCurrentPage(final HttpServletRequest request){
		Integer current = 0;
		String  param = request.getParameter(paramPage);
		if (param != null){
			current = Integer.parseInt(param) - 1;
		} 
		this.setCurrentPage(current);
	}
	
	public void reset(){
		elementList = null;
	}

	public int getCurrentIndex(){		
		return currentPage * pageSize;
	}
	
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Integer getCurrentPage() {
		return currentPage;
	}

	public void setCurrentPage(Integer currentPage) {
		this.currentPage = currentPage;
	}

	public String getParamPage() {
		return paramPage;
	}

	public void setParamPage(String paramPage) {
		this.paramPage = paramPage;
	}

	public Integer getPageSize() {
		return pageSize;
	}

	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}

	public Integer getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(Integer maxRows) {
		this.maxRows = maxRows;
	}

	@SuppressWarnings("unchecked")
	/**
	 * 
	 * 
	 */
	@Deprecated
	public List<?> getElementList() {
		if (elementList == null) {
			elementList = new ArrayList();
		}
		return elementList;
	}
	@Deprecated
	public void setElementList(List<?> elementList) {
		this.elementList = elementList;
	}

}
