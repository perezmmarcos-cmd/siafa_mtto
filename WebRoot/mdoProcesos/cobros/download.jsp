<% if (request.getParameter("file") != null){
    String filename = request.getParameter("file");
    String folder = request.getParameter("path").replace(".","\\");
    response.setContentType("application/octet-stream");
    response.setHeader("Content-Disposition","attachment; filename=\""   + filename + "\"");
    java.io.FileInputStream fileInputStream = new java.io.FileInputStream(folder+filename);
    int i;
    while ((i=fileInputStream.read()) != -1){
      out.write(i);
    }
    fileInputStream.close();
 }%>
