
package in.springproject.gateflow.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class GatewayConfigurationEventService {

    private final ApplicationEventPublisher eventPublisher;

    public GatewayConfigurationEventService(
            ApplicationEventPublisher eventPublisher) {

        this.eventPublisher = eventPublisher;
    }

    public void publish(
            String changeType,
            Long organizationId,
            String routeId,
            Long configurationVersion) {

        GatewayConfigurationChangeEvent event =
                new GatewayConfigurationChangeEvent(
                        UUID.randomUUID().toString(),
                        "GATEWAY_CONFIGURATION_CHANGED",
                        changeType,
                        organizationId,
                        routeId,
                        configurationVersion,
                        LocalDateTime.now()
                );

        eventPublisher.publishEvent(event);
    }
}
