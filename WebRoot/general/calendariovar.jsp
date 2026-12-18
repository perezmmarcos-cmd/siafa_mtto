<%@ page import="java.util.*" %>
<%

	String booRestringe = (String)request.getParameter("booRestringe");
	if(booRestringe == null)
		booRestringe = "false";

//        String value = (String) request.getParameter("value");
//        if(value == null)
//        	value = "2006";
%>
<html>
<head>
	<title>Calendario</title>
	<style>
	BODY {FONT-FAMILY: Verdana, Arial;
		FONT-SIZE: 8pt;
		TEXT-TRANSFORM: capitalize;}
	LEGEND{COLOR: black;
		FONT-FAMILY: Verdana, Arial, helvetica, sans-serif;
		FONT-SIZE: 8pt;
		FONT-WEIGHT: bolder;
		TEXT-TRANSFORM: none}
	TD {FONT-FAMILY: Arial, helvetica, sans-serif, Verdana;font-weight:bold;
		FONT-SIZE: 8pt}/*numeros dias*/
	TH {BACKGROUND-COLOR: #C72723;
		COLOR: white;
		FONT-FAMILY: Arial, Helvetica, sans-serif, Verdana;
		FONT-SIZE: 8pt}
	.TDBlanca{
		BACKGROUND-COLOR: white;
		BORDER-BOTTOM: outset;
		BORDER-LEFT: outset;
		BORDER-RIGHT: outset;
		BORDER-TOP: outset;
		FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
		FONT-SIZE: 8pt
		}
	.estilo1{
		FONT-FAMILY: Arial, Helvetica, sans-serif;
		FONT-SIZE: 8pt;
		FONT-STYLE: italic;
		TEXT-DECORATION: underline
		}
	INPUT{ FONT-FAMILY: Arial, Helvetica, sans-serif;
		FONT-SIZE: 8pt}
	SELECT
		{
		FONT-FAMILY: Arial, Helvetica, sans-serif;
			background-color: #AAAAAA;/*poner gris  checar*/
			font-weight:bold;
				color: #FFFFFF;
				FONT-SIZE: 8pt}
	.boton{WIDTH: 100px;
	 }
	A {	FONT-FAMILY: Arial, Helvetica, sans-serif;
		FONT-SIZE: 8pt;font-weight:bold;
		TEXT-DECORATION: none }
    a:link {COLOR: #dfdfdf}
	A:active {COLOR: #dfdfdf}
	A:visited{COLOR: #dfdfdf}
	A:hover  {COLOR: #dfdfdf;
			TEXT-DECORATION: underline
			}
	FIELDSET{
			PADDING-BOTTOM: 2px;
			PADDING-LEFT: 2px;
			PADDING-RIGHT: 2px;
			PADDING-TOP: 2px}
	.Gris {	BACKGROUND-COLOR: #dfdfdf;/*gris claro*/
		BORDER-BOTTOM: thin;
		BORDER-LEFT: thin;
		BORDER-RIGHT: thin;
		BORDER-TOP: thin
	}
	.Menu {	BACKGROUND-COLOR: #dfdfdf;/*gris claro*/
		BORDER-BOTTOM: #ffffff thin outset;
		BORDER-LEFT: #ffffff thin outset;
		BORDER-RIGHT: #ffffff thin outset;
		BORDER-TOP: #ffffff thin outset;
		TEXT-ALIGN: center }
	.regBusqueda { CURSOR: wait	}
	.Grid {	BACKGROUND-COLOR: #dfdfdf;/*gris claro*/
		BORDER-BOTTOM: thin;
		BORDER-LEFT: thin;
		BORDER-RIGHT: thin;
		BORDER-TOP: thin }
	</style>
<%
	Calendar cal = Calendar.getInstance();
	int intYear = cal.get( Calendar.YEAR  );
    int intMonth = cal.get( Calendar.MONTH )+1;
	int intDate = cal.get( Calendar.DAY_OF_MONTH );

%>
	<SCRIPT LANGUAGE=javascript>
	<!--
/*
window.moveTo (screen.width - 280,50);
window.focus();
window.open
*/
var strHTML;
var Inicio;
var Fin;
var intMes ;
var intAnno ;
var ArregloCalendario = new Array(); //'Almacena el orden de los dias para ser mostrado
var strFecha = new Date();
var strFechaHoy = new Date(); //la fecha actual
var strFechaSeleccionada = new Date();
var strFechaDefault = new Date();
var booRestringe = <%=booRestringe%>;
//var value = <//%=value%>;





intAnno = <%= intYear %>
intMes = <%= intMonth %>
intDia = <%= intDate %>






var intDiaSeleccionado= intDia;

function AsignaNuevaFecha()
{
	strFecha.setMonth(intMes-1);
	strFecha.setYear(intAnno);
	strFecha.setDate(1);
}

function CambiaStyleOn(pDiv)
{
//pDiv.style.color = "#C72723";
pDiv.style.background = "#aaaaaa";
}
function CambiaStyleOff(pDiv)
{
//pDiv.style.color = "black";
pDiv.style.background = "#dfdfdf";

}


function InicializaIniciofin(pRow)
	{

	 switch (Number(pRow))
		{
		case 1:
			{
			Inicio = 0;
			Fin    = 6;
			break;
			}
		case 2:
			{
			Inicio = 7;
			Fin    = 13;
			break;
			}
		case 3:
			{
			Inicio = 14;
			Fin    = 20;
			break;
			}
		case 4:
			{
			Inicio = 21;
			Fin    = 27;
			break;
			}
		case 5:
			{
			Inicio = 28;
			Fin    = 34;
			break;
			}
		case 6:
			{
			Inicio = 35;
			Fin    = 41;
			break;
			}
		}
}

function MuestraCalendario()
{
	/* Esta función genera el HTML del calendario para el mes y años seleccionado */
	AsignaNuevaFecha();
	DiainiMes = strFecha.getDay();
	IniContador();
	ActualizaArreglo();

	if (intDiaSeleccionado>intContador) intDiaSeleccionado = intContador;

	strHTML ="<TABLE BORDER=0 CELLSPACING=1 CELLPADDING=0 height=160 width=\"160\">";
	strHTML =strHTML + "<TR color=red><TH>D</TH><TH>L</TH><TH>M</TH><TH>M</TH><TH>J</TH><TH>V</TH><TH>S</TH></TR>"
	for (i=1;i<=6;i++)
		{
		InicializaIniciofin(i);

		strHTML = strHTML + "<TR bgcolor=#dfdfdf>";/*gris */
	    for(Col=Inicio;Col<=Fin;Col++)
			{

			strHTML = strHTML + "<TD ";
			if (isFinite(ArregloCalendario[Col]))
				{
				if (intDia==ArregloCalendario[Col])
					strHTML = strHTML +' style="background-color:#dfdfdf ';
					strHTML = strHTML +' style="text-color:red" ';
			    }
			strHTML = strHTML +'>';
			if (isFinite(ArregloCalendario[Col]))
				{
				strHTML = strHTML + '<input onmouseover="CambiaStyleOn(this);" onmouseout="CambiaStyleOff(this);"  style="width: 25px; height: 25px; cursor:hand; background-color: #dfdfdf;  BORDER-TOP-STYLE: none; BORDER-RIGHT-STYLE: none; BORDER-LEFT-STYLE: none; BORDER-BOTTOM-STYLE: none" type="button" onclick="Aceptar(this)" name="radioopt" value="'+ArregloCalendario[Col]+'" onClick="intDiaSeleccionado=this.value;" ';
				if (intDiaSeleccionado==ArregloCalendario[Col])
					{
					strHTML = strHTML + 'checked';
					}
				strHTML = strHTML + '>';
				}
			//strHTML = strHTML + ArregloCalendario[Col] + "</TD>";
			strHTML = strHTML + "</TD>";
		    }
		strHTML = strHTML + "</TR>";
	    }

	strHTML = strHTML + "</Table>";
	divCalendario.innerHTML = strHTML;
}

function IniContador()
	{
	/* Obtiene el numero de dias que tiene el mes */
	if ((intMes == 4 )||(intMes == 6) || (intMes == 9) || (intMes == 11))
		intContador = 30; //'Total de dias del mes
	else{
		if (intMes == 2 )
			{
			if ((intAnno % 4)==0 ) intContador = 29;
			else intContador = 28;
			}
		else intContador = 31;
		}
}

function ActualizaArreglo()
{
	for(i=0;i<=42;i++)
	    {
		ArregloCalendario[i] = '&nbsp;';
		}

	Dia=0;		//'Es el contador del dia
	TotaldeDias =(intContador + DiainiMes)-1;
	for (i=DiainiMes;i<=TotaldeDias;i++)
	    {
	    Dia = Dia + 1;
		ArregloCalendario[i]= Dia; //'Asigna el dia
		}

}
function Aceptar(boton)
{   /* Esta función regresa el string con la fecha seleccionada */
    //obtieneDiaSeleccionado();
	intDiaSeleccionado = boton.value
	var sData = dialogArguments;
	var year;

	if(strFecha.getYear()<=99) year = "19" + strFecha.getYear();
	else year = strFecha.getYear();
	var strDiaSeleccionado = "" + intDiaSeleccionado;
	var strMes = "" + (Number(strFecha.getMonth())+ 1);
	if (intDiaSeleccionado < 10) strDiaSeleccionado = "0" + intDiaSeleccionado;
	if ((Number(strFecha.getMonth())+1) < 10) strMes = "0" + (Number(strFecha.getMonth())+ 1);

	sData.strFecha = strDiaSeleccionado+"/"+(Number(strFecha.getMonth())+1)+"/"+year;
	sData.strFecha = strDiaSeleccionado+"/"+strMes+"/"+year;

	//FHE
	strFechaSeleccionada.setDate(strDiaSeleccionado);
	strFechaSeleccionada.setMonth(strMes-1);
	strFechaSeleccionada.setYear(year);
	if(!ComparaFecha(strFechaHoy,strFechaSeleccionada)){

		if(strFechaHoy.getYear()<=99) year = "19" + strFechaHoy.getYear();
		else year = strFechaHoy.getYear();
		strDiaSeleccionado = "" + <%= intDate %>;
		strMes = "" + (Number(strFechaHoy.getMonth())+ 1);
		if (intDiaSeleccionado < 10) strDiaSeleccionado = "0" + intDiaSeleccionado;
		if ((Number(strFechaHoy.getMonth())+ 1) < 10) strMes = "0" + (Number(strFechaHoy.getMonth())+ 1);

		sData.strFecha = strDiaSeleccionado+"/"+strMes+"/"+year;
		return;
	}
	window.close();
}

//FHE
function ComparaFecha(fechaActual, fecha1) {
			var msegActual = fechaActual.getTime();

			var msegFecha1 = fecha1.getTime();
			var Diferencia = msegActual - msegFecha1;
			Diferencia /= 86400000;
			if (Diferencia < 0) {
				Diferencia = Math.abs(Diferencia);
				if(booRestringe){
					if(Diferencia <= 30)
						return true;
					else
						return false;
				}
				else
					return true;
			}
			else {
				if (Diferencia !=0){
					return false;
				}

				else{
					return true;
				}
			}
}

function obtieneDiaSeleccionado()
{
	/* Recorre el arreglo de radio bottons para saber cual esta seleccionado */
	var objFormElements = document.frmCalendario.length;
	var objForm = document.frmCalendario;
	for(i=0;i<objFormElements;i++)
		{
		if(objForm.item(5).type=='radio')
			if(objForm.item(i).checked==true)
				{
				intDiaSeleccionado = objForm.item(i).value;
				}
		}
}

//-->
</SCRIPT>
</head>
<body leftmargin=0 topmargin=0 onload="MuestraCalendario();" UnLoad="window.returnValue='';">
<FORM name="frmCalendario">
<TABLE BORDER=0 CELLSPACING=0 CELLPADDING=0 width="160px">
	<tr><td width="60%" align="center">
		<SELECT name="Mes" onChange="intMes = this.value; MuestraCalendario();">
			<OPTION VALUE="1" <% if(intMonth == 1 ){%> Selected <% } %>>ENERO</OPTION>
			<OPTION VALUE="2" <% if (intMonth == 2 ){%> Selected <% } %>>FEBRERO</OPTION>
			<OPTION VALUE="3" <% if (intMonth == 3 ){%> Selected <% } %>>MARZO</OPTION>
			<OPTION VALUE="4" <% if (intMonth == 4 ){%> Selected <% } %>>ABRIL</OPTION>
			<OPTION VALUE="5" <% if (intMonth == 5 ){%> Selected <% } %>>MAYO</OPTION>
			<OPTION VALUE="6" <% if (intMonth == 6 ){%> Selected <% } %>>JUNIO</OPTION>
			<OPTION VALUE="7" <% if (intMonth == 7 ){%> Selected <% } %>>JULIO</OPTION>
			<OPTION VALUE="8" <% if (intMonth == 8 ){%> Selected <% } %>>AGOSTO</OPTION>
			<OPTION VALUE="9" <% if (intMonth == 9 ){%> Selected <% } %>>SEPTIEMBRE</OPTION>
			<OPTION VALUE="10" <% if (intMonth == 10 ){%> Selected <% } %>>OCTUBRE</OPTION>
			<OPTION VALUE="11" <% if (intMonth == 11 ){%> Selected <% } %>>NOVIEMBRE</OPTION>
			<OPTION VALUE="12" <% if (intMonth == 12 ){%> Selected <% } %>>DICIEMBRE</OPTION>
		</SELECT>
	    </td>
	    <td align="center" width="40%">
          <select name="Anno" onChange="intAnno = this.value; MuestraCalendario();" style="width:55px;">
            <%	int i;
				for(i = 2000;i <= 2006; i++){ %>
            <option value="<%= i%>" <% if( intYear == i ){%> selected <% }%>>
            <%= i%>
            </option>
            <% }%>
          </select></td>
	</tr>
	<tr>
		<TD COLSPAN="2" height="1px">
			<div id="divCalendario" ></div>
		</TD>
	</tr>
	<!--<tr>
		<TD align="right"><INPUT  class="Botones"  type="button" value=" Aceptar " name="cmdAceptar" onClick="Aceptar();"></TD>
		<TD align="left"><INPUT class="Botones" type="button" value="Cancelar" name="cmdCancelar" onClick="window.close();"></TD>
	<TR>-->
</TABLE>
</FORM>
</body>
</html>
