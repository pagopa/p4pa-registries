package it.gov.pagopa.pu.registry.config.json;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import tools.jackson.core.JsonParser;

import java.time.OffsetDateTime;

class LocalDateTimeToOffsetDateTimeDeserializerTest {

  private final LocalDateTimeToOffsetDateTimeDeserializer deserializer = new LocalDateTimeToOffsetDateTimeDeserializer();

  @Test
  void whenDeserializeThenCallHandler(){
    try(MockedStatic<it.gov.pagopa.pu.registry.config.json.LocalDateTimeToOffsetDateTimeDeserializer> deserializerStatic = Mockito.mockStatic(it.gov.pagopa.pu.registry.config.json.LocalDateTimeToOffsetDateTimeDeserializer.class)){
      OffsetDateTime expectedResult = OffsetDateTime.now();
      JsonParser jsonParser = Mockito.mock(JsonParser.class);

      deserializerStatic.when(()-> it.gov.pagopa.pu.registry.config.json.LocalDateTimeToOffsetDateTimeDeserializer.parseString("dateString"))
          .thenReturn(expectedResult);
      Mockito.when(jsonParser.getValueAsString())
        .thenReturn("dateString");

      OffsetDateTime result = deserializer.deserialize(jsonParser, null);

      Assertions.assertSame(expectedResult, result);
    }
  }
}
