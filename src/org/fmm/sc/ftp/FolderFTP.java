package org.fmm.sc.ftp;

import java.io.Serializable;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class FolderFTP implements Serializable {

	private static final long serialVersionUID = -2299435192141819685L;

	
	private Long idFolder;
	private String folder;
	private String descripcion;
	
	
	
	public FolderFTP() {
		super();
	}

	public FolderFTP(Long idFolder, String folder, String descripcion) {
		super();
		this.idFolder = idFolder;
		this.folder = folder;
		this.descripcion = descripcion;
	}



	public FolderFTP(String folder) {
		super();
		this.folder = folder;
	}

	public Long getIdFolder() {
		return idFolder;
	}

	public void setIdFolder(Long id) {
		this.idFolder = id;
	}

	public String getFolder() {
		return folder;
	}

	public void setFolder(String folder) {
		this.folder = folder;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
