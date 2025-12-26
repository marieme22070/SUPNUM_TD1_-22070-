package SOA.TD1.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.transport.http.MessageDispatcherServlet;

@Configuration
public class WsServletConfig {

    /**
     * Configuration du MessageDispatcherServlet pour Spring-WS 4.x
     * 
     * Note: En Spring-WS 4.x, setMessageFactory() n'existe plus.
     * La MessageFactory (SOAP 1.2) est configurée via WebServiceConfig
     * en surchargeant addInterceptors() et en utilisant un bean dédié.
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);

        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }
}
