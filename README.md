📝 API de Gestion de Tâches (To-Do List)

API REST développée avec Spring Boot permettant de créer, consulter, mettre à jour et supprimer des tâches (CRUD complet), avec filtrage par statut.

🎯 Objectif

Permettre aux utilisateurs de gérer une liste de tâches via une API REST simple, documentée et facilement testable via Swagger.

✨ Fonctionnalités
✅ Créer une tâche avec un titre, une description et un statut (À FAIRE, EN_COURS, TERMINE)
✅ Lire toutes les tâches
✅ Filtrer les tâches par statut
✅ Mettre à jour une tâche (titre, description ou statut)
✅ Supprimer une tâche

Stack technique

Technologie	Usage
Spring Boot	Framework principal de l'API
Spring Data JPA	Accès et persistance des données
Lombok	Réduction du code boilerplate (getters/setters, constructeurs)
Swagger / OpenAPI	Documentation interactive de l'API
Base de données	(à préciser : H2 / PostgreSQL / MySQL selon config)
📋 Prérequis
Java 17+ (ou la version utilisée dans le projet)
Maven 3.6+
Une base de données (PostgreSQL)


Installation et lancement
1. Cloner le projet
bash
git clone https://github.com/destin23-pro/UserManagement.git
cd UserManagement
2. Configurer la base de données

Modifier le fichier src/main/resources/application.properties (ou .yml) avec vos identifiants :

properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todo_db
spring.datasource.username=votre_utilisateur
spring.datasource.password=votre_mot_de_passe
spring.jpa.hibernate.ddl-auto=update
3. Lancer l'application

Avec Maven :

bash
./mvnw spring-boot:run

Ou en construisant le .jar :

bash
./mvnw clean package
java -jar target/nom-du-projet-0.0.1-SNAPSHOT.jar
4. (Optionnel) Lancer avec Docker


Une fois l'application démarrée, la documentation interactive est disponible ici :

 http://localhost:8080/swagger-ui.html

(ou http://localhost:8080/swagger-ui/index.html selon la version de Springfox/Springdoc utilisée)

Endpoints principaux

Méthode	Endpoint	Description
POST	/api/tasks	Créer une nouvelle tâche
GET	/api/tasks	Récupérer toutes les tâches
GET	/api/tasks?status=EN_COURS	Filtrer les tâches par statut
GET	/api/tasks/{id}	Récupérer une tâche par son ID
PUT	/api/tasks/{id}	Mettre à jour une tâche
DELETE	/api/tasks/{id}	Supprimer une tâche

Exemple de requête

Créer une tâche

json
POST /api/tasks
Content-Type: application/json

{
  "titre": "Préparer la présentation",
  "description": "Finaliser les slides pour la réunion de lundi",
  "statut": "A_FAIRE"
}
🧪 Tests
bash
./mvnw test
