<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="org.apache.struts.upload.FormFile" %>

<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
	<title><bean:message key="general.titulo" />
	</title>
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css" />
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js">
</script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js">
</script>

	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js">
</script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js">
</script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js">
</script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js">
</script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js">
</script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js">
</script>
	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js">
</script>
	<script>
var confGridJSON;
var grd;
function generarGrid() {
	var parameter;
	var checkBoxSelMod = new Ext.grid.CheckboxSelectionModel( {
		width : 30,
		singleSelect : false,
		id : 'check'
	});
	var editor = new Ext.ux.grid.RowEditor( {
		saveText : 'Update'
	});

	if (!confGridJSON) {
		params = getParameter('fillTable', true);
		confGridJSON = {
			'element' : 'grd',
			'url' : 'asientosContablesCierre.do',
			'baseParams' : params,
			'loadMask' : true,
			'fields' : [ 'nombreArchivo', 'periodo', 'registros', 'c_13120200',
					'c_13190800', 'c_14030002', 'c_13120100', 'c_13190500',
					'c_14030100', 'c_13533200', 'c_13530300', 'c_13720100',
					'c_14030200', 'c_78000305', 'c_78000306', 'c_53050001',
					'c_24030701', 'c_63014000', 'c_53050002', 'c_24030702',
					'c_62010000', 'c_26010100' ],
			'sm' : new Ext.grid.CheckboxSelectionModel( {
				header : 'Sel',
				listeners : {
					rowselect : function(sm, row, rec) {
						//stack.push(rec.get("correo"));
				},
				rowdeselect : function(sm, row, rec) {

				}
				}
			}),
			'cols' : [ checkBoxSelMod, {
				header : "Nombre Archivo",
				dataIndex : 'nombreArchivo',
				sortable : true

			}, {
				header : "Nom. REGISTROS",
				dataIndex : 'registros',
				width : 150,
				align : 'left',
				sortable : true

			}, {
				header : "PERIODO",
				dataIndex : 'periodo',
				width : 150,
				hidden : true,
				align : 'left',
				sortable : true

			}, {
				header : "C_13120200",
				dataIndex : 'c_13120200',
				width : 150,
				align : 'right',
				sortable : true

			}, {
				header : "C_13190800",
				dataIndex : 'c_13190800',
				width : 150,
				align : 'right',
				sortable : true

			}, {
				header : "C_14030002",
				dataIndex : 'c_14030002',
				width : 150,
				align : 'right',
				sortable : true

			}, {
				header : "C_13120100",
				dataIndex : 'c_13120100',
				width : 150,
				align : 'right',
				sortable : true
			}, {
				header : "C_13190500",
				dataIndex : 'c_13190500',
				width : 150,
				align : 'right',
				sortable : true

			}, {
				header : "C_14030100",
				dataIndex : 'c_14030100',
				width : 150,
				align : 'right',
				sortable : true

			}, {
				header : "C_13533200",
				dataIndex : 'c_13533200',
				width : 150,
				align : 'right'

			}, {
				header : "C_13720100",
				dataIndex : 'c_13720100',
				width : 150,
				align : 'right'

			}, {
				header : "C_14030200",
				dataIndex : 'c_14030200',
				width : 150,
				align : 'right'

			}, {
				header : "c_78000305",
				dataIndex : 'c_78000305',
				width : 150,
				align : 'right'

			}, {
				header : "c_78000306",
				dataIndex : 'c_78000306',
				width : 150,
				align : 'right'

			}, {
				header : "c_53050001",
				dataIndex : 'c_53050001',
				width : 150,
				align : 'right'

			}, {
				header : "c_24030701",
				dataIndex : 'c_24030701',
				width : 150,
				align : 'right'

			}, {
				header : "c_63014000",
				dataIndex : 'c_63014000',
				width : 150,
				align : 'right'

			}, {
				header : "c_53050002",
				dataIndex : 'c_53050002',
				width : 150,
				align : 'right'

			}, {
				header : "c_24030702",
				dataIndex : 'c_24030702',
				width : 150,
				align : 'right'

			}, {
				header : "c_62010000",
				dataIndex : 'c_62010000',
				width : 150,
				align : 'right'

			}, {
				header : "c_26010100",
				dataIndex : 'c_26010100',
				width : 150,
				align : 'right'

			} ],
			'root' : 'regs',
			'totalProperty' : 'numReg',
			'pagina' : true,
			'height' : 350,
			'width' : 1000,
			'editable' : true,
			'pageSize' : 20,
			'remoteSort' : false,
			'singleSelect' : false

		}
		grd = creaGrid(confGridJSON);
		grd.getStore().load( {
			params : params,
			buffered : true,
			callback : function(record, options, success) {
				grd.body.unmask();

			}
		});
		grd.render('panel');
		grd.body.mask('Abriendo...');
	} else {
		params = getParameter('fillTable', true);

		grd.store.reload( {
			params : params,
			buffered : true,
			callback : function(record, options, success) {
				//iniciaMascara();
			//	windFact.show();
			grd.body.unmask();
		}
		});
		grd.body.mask('Abriendo...');
	}

}
/**
 * 
 * @return
 */
function getParameter(op) {
	return {
		'op' : op
	};
}

/**}
 * 
 */
function uploads() {
	if (validarCampo()) {
		document.forms[0].action = "asientosContablesCierre.do";//file.do  multiplefile.do
		document.getElementById("op").value = "fillGrid";
		document.forms[0].submit();
		mostrarMascara()
	}
}
/**
 * 
 */
function dynamicfiles() {
	var tbl = document.getElementById('tblSample');
	var lastRow = tbl.rows.length;
	var iteration = lastRow;
	var row = tbl.insertRow(lastRow - 2);

	// right cell
	var cellright = row.insertCell(0);

	// right cell
	var cellRight = row.insertCell(1);
	var el = document.createElement('input');
	el.type = 'file';
	el.size = 80;
	el.align = 'right';
	var values = lastRow - 1;
	//alert()
	var total = "formFile[" + values + "]";
	el.setAttribute('name', total);
	cellRight.appendChild(el);
	var cellRight1 = row.insertCell(2);
	var tt = "mime[" + values + "]";
	//	validarCampo(total);

}
function validarCampo() {
	var valida = false;
	var tbl = document.getElementById('tblSample');
	var lastRow = tbl.rows.length;
	if (lastRow == 2) {
		alert("Debes incertar un archivo.");
		return false;
	} else {
		var vfiles = document.getElementsByTagName("input");
		var posFile = 1;
		for ( var i = 0; i < vfiles.length; i++) {

			if (vfiles[i].type == "file") {
				if (vfiles[i].value != "") {
					return true;
				}
			}
		}
		alert("Debes seleccionar el archivo ")
	}
	return valida;
}

function jsEliminar(nombreArchivo,periodo){
		document.getElementById("op").value="eliminarCarga";
		document.getElementById("seleccionado").value=nombreArchivo; 			
		document.getElementById("periodo").value=periodo;
		document.forms[0].submit();
		mostrarMascara()
	}

</script>
</head>
<body onload="iniciaMascara();">
	<br>
	<botonTag:maskCobran />
	<html:form action="/asientosContablesCierre" method="post" enctype="multipart/form-data">
		<table width="98%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					<bean:message key="ProcesoCierre.tituloprincipal" />
				</td>
			</tr>
			<tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="error">
							<bean:write name="error" filter="false" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" filter="false" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>

			<tr>
				<td>
					&nbsp;
				</td>
			</tr>
		</table>
		<center>
			<table width="98%" border="1" cellpadding="0" cellspacing="0" id="identificador" align="center">
				<tr>
					<td align="center" style="overflow:auto">
						<display:table uid="archivosTxt" id="archivo"  
								name="siafaForm.listaCiere"    								
								pagesize="40" 
								class="EstiloFM"  style="Width: 100%;"
								requestURI="/asientosContablesCierre.do">
								<display:column title="Eliminar" headerClass="hd1IAction" style="Width:50px text-align: center;">
							    	<html:link href="javaScript:jsEliminar('${archivo.nombreArchivo}',${archivo.periodo});">
							    		<img src="<%=request.getContextPath()%>/media/images/eliminar.png" alt="Eliminar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>
							    	</html:link>
							    </display:column>								
							    <display:column title="Nombre Archivo" style="Width:250px; text-align: left;">
							    	<nested:write name="archivo" property="nombreArchivo" />
							    </display:column>
							    <display:column title=" Periodo " style="Width:70px; text-align: center;">
							    	<nested:write name="archivo" property="periodo" />
							    </display:column>
							    <display:column title="No. Registros" style="Width:70px; text-align: center;">
							    	<nested:write name="archivo" property="registros" />
							    </display:column>
							    <display:column title=" 13120200 " style="Width:100px; text-align: right;" total="true">
							    	<nested:write name="archivo" property="c_13120200" format="###,##0.00" />
							    </display:column>
							    <display:column title=" 13190800 " style="Width:100px; text-align: right;">
							    	<nested:write name="archivo" property="c_13190800" format="###,##0.00" />
							    </display:column>
							    <display:column title=" 14030002 " style="Width:100px; text-align: right;">
							    	<nested:write name="archivo" property="c_14030002" format="###,##0.00" />
							    </display:column>
							    <display:column title=" 13120100 " style="Width:100px; text-align: right;">
							    	<nested:write name="archivo" property="c_13120100" format="###,##0.00" />
							    </display:column>
							    <display:column title=" 13190500 "  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_13190500" format="###,##0.00" />
							    </display:column>
							    <display:column title=" 14030100 "  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_14030100" format="###,##0.00" />
							    </display:column>
							    <display:column title="13533200"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_13533200" format="###,##0.00" />
							    </display:column>
							    <display:column title="13530300"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_13530300" format="###,##0.00" />
							    </display:column>
							    <display:column title="13720100"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_13720100" format="###,##0.00" />
							    </display:column>
							    <display:column title="14030200"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_14030200" format="###,##0.00" />
							    </display:column>
							    <display:column title="78000305"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_78000305" format="###,##0.00" />
							    </display:column>
							    <display:column title="78000306"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_78000306" format="###,##0.00" />
							    </display:column>
							    <display:column title="53050001"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_53050001" format="###,##0.00" />
							    </display:column>
							    <display:column title="24030701"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_24030701" format="###,##0.00" />
							    </display:column>
							    <display:column title="63014000"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_63014000" format="###,##0.00" />
							    </display:column>
							    <display:column title="53050002"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_53050002" format="###,##0.00" />
							    </display:column>
							    <display:column title="24030702"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_24030702" format="###,##0.00" />
							    </display:column>
							    <display:column title="62010000"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_62010000" format="###,##0.00" />
							    </display:column>
							    <display:column title="26010100"  style="Width:90px; text-align: right">
							    	<nested:write name="archivo" property="c_26010100" format="###,##0.00" />
							    </display:column>
							    
                  			</display:table>
					</td>
				</tr>
			</table>
			
			<table width="80%" border="0" cellspacing="0" cellpadding="0"
				align="center">
				<tr>
					<td height="30px">
						
					</td>
				</tr>				
				<tr>
					<td class="SubTit">
						<bean:message key="reporteSiafa.repCierre" />
					</td>
				</tr>
			</table>
		</center>
		<center>
			<table id='tblSample'>
				<tr>
					<td></td>
					<td align="center">
						<INPUT width="90px" type="button" onclick="dynamicfiles();" value="Seleccionar Archivos" class="botonCierre" />
					</td>
				</tr>
				<tr>
					<td></td>
					<td align="center">
						<INPUT type="button" id="rio" value="Cargar Archivo(s) "
							onclick="uploads();" class="botonCierre" />

					</td>
				</tr>
			</table>
		</center>
		<html:hidden property="op" styleId="op" value="fillGrid" />
		<html:hidden property="seleccionado" styleId="seleccionado"  />
		<html:hidden property="periodo" styleId="periodo"  />
	</html:form>
</body>
</html:html>

