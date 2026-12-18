<?php
/*
formmail.php v20060508
*/

// Verifica procedencia de la solicitud para evitar uso SPAM
$flgerr = 0;
$domval = array('iss.com.mx','finanmadrid.com.mx');

$recipientpost = $HTTP_POST_VARS["recipient"];	// obtiene recipient
$recipients = split(',',$recipientpost);

$numrec = count($recipients);

for ($i=0; $i<$numrec; $i++) {

  $dominio = split('@',$recipients[$i]);

  if (!in_array($dominio[1], $domval)) {

    $flgerr = 1;
    break;
  }
}


if ($flgerr == 0) { // ENVIAR CORREO




$fecha = getdate();
$fechastr = $fecha["year"] . "-" . $fecha["mon"] . "-" . $fecha["mday"] . " " . $fecha["hours"] . ":" . $fecha["minutes"];

$mensaje = "A continuación datos enviados desde forma de ¡Estrena YA! [$fechastr]
---------------------------------------------------------------------------

";

$varsno = array('onLoad','subject','recipient','redirect');

$vars = array_keys($HTTP_POST_VARS);
// $vars = array_reverse($vars);

// obtiene variables en forma

foreach($vars as $var) {

  if (!in_array($var,$varsno)) {

if ($var == 'NOMBRE') {
$mensaje .= "CONTRATANTE
-----------
";

}

if ($var == 'RAMO') {
$mensaje .= "VEHICULO
-----------
";

}


    $val = $HTTP_POST_VARS["$var"];
    $mensaje .= "$var : $val

";

  }
  
}

$mensaje .= "
---------------------------------------------------------------------------";


$subject = $HTTP_POST_VARS["subject"];		// obtiene subject
$email = $HTTP_POST_VARS["email"];		// obtiene email de usuario
$redirect = trim($HTTP_POST_VARS["redirect"]);		// obtiene redirect


if ($redirect == '') { die("ERROR"); } 

for ($i=0; $i<$numrec; $i++) {

  $recipient = $recipients[$i];
  mail($recipient,$subject,$mensaje,"From: webmaster@finanmadrid.com.mx");

}


header("Location: $redirect");


}
else {

  die("ERROR 415");

}

?>

