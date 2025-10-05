public class Ordenador {
    private String documentoGuardar;
    private String pathDocumento;

    Ordenador(String documentoGuardarP, String pathDocumentoP){
        documentoGuardar = documentoGuardarP;
        pathDocumento = pathDocumentoP;
    }

    public void setDocumentoGuardar (String documentoNombre){
        documentoGuardar = documentoNombre;
    }

    public void setPathDocumento (String path){
        pathDocumento = path;
    }

    DiscoExterno disco = new DiscoExterno();

    public void guardarDocumento(){
        disco.guardarDocumento(documentoGuardar,pathDocumento);
    }

}
