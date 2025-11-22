package ro.emanuel.controller;

import java.sql.SQLException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import ro.emanuel.dao.PatDAO;
import ro.emanuel.pojo.Pat;

@Controller
public class PatController {

	@GetMapping("/pat")
	public ModelAndView detaliiPat(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Pat pat = PatDAO.getPatById(id);

		if (pat != null) {
			map.put("x", pat);
			return new ModelAndView("pat", map);  // Changed from "pat.jsp"
		}

		map.put("errMsg", "Patul cu id-ul " + id + " nu a fost gasit");

		return new ModelAndView("error", map);  // Changed from "error.jsp"
	}

	@GetMapping("/create")
	public ModelAndView createPat() {
		ModelMap map = new ModelMap();
		Pat p = new Pat();
		map.put("obj", p);

		return new ModelAndView("create", map);
	}

	@PostMapping("/create")
	public ModelAndView createPat(@ModelAttribute Pat x) throws ClassNotFoundException, SQLException {
		PatDAO.create(x);

		return new ModelAndView("redirect:/pat?id=" + x.getId());
	}

}