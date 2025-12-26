# Guide de dépannage - Erreur de connexion MySQL

## Erreur : "Connection refused" / "Communications link failure"

Cette erreur indique que l'application Spring Boot ne peut pas se connecter à MySQL.

### Solutions possibles :

#### Solution 1 : Démarrer MySQL/XAMPP

1. **Ouvrir XAMPP Control Panel**
2. **Démarrer le service MySQL** (bouton "Start" à côté de MySQL)
3. **Vérifier que MySQL écoute sur le port 3306**

#### Solution 2 : Vérifier la configuration MySQL

Vérifiez dans `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/td1_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

- **Port MySQL** : Par défaut 3306. Si votre MySQL utilise un autre port, modifiez l'URL.
- **Mot de passe** : Si votre MySQL root a un mot de passe, ajoutez-le dans `spring.datasource.password=`
- **Nom de la base** : `td1_db` sera créée automatiquement si elle n'existe pas

#### Solution 3 : Utiliser H2 en mémoire (pour développement uniquement)

Si vous ne pouvez pas démarrer MySQL, vous pouvez utiliser H2 en mémoire :

1. **Lancer l'application avec le profil dev** :
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```
   
   Ou dans votre IDE, ajoutez dans les arguments VM :
   ```
   -Dspring.profiles.active=dev
   ```

2. **Accéder à la console H2** : http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:td1_db`
   - Username: `sa`
   - Password: (vide)

**Note** : Avec H2, les données seront perdues à chaque redémarrage de l'application.

#### Solution 4 : Vérifier que MySQL est accessible

Testez la connexion MySQL avec cette commande :
```bash
mysql -u root -p -h localhost -P 3306
```

### Vérification du dialecte Hibernate

Le dialecte MySQL est maintenant configuré explicitement dans `application.properties` :
```properties
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

Cela devrait résoudre l'erreur "Unable to determine Dialect without JDBC metadata".

### Après correction

Une fois MySQL démarré et accessible, relancez l'application Spring Boot. La base de données `td1_db` sera créée automatiquement et les tables seront générées grâce à `spring.jpa.hibernate.ddl-auto=update`.

