package finanmadrid.persistencia.filters;


public abstract class Filter {

	public enum SortDirection {
		ASCENDENTE, DESCENDENTE;
	}	

	private String sortField;
	private SortDirection sortDirection;
	private UniqueOperation uniqueOperation;
	
	/**
	 * Asigna valores de ordenamiento
	 * 
	 * @param fieldName
	 * @param direction
	 */
	public void setSort(final String fieldName, final SortDirection sortDirection)
	{
		this.sortField = fieldName;
		this.sortDirection = sortDirection;
	}
	
	/**
	 * Reinicia los valores de ordenamiento de campos
	 */
	public void clearSort()
	{
		this.sortDirection = null;
		this.sortField = null;
	}

	protected String getSortField() {
		return sortField;
	}

	protected SortDirection getSortDirection() {
		return sortDirection;
	}

	protected UniqueOperation getUniqueOperation() {
		return uniqueOperation;
	}

	public void setUniqueOperation(UniqueOperation uniqueOperation) {
		this.uniqueOperation = uniqueOperation;
	}

	
	
}
