package cl.patrones.taller.u2.tienda.adapter;

import java.util.List;
import java.util.stream.Collectors;

import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.tienda.menu.ItemMenu;
import cl.patrones.taller.u2.tienda.menu.util.Slugger;

public class CategoriaAdapter implements ItemMenu {

	private Categoria categoria;
	private List<Categoria> todas;

	public CategoriaAdapter(Categoria categoria, List<Categoria> todas) {
		super();
		this.categoria = categoria;
		this.todas = todas;
	}

	@Override
	public String getTexto() {
		return categoria.getNombre();
	}

	@Override
	public String getSlug() {
		return Slugger.toSlug(categoria.getNombre());
	}

	@Override
	public String getEnlace() {
		return String.format("/categoria/%d/%s", categoria.getId(), getSlug());
	}

	@Override
	public boolean tieneHijos() {
		return todas.stream().anyMatch(c -> c.getPadre() != null && c.getPadre().getId().equals(categoria.getId()));
	}

	@Override
	public List<? extends ItemMenu> getHijos() {
		return todas.stream()
				.filter(c -> c.getPadre() != null && c.getPadre().getId().equals(categoria.getId()))
				.map(c -> new CategoriaAdapter(c, todas))
				.collect(Collectors.toList());
	}

}
