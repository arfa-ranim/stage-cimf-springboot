package com.example.demo;

/*
============================================================
IMPORT DES CLASSES SPRING
============================================================
*/
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
============================================================
@SpringBootApplication - L'ANNOTATION MAGIQUE
============================================================
Cette annotation fait TOUT à la fois:
1. @Configuration : indique que cette classe contient des configs
2. @EnableAutoConfiguration : active la configuration automatique
3. @ComponentScan : scanne tous les packages pour trouver:
   - @RestController, @Service, @Repository, @Component, etc.
   
SANS @SpringBootApplication, l'application ne démarre pas !
============================================================
*/
@SpringBootApplication
public class DemoApplication {

    /*
    ============================================================
    MAIN - MÉTHODE PRINCIPALE
    ============================================================
    C'est le point d'entrée de l'application Java.
    Quand on exécute "mvn spring-boot:run", c'est cette méthode
    qui est appelée en premier.
    
    SpringApplication.run() :
    - Démarre le serveur Tomcat embarqué
    - Charge toutes les configurations
    - Crée les beans Spring
    - Lance l'application
    ============================================================
    */
    public static void main(String[] args) {
        // Démarrer l'application Spring Boot
        SpringApplication.run(DemoApplication.class, args);
        // args = les arguments de la ligne de commande
        // (généralement vides)
    }

}