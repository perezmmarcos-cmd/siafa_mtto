package finanmadrid.persistencia.filters;

/**
 * 
 * @author amarroqu
 *
 */
public class UniqueOperation {
	
	public enum Operation {
		SUM, COUNT, AVERAGE,SINGLE,SINGLE_PROJECTION, MIN,MAX;
	}
	
	private String property;
	private Operation operacion;
	
	private UniqueOperation(Operation operacion){
		this.operacion = operacion;
	}
	private UniqueOperation(Operation operacion, String propertie){
		this.property = propertie;
		this.operacion = operacion;
	}
	
	public static UniqueOperation count(){
		return new UniqueOperation(Operation.COUNT);
	}
	
	public static UniqueOperation min(){		
		return new UniqueOperation(Operation.MIN);
	}
	public static UniqueOperation max(){		
		return new UniqueOperation(Operation.MAX);
	}
	public static UniqueOperation sum(){		
		return new UniqueOperation(Operation.SUM);
	}
	
	public static UniqueOperation average(){		
		return new UniqueOperation(Operation.AVERAGE);
	}
	
	public static UniqueOperation single(){		
		return new UniqueOperation(Operation.SINGLE);
	}
	
	/**
	 * 
	 * @return
	 */
	public static UniqueOperation singleProjection(){		
		return new UniqueOperation(Operation.SINGLE_PROJECTION);
	}
	
	/**
	 * 
	 * @param property
	 * @return
	 */
	public static UniqueOperation count(String property){		
		return new UniqueOperation(Operation.COUNT,property);
	}
	
	public static UniqueOperation min(String property){		
		return new UniqueOperation(Operation.MIN, property);
	}
	public static UniqueOperation max(String property){		
		return new UniqueOperation(Operation.MAX, property);
	}
	public static UniqueOperation sum(String property){		
		return new UniqueOperation(Operation.SUM, property);
	}
	
	public static UniqueOperation average(String property){		
		return new UniqueOperation(Operation.AVERAGE, property);
	}
	
	public String getProperty() {
		return property;
	}

	public Operation getOperacion() {
		return operacion;
	}
	
}
