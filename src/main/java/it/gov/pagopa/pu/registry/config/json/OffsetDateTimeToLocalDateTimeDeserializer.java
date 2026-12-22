package it.gov.pagopa.pu.registry.config.json;

import it.gov.pagopa.pu.registry.utils.Constants;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ValueDeserializer;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;


@Configuration
public class OffsetDateTimeToLocalDateTimeDeserializer extends ValueDeserializer<LocalDateTime> {

  @Override
  public LocalDateTime deserialize(tools.jackson.core.JsonParser p, tools.jackson.databind.DeserializationContext ctxt) {
    return parse(p.getValueAsString());
  }

  public static LocalDateTime parse(String dateString) {
    if(dateString.contains("+") || dateString.endsWith("Z")){
      return OffsetDateTime.parse(dateString).atZoneSameInstant(Constants.ZONEID).toLocalDateTime();
    } else {
      return LocalDateTime.parse(dateString);
    }
  }
}

