package finanmadrid.comun.dominio.buroCredito.autenticacion.elementos;

public class Etiqueta {

	public Etiqueta() {
		super();
	}
	
	public static final String TIPO_NUMERICO = "N";
	public static final String TIPO_ALFANUMERICO = "A/N";
	public static final String TIPO_ALFA = "A";
	public static final String TIPO_FECHA = "F";
	public static final String FORMATO_FIJO = "F";
	public static final String FORMATO_VARIABLE = "V";
	
	private String nombre;
	private String tipo;
	private String longitudMaxima;  
	private String fijoOVariable;
	private String etiquetaCampo;
	private String valor;
	private int posicion;

	
	
	public Etiqueta(String etiquetaCampo, String nombre, String tipo, String fijoOVariable, String longitudMaxima,  String valor,
			int posicion) {
		super();
		this.nombre = nombre;
		this.tipo = tipo;
		this.longitudMaxima = longitudMaxima;
		this.fijoOVariable = fijoOVariable;
		this.etiquetaCampo = etiquetaCampo;
		this.valor = valor;
		this.posicion = posicion;
	}
	
	public String getValor() {
		return valor;
	}
	public void setValor(String valor) {
		this.valor = valor;
	}
	public String getEtiquetaCampo() {
		return etiquetaCampo;
	}
	public void setEtiquetaCampo(String etiquetaCampo) {
		this.etiquetaCampo = etiquetaCampo;
	}
	public String getFijoOVariable() {
		return fijoOVariable;
	}
	public void setFijoOVariable(String fijoOVariable) {
		this.fijoOVariable = fijoOVariable;
	}
	public String getLongitudMaxima() {
		return longitudMaxima;
	}
	public void setLongitudMaxima(String longitudMaxima) {
		this.longitudMaxima = longitudMaxima;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getPosicion() {
		return posicion;
	}

	public void setPosicion(int posicion) {
		this.posicion = posicion;
	}
}
