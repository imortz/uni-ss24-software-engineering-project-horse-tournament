package at.ac.tuwien.sepr.assignment.individual.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Configuration class for registering a logging filter.
 */
@Configuration
public class LogConfiguration {

  /**
   * Constructs a new LogConfiguration instance.
   */
  public LogConfiguration() {
  }

  /**
   * Registers a logging filter bean to intercept incoming requests and log them.
   *
   * @return FilterRegistrationBean a FilterRegistrationBean instance configured with the logging filter
   */
  @Bean
  public FilterRegistrationBean<OncePerRequestFilter> logFilter() {
    var reg = new FilterRegistrationBean<OncePerRequestFilter>(new LogFilter());
    reg.addUrlPatterns("/*");
    reg.setName("logFilter");
    reg.setOrder(Ordered.LOWEST_PRECEDENCE);
    return reg;
  }
}
