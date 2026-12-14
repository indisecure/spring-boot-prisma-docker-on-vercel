package mongo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller     
public class TVController {
	@Autowired
	private TelevisionService service;

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password, HttpSession session,
			Model model,@Value("${spring.application.username}") String user_name,@Value("${spring.application.password}") String  user_password) {
		if (user_name.equals(username) &&user_password.equals(password)) {
			session.setAttribute("user", username);
			return "redirect:/televisions";
		}
		model.addAttribute("error", "Invalid login");
		return "login";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}

	@GetMapping("/televisions")  
	public String listStudents(HttpSession session, Model model) {
		if (session.getAttribute("user") == null) {
			return "redirect:/login";
		}
		model.addAttribute("data", service.findAll());
		return "televisions";
	}

	@GetMapping("/televisions/new")
	public String showNewStudentForm(Model model) {
		model.addAttribute("television", new Television());
		return "new_television";
	}

	@GetMapping("/televisions/edit/{id}")
	public String showEditLaptopForm(@PathVariable("id") int id, Model model) {
		Television television = service.findById(id);
		model.addAttribute("television", television);
		return "edit_television";
	}

	@PostMapping("/televisions")  
	public String saveLaptop(@ModelAttribute Television television) {
		service.save(television);
		return "redirect:/televisions";
	}
	@GetMapping("/televisions/{id}/delete")
	public String deleteLaptop(@PathVariable("id") int id) {
		service.deleteById(id);
		return "redirect:/televisions";
	}

}