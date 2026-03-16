package com.example.aula1603;


import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class OlaControler {

	//tela na raiz
	@RequestMapping(method = RequestMethod.GET)
	public String ola(){
		return "Alo Mundo de TI...";
	}

	@GetMapping("/ola")
	public String getOla(){
		return "Ola para voce :)";
	}

	@GetMapping("/ola/{nome}")
	public String getMethodName(@PathVariable String param){
		return "ola,Sr(a) " + param + "!!";
	}
	
}
