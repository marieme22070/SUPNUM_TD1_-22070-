package SOA.TD1.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion des Serveurs - Architecture SOA Multi-Services")
                        .version("1.0.0")
                        .description(
                                """
                                        ## Architecture complète de gestion des serveurs

                                        Cette API expose plusieurs services pour gérer des serveurs avec différentes architectures :

                                        ### Services disponibles

                                        1. **Service REST Principal** (`/api/serveurs`)
                                           - Accès direct à la base de données via JPA
                                           - CRUD complet sur les serveurs

                                        2. **Service SOAP** (`/ws`)
                                           - Interface SOAP/XML
                                           - WSDL disponible à `/ws/serveurs.wsdl`
                                           - Namespace : `http://soa.td1.com/serveurs`

                                        3. **Middle-Service** (`/api/middle/serveurs`)
                                           - API REST qui consomme le service SOAP
                                           - Conversion JSON ↔ XML automatique

                                        4. **Service Consommateur** (`/api/consommateur/serveurs`)
                                           - API REST qui consomme le Middle-Service
                                           - Chaîne complète : REST → REST → SOAP → REST → DB

                                        ### Formats supportés
                                        - **REST** : JSON (application/json)
                                        - **SOAP** : XML (text/xml)

                                        ### Règles métier
                                        - Nom unique par serveur
                                        - Serveurs créés avec statut 'arrêté' (false)
                                        - Suppression possible uniquement si serveur arrêté

                                        ### Documentation
                                        - Guide complet : `CONTRATS_COMMUNICATION_COMPLETS.md`
                                        - Référence rapide : `GUIDE_REFERENCE_RAPIDE.md`
                                        """)
                        .contact(new Contact()
                                .name("Support API - SOA TD1")
                                .email("support@soa-td1.com")
                                .url("http://localhost:8080"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .addServersItem(new io.swagger.v3.oas.models.servers.Server()
                        .url("http://localhost:8080")
                        .description("Serveur de développement local"))
                .externalDocs(new io.swagger.v3.oas.models.ExternalDocumentation()
                        .description("Documentation complète des contrats de communication")
                        .url("http://localhost:8080/CONTRATS_COMMUNICATION_COMPLETS.md"));
    }
}
