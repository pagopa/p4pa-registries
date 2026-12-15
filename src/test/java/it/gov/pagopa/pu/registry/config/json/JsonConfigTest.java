package it.gov.pagopa.pu.registry.config.json;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import it.gov.pagopa.pu.registry.utils.TestUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.exc.UnrecognizedPropertyException;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

class JsonConfigTest {

  private final JsonConfig jsonConfig = new JsonConfig();

  private final JsonMapper jsonMapper = jsonConfig.objectMapperJackson3();

  @Data
  @NoArgsConstructor(onConstructor_ = @JsonCreator)
  @AllArgsConstructor
  @JsonPropertyOrder({"name", "nullField", "nonNullableNullField", "value", "dateTime", "offsetDateTime", "implicitField"})
  public static class SampleDTO {
    private String name;
    private String nullField;
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String nonNullableNullField;
    private Integer value;
    private LocalDateTime dateTime;
    private OffsetDateTime offsetDateTime;
    private String implicitField;

    public void setName(String name) {
      this.implicitField = name;
      this.name = name;
    }

  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @JsonUnknownPropertiesNotAllowed
  public static class SampleUknownFieldsNotAllowedDTO {
    private String name;
  }

  @BeforeEach
  void init(){
      TestUtils.clearDefaultTimezone();
  }

  @Test
  void testDateConversionsAndImplicitSet() {
    // Given
    String json = """
      {
          "dateTime": "2025-12-22T17:17:39.940891+00:00",
          "name": "NAME",
          "nonNullableNullField": null,
          "offsetDateTime": "2025-12-22T18:17:39.941234",
          "value": 42
      }
      """;

    SampleDTO expectedResult = new SampleDTO();
    expectedResult.setName("NAME");
    expectedResult.setValue(42);
    expectedResult.setDateTime(LocalDateTime.of(2025, Month.DECEMBER, 22, 18, 17, 39, 940891000));
    expectedResult.setOffsetDateTime(OffsetDateTime.of(2025, 12, 22, 18, 17, 39, 941234000, ZoneOffset.of("+01:00")));
    expectedResult.setImplicitField(expectedResult.getName());

    // When
    SampleDTO deserialized = jsonMapper.readValue(json, SampleDTO.class);

    // Then
    Assertions.assertEquals(expectedResult, deserialized);
  }

  @Test
  void testJsonUnknownPropertiesNotAllowed() {
    String validJson = "{\"name\":\"PROVA\"}";
    SampleUknownFieldsNotAllowedDTO expectedValidResult = new SampleUknownFieldsNotAllowedDTO("PROVA");

    String invalidJson = "{\"UNKNOWNFIELD\":\"PROVA\"}";

    SampleUknownFieldsNotAllowedDTO validDto = jsonMapper.readValue(validJson, SampleUknownFieldsNotAllowedDTO.class);
    Assertions.assertEquals(
      expectedValidResult,
      validDto
    );
    validDto = jsonMapper.readValue(validJson, SampleUknownFieldsNotAllowedDTO.class);
    Assertions.assertEquals(
      expectedValidResult,
      validDto
    );

    Assertions.assertThrows(UnrecognizedPropertyException.class, () ->
      jsonMapper.readValue(invalidJson, SampleUknownFieldsNotAllowedDTO.class));

    jsonMapper.readValue(invalidJson, SampleDTO.class);
  }
}
