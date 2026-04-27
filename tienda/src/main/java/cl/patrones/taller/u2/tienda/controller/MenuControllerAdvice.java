package cl.patrones.taller.u2.tienda.controller;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.service.CategoriaService;
import cl.patrones.taller.u2.tienda.adapter.CategoriaAdapter;
import cl.patrones.taller.u2.tienda.menu.ItemMenu;
import cl.patrones.taller.u2.tienda.menu.SimpleItemMenu;

@ControllerAdvice
public class MenuControllerAdvice {

	private CategoriaService categoriaService;

	public MenuControllerAdvice(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}

	@ModelAttribute("menu")
	public List<ItemMenu> menu() {
		List<ItemMenu> menu = new ArrayList<>();
		
		// 1. Inicio
		menu.add(new SimpleItemMenu("Inicio", "/"));
		
		// 2. Categorías (Raíz del árbol)
		List<Categoria> todas = categoriaService.getCategorias();
		List<ItemMenu> subCategorias = todas.stream()
				.filter(c -> c.getPadre() == null)
				.map(c -> new CategoriaAdapter(c, todas))
				.collect(Collectors.toList());
		
		// Creamos un item padre "Categorías" que contiene las categorías de la DB
		SimpleItemMenu catPadre = new SimpleItemMenu("Categorías", "/categoria") {
			@Override
			public boolean tieneHijos() { return !subCategorias.isEmpty(); }
			@Override
			public List<? extends ItemMenu> getHijos() { return subCategorias; }
		};
		menu.add(catPadre);
		
		// 3. Ubicación
		menu.add(new SimpleItemMenu("Ubicación", "/ubicacion"));
		
		// 4. Contacto
		menu.add(new SimpleItemMenu("Contacto", "/contacto"));
		
		return menu;
	}
	
}
