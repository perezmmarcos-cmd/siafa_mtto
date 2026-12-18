var response = null
var output = null

function prompt2(promptpicture, prompttitle, message, sendto) {
          promptbox = document.createElement('div');
        promptbox.setAttribute ('id' , 'prompt')
        document.getElementsByTagName('body')[0].appendChild(promptbox)
        promptbox = eval("document.getElementById('prompt').style")
        promptbox.position = 'absolute'
        var izq = (screen.width-210)/2 + 100;		//ancho de la pantalla - ancho del popup / 2
        var arr = (screen.height-257)/2;	//alto de la pantalla - alta del popup / 2
        promptbox.top = 00
        promptbox.left = izq
        promptbox.width = 120
        promptbox.border = 'outset 1 #bbbbbb'
        document.getElementById('prompt').innerHTML = "<table cellspacing='0' cellpadding='0' border='0' width='100%'><tr valign='middle'><td width='22' height='22' style='text-indent:2;' class='titlebar'><img src='" + promptpicture + "' height='18' width='24'></td><td class='titlebar'>" + prompttitle + "</td></tr></table>"
        document.getElementById('prompt').innerHTML = document.getElementById('prompt').innerHTML + "<table cellspacing='0' cellpadding='0' border='0' width='100%' class='promptbox'><tr><td>" + message + "</td></tr><tr><td><input type='password' maxlength='10' id='promptbox' onblur='this.focus()' class='promptbox'></td></tr><tr><td align='right'><input type='button' class='prompt' value='Aceptar' onMouseOver='this.style.border=\"1 outset #dddddd\"' onMouseOut='this.style.border=\"1 solid transparent\"' onClick='" + sendto + "(document.getElementById(\"promptbox\").value); document.getElementsByTagName(\"body\")[0].removeChild(document.getElementById(\"prompt\"))'> <input type='button' class='prompt' value='Cancelar' onMouseOver='this.style.border=\"1 outset transparent\"' onMouseOut='this.style.border=\"1 solid transparent\"' onClick='" + sendto + "(\"\"); document.getElementsByTagName(\"body\")[0].removeChild(document.getElementById(\"prompt\"))'></td></tr></table>"
        document.getElementById("promptbox").focus()
}

function myfunction(value) {
        if(value.length<=0)
            return false;
        else
                output.value=value;
}


function callPrompt(titulo, mensaje, out ){

          if(out == null || out == "") return;
          output = out;
        prompt2('./images/llave.gif', titulo ,mensaje, 'myfunction');

}

/*
<input type="button" value='show prompt' onClick="callPrompt()"> </CENTER>
*/
