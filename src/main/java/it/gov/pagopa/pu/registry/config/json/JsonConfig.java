package it.gov.pagopa.pu.registry.config.json;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.gov.pagopa.pu.registry.utils.Constants;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import tools.jackson.databind.JacksonModule;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Configuration
//@EnableSpringDataWebSupport To avoid if using spring data rest
public class JsonConfig {

  @Bean
  @Scope(BeanDefinition.SCOPE_PROTOTYPE)
  public JsonMapper.Builder objectMapperJackson3Builder() {
    return JsonMapper.builder()
      .addModule(configureJackson3DateTimeModule())
      .configure(tools.jackson.databind.SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
      .configure(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
      .changeDefaultPropertyInclusion(incl -> incl.withValueInclusion(JsonInclude.Include.NON_NULL))
      .defaultTimeZone(Constants.DEFAULT_TIMEZONE)
      .addHandler(new JsonDeserializationProblemHandler());
  }

  @Bean
  public JsonMapper objectMapperJackson3() {
    return objectMapperJackson3Builder().build();
  }

  /**
   * openApi is documenting LocalDateTime as date-time, which is interpreted as an OffsetDateTime by openApiGenerator
   */
  private static JacksonModule configureJackson3DateTimeModule() {
    return new tools.jackson.databind.module.SimpleModule()
      .addSerializer(LocalDateTime.class, new LocalDateTimeToOffsetDateTimeSerializer())
      .addDeserializer(LocalDateTime.class, new OffsetDateTimeToLocalDateTimeDeserializer())
      .addDeserializer(OffsetDateTime.class, new LocalDateTimeToOffsetDateTimeDeserializer());
  }
}
