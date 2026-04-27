package cl.patrones.taller.u2.tienda.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import cl.patrones.taller.u2.bodegaje.domain.Producto;
import cl.patrones.taller.u2.bodegaje.domain.Stock;
import cl.patrones.taller.u2.bodegaje.service.BodegajeService;
import cl.patrones.taller.u2.catalogo.domain.Aviso;
import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.domain.Clasificacion;
import cl.patrones.taller.u2.catalogo.repository.ClasificacionRepository;
import cl.patrones.taller.u2.catalogo.service.CategoriaService;

@Controller
public class TiendaController {

	private BodegajeService bodegajeService;
	private CategoriaService categoriaService;

	public TiendaController(BodegajeService bodegajeService, CategoriaService categoriaService) {
		super();
		this.bodegajeService = bodegajeService;
		this.categoriaService = categoriaService;
	}

	@GetMapping("/")
	public String inicio(Model model) {
		List<Producto> productos = bodegajeService.getProductos();
		model.addAttribute("avisos", toAvisos(productos));
		return "inicio";
	}
		
	@GetMapping("/categoria/{categoriaId}/{slug}")
	public String categoria(
			@PathVariable(name = "categoriaId") Long categoriaId,
			@PathVariable(name = "slug") String slug,
			Model model
	) {
		Categoria cat = categoriaService.getCategoriaPorId(categoriaId).orElseThrow();
		List<String> skus = categoriaService.getSkusPorCategoria(categoriaId);
		List<Producto> productos = bodegajeService.getProductosBySku(skus.toArray(new String[0]));
		
		model.addAttribute("avisos", toAvisos(productos));
		model.addAttribute("categoria", cat);
		return "categoria";
	}

	private List<Aviso> toAvisos(List<Producto> productos) {
		return productos.stream().map(p -> {
			Categoria cat = categoriaService.getCategoriaPorSku(p.getSku()).orElse(null);
			int totalStock = p.getStocks().stream().mapToInt(Stock::getCantidad).sum();
			// Requisito Actividad 2: Calcular un 30% de utilidad sobre el costo
			long precioConUtilidad = Math.round(p.getCosto() * 1.3);
			return new Aviso(p.getId(), p.getSku(), p.getNombre(), precioConUtilidad, p.getImagen(), totalStock, cat);
		}).collect(Collectors.toList());
	}
	
	@GetMapping("/ingresar")
	public String login() {
		return "login";
	}
	
	@GetMapping("/ubicacion")
	public String ubicacion() {return "ubicacion";}
	
	@GetMapping("/contacto")
	public String contacto() {return "contacto";}
	
}
