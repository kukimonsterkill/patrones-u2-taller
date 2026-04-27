package cl.patrones.taller.u2.tienda.menu;

import java.util.List;

public class SimpleItemMenu implements ItemMenu {

    private String texto;
    private String enlace;

    public SimpleItemMenu(String texto, String enlace) {
        this.texto = texto;
        this.enlace = enlace;
    }

    @Override
    public String getTexto() {
        return texto;
    }

    @Override
    public String getSlug() {
        return "";
    }

    @Override
    public String getEnlace() {
        return enlace;
    }

    @Override
    public boolean tieneHijos() {
        return false;
    }

    @Override
    public List<? extends ItemMenu> getHijos() {
        return List.of();
    }
}
