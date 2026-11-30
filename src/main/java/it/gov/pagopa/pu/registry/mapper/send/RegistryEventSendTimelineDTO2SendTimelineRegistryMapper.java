package it.gov.pagopa.pu.registry.mapper.send;

import it.gov.pagopa.pu.registry.dto.NotificationRefusedErrorDTO;
import it.gov.pagopa.pu.registry.dto.RegistryEventSendTimelineDTO;
import it.gov.pagopa.pu.registry.model.NotificationRefusedError;
import it.gov.pagopa.pu.registry.model.SendTimelineRegistry;
import it.gov.pagopa.pu.registry.service.DataCipherService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class RegistryEventSendTimelineDTO2SendTimelineRegistryMapper {

  private final DataCipherService dataCipherService;

  public RegistryEventSendTimelineDTO2SendTimelineRegistryMapper(DataCipherService dataCipherService) {
    this.dataCipherService = dataCipherService;
  }

  public SendTimelineRegistry mapToSendTimelineRegistry(RegistryEventSendTimelineDTO dto) {
    return SendTimelineRegistry.builder()
      .registryId(dto.getRegistryId())
      .registryOrigin(dto.getRegistryOrigin())
      .dateTime(dto.getDateTime())
      .traceId(dto.getTraceId())
      .eventSubType(dto.getEventSubType())
      .requestorId(dto.getRequestorId())
      .grantorId(dto.getGrantorId())
      .organizationId(dto.getOrganizationId())
      .subUnitCode(dto.getSubUnitCode())
      .streamId(dto.getStreamId())
      .campaignId(dto.getCampaignId())
      .externalCampaignId(dto.getExternalCampaignId())
      .eventId(dto.getEventId())
      .eventType(dto.getEventType())
      .sendNotificationId(dto.getSendNotificationId())
      .notificationRequestId(dto.getNotificationRequestId())
      .iun(dto.getIun())
      .taxonomyCode(dto.getTaxonomyCode())
      .recipientsCount(dto.getRecipientsCount())
      .recipientIndex(dto.getRecipientIndex())
      .newStatus(dto.getNewStatus())
      .eventTimestamp(dto.getEventTimestamp())
      .legalFactIds(dto.getLegalFactIds())
      .errors(mapErrorList(dto.getErrors()))
      .outcome(dto.getOutcome())
      .bodyCiphered(dataCipherService.encrypt(dto.getBody()))
      .build();
  }

  private List<NotificationRefusedError> mapErrorList(List<NotificationRefusedErrorDTO> errorDTOList) {
    if(errorDTOList == null) {
      return Collections.emptyList();
    }
    return errorDTOList.stream()
      .map(this::mapErrorDTO)
      .toList();
  }

  private NotificationRefusedError mapErrorDTO(NotificationRefusedErrorDTO errorDTO) {
    return new NotificationRefusedError(
      errorDTO.getErrorCode(),
      errorDTO.getDetail(),
      errorDTO.getRecIndex()
    );
  }

}
