/** x: lista de accesorios financiados del form*/
function jsPagosx(tpagos)
{
	var vz = new Array();
	if(tpagos == undefined)
		return vz;
	var ipg = 0;
	for(ir=0; ir<tpagos.rows.length; ir++)
	{
		for(ie=0;ie<tpagos.rows[ir].cells[2].childNodes.length;ie++)
		{
			if(tpagos.rows[ir].cells[2].childNodes[ie].name != undefined )
			{
				vz[ipg++] = strQuitaComas(tpagos.rows[ir].cells[2].childNodes[ie].value);
			}
		}
	}
	return vz;
}
function jsBorraPago(tpagos, numPago)
{
	var vz = new Array();
	if(tpagos == undefined)
		return vz;
	var ipg = 0;
	for(ir=0; ir<tpagos.rows.length; ir++)
	{
		for(ie=0;ie<tpagos.rows[ir].cells[2].childNodes.length;ie++)
		{
			if(tpagos.rows[ir].cells[2].childNodes[ie].name != undefined )
			{
				if((numPago-1) ==ipg)
					tpagos.rows[ir].cells[2].childNodes[ie].value = "";
				ipg++;
			}
		}
	}
	return vz;
}

function jsSAMontox(acc, monto, x)
{
	for(ir=0; ir<x.rows.length; ir++)
	{
		for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)
		{
			if(x.rows[ir].cells[0].childNodes[ie].name != undefined )
			{
				idInx = x.rows[ir].cells[0].childNodes[ie].name.split(".");
				if(idInx.length > 1 && idInx[2]=="idAccesorioFinanciado" && x.rows[ir].cells[0].childNodes[ie].value * 1 == acc)
				{
					for(im=0;im<x.rows[ir].cells[1].childNodes.length;im++)
					{	
						if(x.rows[ir].cells[1].childNodes[im].name != undefined )
						{
							var em = x.rows[ir].cells[1].childNodes[im].name.split(".");
							if(em.length > 0 && em[1] == "monto" )
							{
								x.rows[ir].cells[1].childNodes[im].value = redondear(monto,2);
							}
						}
					}
				}
			}
		}
	}
}

function jsGAMontox(acc, x)
{
	for(ir=0; ir<x.rows.length; ir++)
	{
		for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)
		{
			if(x.rows[ir].cells[0].childNodes[ie].name != undefined )
			{
				idInx = x.rows[ir].cells[0].childNodes[ie].name.split(".");
				if(idInx.length > 1 && idInx[2]=="idAccesorioFinanciado" && x.rows[ir].cells[0].childNodes[ie].value * 1 == acc)
				{
					for(im=0;im<x.rows[ir].cells[1].childNodes.length;im++)
					{	
						if(x.rows[ir].cells[1].childNodes[im].name != undefined )
						{
							var em = x.rows[ir].cells[1].childNodes[im].name.split(".");
							if(em.length > 0 && em[1] == "monto" )
							{
								return x.rows[ir].cells[1].childNodes[im].value;
							}
						}
					}			
				}
			}
		}
	}
	return 0;	
}

function jsIsSFinan(ops)
{
	for(is=0;is<ops.length;is++)
	{
		if(ops[is].name != undefined )
		{
			var es = ops[is].name.split(".");
			if(es.length > 0 && es[1] == "finan")
			{
				if(ops[is].checked)
					return 0;
				return 1;
			}
		}
	}
	return 2;
}

function jsSAccesx(tp,x) //0 financiado, 1 cash
{
	var access = "";
	var ltp = 2;
	for(ir=0; ir<x.rows.length; ir++)
	{
		ltp = jsGTpPago(x.rows[ir].cells[0].childNodes, x.rows[ir].cells[2].childNodes);
		for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)
		{
			if(x.rows[ir].cells[0].childNodes[ie].name != undefined && 
				x.rows[ir].cells[0].childNodes[ie].name.indexOf("idAccesorioFinanciado") > -1  && ltp == tp)
			{	
				for(im=0;im<x.rows[ir].cells[1].childNodes.length;im++)
				{	
					if(x.rows[ir].cells[1].childNodes[im].name != undefined && 
						x.rows[ir].cells[1].childNodes[im].name.indexOf("monto") > -1 && x.rows[ir].cells[1].childNodes[im].value * 1 > 0)
					{
						access += "|" + x.rows[ir].cells[0].childNodes[ie].value + "-" + x.rows[ir].cells[1].childNodes[im].value;
					}
				}
			}
		}
	}
	if(access != "")
		return "access" + tp + "=" + access.substring(1);
	return access;
}

function jsIsFMonto(tfinan,ops)
{
	
	var an = tfinan.name.split(".");
	if(an.length > 1 && an[2] == "idTipoPago")
	{
		if(tfinan.value ==5 || tfinan.value ==3 || (tfinan.value ==1 && jsIsSFinan(ops) == 0))
			return 0;
		else if(tfinan.value ==2 || tfinan.value ==4 || (tfinan.value ==1 && jsIsSFinan(ops) == 1))
			return 1;
	}
	return 2;
}

function jsGTpPago(ops, asn)
{
	for(ie=0;ie<ops.length;ie++)
	{
		if(ops[ie].name != undefined && ops[ie].name.indexOf("idTipoPago")>-1) 
		{
			if(ops[ie].value ==5 || ops[ie].value ==3 || (ops[ie].value ==1 && jsIsSFinan(asn) == 0))
				return 0;
			else if(ops[ie].value ==2 || ops[ie].value ==4 || (ops[ie].value ==1 && jsIsSFinan(asn) == 1))
				return 1;
		}
	}
	return 2;
}

function jsSumMontosx(tp, x) //0 financiado, 1 cash
{
	var monto = 0;
	for(ir=0; ir<x.rows.length; ir++)
	{
		for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)
		{
			if(x.rows[ir].cells[0].childNodes[ie].name != undefined && 
				(jsIsFMonto(x.rows[ir].cells[0].childNodes[ie],x.rows[ir].cells[2].childNodes) == tp))
			{
				monto += jsGetMontoAcc(x.rows[ir].cells[1]);
			}
		}
	}
	return monto;
}

function jsGetMontoAcc(lstMonto)
{
	for(im=0;im<lstMonto.childNodes.length;im++)
	{	
		if(lstMonto.childNodes[im].name != undefined )
		{
			var em = lstMonto.childNodes[im].name.split(".");
			if(em.length > 0 && em[1] == "monto" )
			{
				return lstMonto.childNodes[im].value * 1;
			}
		}
	}
}

function jsTEMensualx(mensual, tpagos) //table extra month
{
	if(tpagos == undefined)
		return;
	for(ir=0; ir<tpagos.rows.length; ir++)
	{
		if(tpagos.rows[ir].cells.length<3)
			continue;
		for(ie=0;ie<tpagos.rows[ir].cells[2].childNodes.length;ie++)
		{
			if(tpagos.rows[ir].cells[2].childNodes[ie].name != undefined )
			{
				var vextra = strQuitaComas(tpagos.rows[ir].cells[2].childNodes[ie].value) *1 + mensual *1;
				tpagos.rows[ir].cells[3].innerHTML= strPonComas( vextra + "");
			}
		}
	}
}

function jsRstExtra()
{
	var tpagos = document.getElementById("tpagos");
	if(tpagos == undefined )
	{
		return;
	}
	for(ir=0; ir<tpagos.rows.length; ir++)
	{
		for(ie=0;ie<tpagos.rows[ir].cells[2].childNodes.length;ie++)
		{
			if(tpagos.rows[ir].cells[2].childNodes[ie].name != undefined )
			{
				tpagos.rows[ir].cells[2].childNodes[ie].value = 0;
			}
		}
	}
	var msp = document.getElementById("conPagos");
	if(msp != undefined )
		msp.value = 0;
	jsTEMensualx(0,tpagos);
	jsPonComasForm();
	jsVarianza();
	document.getElementById("lblExtraordinarios").innerHTML ="";
}
function jsAgregarMontoLlanta(excluye)
{
	jsQuitaComas();
	
	var montoLlanta = jsGAMontox(13, document.getElementById('acsFinan')) *1;
	
	if(montoLlanta > 0){
		if(excluye==true){
			jsSAMontox(13,0, document.getElementById('acsFinan'));
			jsSAMontox(11,0, document.getElementById('acsFinan'));
			jsCalMontos(1);
		}
		jsPonComasForm();
	}else{
		cotiza.buscarCostoLlanta(
				function(data)
		{
			if (data == null){
				jsPonComasForm();
				return;
			}
				
			if(isNaN(data[0])){
				
				frmOperaciones.montoLlantaRin.value = "$0.0";		
		 		jsSAMontox(13,"0", document.getElementById('acsFinan'));
				alert(data[0]);
				jsCalMontos(1);
				
				return;
			}
			jsSAMontox(11,0, document.getElementById('acsFinan'));
	 		jsSAMontox(13,data[1], document.getElementById('acsFinan'));
	 		jsCalMontos(1);
			jsPonComasForm();	
		});  		
	}
}
function jsAgregarMontoFunerario(excluye)
{
	jsQuitaComas();
	
	var montoFunerario = jsGAMontox(14, document.getElementById('acsFinan')) *1;
	var tipoPersona	= document.getElementById('tipoPersona').value*1;
	
	if(montoFunerario > 0){
		if(excluye==true){
			jsSAMontox(14,0, document.getElementById('acsFinan'));
			jsCalMontos(1);
		}
		jsPonComasForm();
	}else{
		if(tipoPersona!=1){
			jsSAMontox(14,0, document.getElementById('acsFinan'));
			jsCalMontos(1);
			alert("ACCESORIO NO APLICA PARA PERSONAS MORALES");
			return;
			
		}
		cotiza.buscarCostoFunerario(
				function(data)
		{
			if (data == null){
				jsPonComasForm();
				return;
			}
				
			if(isNaN(data[0])){
				
				//frmOperaciones.montoFunerario.value = "$0.0";		
		 		jsSAMontox(14,"0", document.getElementById('acsFinan'));
				alert(data[0]);
				jsCalMontos(1);
				
				return;
			}
	 		jsSAMontox(14,data[1], document.getElementById('acsFinan'));
	 		jsCalMontos(1);
			jsPonComasForm();	
		});  		
	}
}
function jsAgregarCarCover() {
		jsQuitaComas();
		var montoCarCover = jsGAMonto(15) * 1;

		if (montoCarCover == 0) {
			cotiza.buscarCostoCarCover(function(data) {
				if (data == null)
					return;
				jsQuitaComas();
				if (isNaN(data[0])) {
					jsSAMontox(15, "0", document
							.getElementById('acsFinan'));
					alert(data[0]);
					jsCalMontos(1);
					jsPonComasForm();
					return;
				}
				jsSAMontox(15, data[1], document
						.getElementById('acsFinan'));
				jsCalMontos(1);
				jsPonComasForm();
			});
		} else {
			jsSAMontox(15, "0", document.getElementById('acsFinan'));
			jsCalMontos();
			jsPonComasForm();
		}
	}
