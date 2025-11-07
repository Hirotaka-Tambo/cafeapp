package com.example.cafeapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.cafeapp.entity.Product;
import com.example.cafeapp.repository.ProductRepository;

@Controller
@RequestMapping("/admin/products") // 管理者向け商品管理
public class ProductController {

	@Autowired // 
	private ProductRepository productRepository;

	// 商品一覧表示
	@GetMapping
	public String listProducts(Model model) {
		List<Product> products = productRepository.findAll();
		model.addAttribute("products", products);

		return "admin/product_list";
	}

	// 新規商品登録のフォームを表示する
	@GetMapping("/new")
	public String showProductForm(Model model) {
		model.addAttribute("product", new Product());

		return "admin/product_form";
	}

	// 商品登録・更新処理
	@PostMapping("/save")
	public String saveProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
		productRepository.save(product);
		redirectAttributes.addFlashAttribute("message", "商品が正常に保存されました!");

		return "redirect:/admin/products";
	}

	// 商品編集フォームを表示
	@GetMapping("/{id}/edit")
	public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
		Optional<Product> product = productRepository.findById(id);
		if (product.isPresent()) {
			model.addAttribute("product", product.get());

			return "admin/product_form";
		} else {
			redirectAttributes.addFlashAttribute("errorMessage", "商品が見つかりませんでした");

			return "redirect:/dmin/products";
		}
	}

	// 商品削除処理
	@GetMapping("/{id}/delete")
	public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		if (productRepository.existsById(id)) {
			productRepository.deleteById(id);
			redirectAttributes.addFlashAttribute("message", "商品が正常に削除されました");
		} else {
			redirectAttributes.addFlashAttribute("erroeMessage", "商品が見つかりませんでした");
		}
		return "redirect:/admin/products";
	}

}
