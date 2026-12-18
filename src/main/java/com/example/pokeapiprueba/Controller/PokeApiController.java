
package com.example.pokeapiprueba.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

@Controller
public class PokeApiController {
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    @GetMapping("/pokemon")
    public String pokemon(){
        return "ConsumoPokeApi";
    }
    
    @GetMapping("/api/pokemon/{param}")
    @ResponseBody
    public String obtenerPokemon(@PathVariable String param){
        String url = "https://pokeapi.co/api/v2/pokemon/" + param.toLowerCase();
        return restTemplate.getForObject(url, String.class);
    }
    
}
