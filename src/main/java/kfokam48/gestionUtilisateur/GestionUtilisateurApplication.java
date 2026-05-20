
package kfokam48.gestionUtilisateur;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GestionUtilisateurApplication {
    public static void main(String[] args) {
        SpringApplication.run(GestionUtilisateurApplication.class, args);
        System.out.println("🚀 Application démarrée sur: http://localhost:8080");
        System.out.println("📝 Swagger UI: http://localhost:8080/swagger-ui.html");
    }
}
