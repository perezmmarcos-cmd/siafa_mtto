<?php

/* Enviar info */


$accion = trim($HTTP_GET_VARS["accion"]);	


switch($accion):
case 'GRACIAS':

  $html = "<html>
<title>Información</title>
<body bgcolor='#ffffff'>

<table width=100% cellpadding=2 cellspacing=0 border=0>
<tr>
<td><font style='color: #000000; font-family: Arial; font-size: 20'>!Estrena YA!</font></td>
<td align='right'><img border=0 src='logoiss.gif'></td>
</tr>
</table>

<font style='color: #000000; font-family: Arial; font-size: 14'>

Su datos han sido recibidos.<br>
Gracias
<br><br>


<table width=300 cellpadding=0 cellspacing=0 border=0>
<tr>
<td align='left'><input type='button' value='Cerrar' onClick='self.close();' style='font-family:  Arial;font-size: 12px;'></td>
</tr>
</table>


</body>
</html>
";

break;

default:

  $html = "<html>
<head>


<title>Información</title>
</head>
<body bgcolor='#ffffff'>

<table width=100% cellpadding=2 cellspacing=0 border=0>
<tr>
<td><font style='color: #000000; font-family: Arial; font-size: 20'>Datos Contratante</font></td>
<td align='right'><img border=0 src='logoiss.gif'></td>
</tr>
</table>

<font style='color: #000000; font-family: Arial; font-size: 14'>
<form name='datos' action='formmail.php' method='POST'>

Nombre(s):<br>
<input type='text' name='NOMBRE' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>

Apellidos:<br>
<input type='text' name='APELLIDOS' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>

Teléfono:<br>
<input type='text' name='TELEFONO' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>


Email:<br>
<input type='text' name='email' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>

Dirección:<br>
<textarea name='DIRECCION' style='font-family:  Arial;font-size: 12px; width:300px; height:100;'></textarea>
<br><br>


<table width=100% cellpadding=2 cellspacing=0 border=0>
<tr>
<td><font style='color: #000000; font-family: Arial; font-size: 20'>Datos del Vehículo</font></td>
<td align='right'></td>
</tr>
</table>



Ramo:<br>
<input type='text' name='RAMO' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>

Año:<br>
<input type='text' name='ANIO' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>

Marca:<br>
<input type='text' name='MARCA' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>


Modelo:<br>
<input type='text' name='MODELO' style='font-family:  Arial;font-size: 12px; width:300px;'>
<br><br>



<table width=300 cellpadding=0 cellspacing=0 border=0>
<tr>
<td align='left'><input type='submit' value='Enviar' style='font-family:  Arial;font-size: 12px;'></td>
</tr>
</table>


<!--<input type='hidden' name='recipient' value='lmrc@iss.com.mx'>-->
<input type='hidden' name='recipient' value='info@finanmadrid.com.mx'>-->
<input type='hidden' name='subject' value='WWW FinanMadrid: ESTRENA'>
<input type='hidden' name='redirect' value='info.php?accion=GRACIAS'>

</form>

</body>
</html>
";

break;
endswitch;





echo $html;
?>
