package org.fmm.logger.impl;

public enum ProcesosLog {

	IMPRIMIR_XML(1L)
	,INICIALIZAR_PANTALLA(2L)
	,IMPRIMIR_HQUERY(3L);
	
	Long id;

	private ProcesosLog(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}
	
}
