package com.example.demo;

/*
============================================================
IMPORT DES ANNOTATIONS SPRING WEB
============================================================
*/
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/*  
============================================================
@RestController - CONTROLEUR REST
============================================================
@RestController = @Controller + @ResponseBody
- Indique que cette classe gère les requêtes HTTP
- Toutes les méthodes retournent directement des données
- (pas de vue JSP/Thymeleaf, juste des données brutes)
============================================================
*/
@RestController
public class HelloController {

    /*
    ============================================================
    @GetMapping("/") - ROUTE HTTP GET
    ============================================================
    @GetMapping("/") : Mappe la méthode à la route "/"
    - Quand on visite http://localhost:2006/
    - Cette méthode est appelée
    - Elle retourne une chaîne de caractères
    - Le navigateur affiche "Bonjour Spring Boot !"
    ============================================================
    */
    @GetMapping("/")
    public String home() {
        // Cette méthode est exécutée quand on visite la racine du site
        return "Bonjour Spring Boot !";
    }

    /*
    ============================================================
    EXEMPLE D'AUTRE ROUTE POSSIBLE
    ============================================================
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World!";
    }
    
    On pourrait accéder à cette route via: http://localhost:2006/hello
    ============================================================
    */
}