<?php
/*
Obtiene variables de forma flash
devuelve variable emailOK = 1
si se ejecuta proceso correctamente.

formaflash.php v20060327
*/


$domval = array('iss.com.mx','finanmadrid.com.mx');


// Verifica procedencia de la solicitud para evitar uso SPAM
$flgerr = 0;

$recipientpost = $HTTP_POST_VARS["recipient"];	// obtiene recipient
$recipients = split(',',$recipientpost);


$numrec = count($recipients);
$test = $recipients[0];



for ($i=0; $i<$numrec; $i++) {

  $dominio = substr(strstr($recipients[$i],'@'),1);

  if (!in_array($dominio, $domval)) {

    $flgerr = 1;
    break;
  }
}




if ($flgerr == 0) { // ENVIAR CORREO




$fecha = getdate();
$fechastr = $fecha["year"] . "-" . $fecha["mon"] . "-" . $fecha["mday"] . " " . $fecha["hours"] . ":" . $fecha["minutes"];

$mensaje = "A continuación datos enviados desde forma de contacto [$fechastr]
---------------------------------------------------------------------------

";

$varsno = array('onLoad','subject','recipient');

$vars = array_keys($HTTP_POST_VARS);
$vars = array_reverse($vars);

// obtiene variables en forma

foreach($vars as $var) {

  if (!in_array($var,$varsno)) {

    $val = $HTTP_POST_VARS["$var"];
    $mensaje .= "$var : $val

";

  }
  
}

$mensaje .= "
---------------------------------------------------------------------------";


$subject = $HTTP_POST_VARS["subject"];		// obtiene subject
$email = $HTTP_POST_VARS["email"];		// obtiene email de usuario




for ($i=0; $i<$numrec; $i++) {

  $recipient = $recipients[$i];
  mail($recipient,$subject,$mensaje,"From: $email");

}


# PRUEBA
mail('lmrc@iss.com.mx',$subject,$mensaje,"From: $email");

header("Content-type: text/plain");
echo "loginOK=1&";

}
else {

  header("Content-type: text/plain");
  echo "loginOK=0&";

}

?>

