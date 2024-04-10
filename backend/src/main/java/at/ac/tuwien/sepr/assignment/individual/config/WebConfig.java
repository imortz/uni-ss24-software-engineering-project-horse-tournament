package at.ac.tuwien.sepr.assignment.individual.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * This configuration is active for profiles other than 'prod' to disable CORS, which is helpful during development but not recommended for production.
 */
@Profile("!prod")
@Configuration
public class WebConfig implements WebMvcConfigurer {

  /**
   * Constructor for WebConfig
   */
  public WebConfig() {

  }
  /**
   * Method to configure CORS mappings for the application.
   * This method allows all origins and all HTTP methods for CORS requests.
   *
   * @param registry The CorsRegistry instance used to configure CORS mappings.
   */
  @Override
  public void addCorsMappings(CorsRegistry registry) {
    registry.addMapping("/**").allowedMethods("GET", "POST", "OPTIONS", "HEAD", "DELETE", "PUT", "PATCH");
  }
}

