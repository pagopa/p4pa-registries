package it.gov.pagopa.pu.registry.dto;

import it.gov.pagopa.pu.registry.enums.RegistryOutcome;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.OffsetDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class RegistryEventSendTimelineDTO extends RegistryInterfaceEventDTO {
  @NotNull
  private Long organizationId;
  private String subUnitCode;
  @NotNull
  private String streamId;
  @NotNull
  private String campaignId;
  private String externalCampaignId;
  @NotNull
  private String eventId;
  @NotNull
  private String eventType;
  @NotNull
  private String sendNotificationId;
  @NotNull
  private String notificationRequestId;
  private String iun;
  private String taxonomyCode;
  private Integer recipientsCount;
  private Integer recipientIndex;
  private String newStatus;
  private OffsetDateTime eventTimestamp;
  private List<String> legalFactIds;
  private List<NotificationRefusedErrorDTO> errors;
  @NotNull
  private RegistryOutcome outcome;
  private String body;
}
