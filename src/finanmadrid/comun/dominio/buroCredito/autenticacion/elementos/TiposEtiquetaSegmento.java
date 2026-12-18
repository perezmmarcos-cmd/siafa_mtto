package finanmadrid.comun.dominio.buroCredito.autenticacion.elementos;

public enum TiposEtiquetaSegmento {
	//TIPO DE SEGMENTOS DE CONSULTA
	AUIN("AU", "Autenticacion", 1, false, 49),
	INTLIN("INTLIN", "Encabezado", 1, true, 49),
	PNIN("PNIN", "Nombre", 1, false, 382),
	PAIN("PAIN", "Direccion", 4, false, 313),
	PEIN("PEIN", "Empleo", 2, false, 453),
	TLIN("TLIN", "Creditos", 99, false, 478),
	IQIN("IQIN", "Consultas a reporte", 99, false, 133),
	RSIN("RSIN", "Resumen de reporte", 3, false, 376),
	HIIN("HIIN", "Hawk alert", 20, false, 91),
	HRIN("HRIN", "Hawk alert", 20, false, 91),
	CRIN("CRIN", "Declaraciones cliente", 1, false, 2012),
	SCIN("SCIN", "Score Buro Credito", 15, false, 76),
	ESIN("ESIN", "Fin", 1, true, 28),
	//TIPO DE SEGMENTOS DE RESPUESTA
	INTL("INTL", "Encabezado", 1, true, 49),
	PN("PN", "Nombre", 1, false, 382),
	PA("PA", "Direccion", 4, false, 313),
	PE("PE", "Empleo", 2, false, 453),
	TL("TL", "Creditos", 99, false, 478),
	IQ("IQ", "Consultas a reporte", 99, false, 133),
	RS("RS", "Resumen de reporte", 3, false, 376),
	HI("HI", "Hawk alert", 20, false, 91),
	HR("HR", "Hawk alert", 20, false, 91),
	CR("CR", "Declaraciones cliente", 1, false, 2012),
	SC("SC", "Score Buro Credito", 15, false, 76),
	ES("ES", "Fin", 1, true, 28);
	
	private String etiquetaSegmento;

	private String nombreSegmento;
	
	private int totalOcurrencias;

	private boolean longitudFija;

	private int longitudMaxima;

	TiposEtiquetaSegmento(String etiquetaSegmento, String nombreSegmento,
			int totalOcurrencias, boolean longitudFija, int longitudMaxima) {
		this.etiquetaSegmento = etiquetaSegmento;
		this.nombreSegmento = nombreSegmento;
		this.totalOcurrencias = totalOcurrencias;
		this.longitudFija = longitudFija;
		this.longitudMaxima = longitudMaxima;
	}
	
	public String etiquetaSegmento(){ return etiquetaSegmento;}
	public String nombreSegmento(){ return nombreSegmento;}
	public int totalOcurrencias(){ return totalOcurrencias;}
	public boolean longitudFija(){ return longitudFija;}
	public int longitudMaxima(){ return longitudMaxima;}
	
}
