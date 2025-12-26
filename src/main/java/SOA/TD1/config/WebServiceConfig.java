package SOA.TD1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.soap.SoapVersion;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

/**
 * Configuration principale des Web Services SOAP avec Spring-WS 4.x
 * 
 * Cette configuration utilise SOAP 1.2 comme version du protocole.
 */
@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    /**
     * Factory pour les messages SOAP 1.2
     * 
     * En Spring-WS 4.x, cette factory est automatiquement utilisée
     * par le framework sans besoin de setMessageFactory().
     */
    @Bean
    public SaajSoapMessageFactory messageFactory() {
        SaajSoapMessageFactory messageFactory = new SaajSoapMessageFactory();
        messageFactory.setSoapVersion(SoapVersion.SOAP_12);
        return messageFactory;
    }

    /**
     * Définition WSDL 1.1 pour le service de gestion des serveurs
     */
    @Bean(name = "serveurs")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema serveursSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("ServeursPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://soa.td1.com/serveurs");
        wsdl11Definition.setSchema(serveursSchema);
        return wsdl11Definition;
    }

    /**
     * Schéma XSD définissant la structure des messages SOAP
     */
    @Bean
    public XsdSchema serveursSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/serveurs.xsd"));
    }
}
