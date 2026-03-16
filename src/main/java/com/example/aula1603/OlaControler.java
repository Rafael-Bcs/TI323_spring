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
	public String getMethodName(@PathVariable String nome){
		return "ola,Sr(a) " + nome + "!!";
	}
	
	
	// Maps to -> GET http://localhost:8080/api/search?name=someName
    // Maps to -> GET http://localhost:8080/search?name=someName
    @RequestMapping(value = "/search", method = RequestMethod.GET, params = {"name"})
    public String searchUserByName(@RequestParam("name") String name) {
        return "Searching for user with name: " + name;
    }

    // Maps to -> GET http://localhost:8080/api/pesquisa?name=someName
    // ou quando retirei a rota base api
    // Maps to -> GET http://localhost:8080/pesquisa?name=someName
    @GetMapping(value = "/pesquisa", params = {"name"})
    public String searchUserByName2(@RequestParam("name") String name) {
        return "Searching for user with name: " + name;
    }
}
