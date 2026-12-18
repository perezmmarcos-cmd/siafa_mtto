<% if (request.getParameter("file") != null){
    String filename = request.getParameter("file");
    String folder = request.getParameter("path").replace(".","\\");
    response.setContentType("application/octet-stream");

    String fecha = request.getParameter("fecha");
    String extension = request.getParameter("ext");
    String archivo= (fecha.length()==0 ? filename + extension : filename + "_" + fecha + extension);
    response.setHeader("Content-Disposition","attachment; filename=\""   + archivo +"\"");
    java.io.FileInputStream fileInputStream = new java.io.FileInputStream(folder+filename+extension);
    
    int i;
    while ((i=fileInputStream.read()) != -1){
      out.write(i);
    }
    fileInputStream.close();
 }%>
