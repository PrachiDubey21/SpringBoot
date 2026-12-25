package in.springproject.gateflow.dto.responseDto;

import in.springproject.gateflow.entity.RouteConfigurationVersion;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class RouteVersionResponse {

    private Long id;
    private String routeId;
    private Long versionNumber;
    private String changeType;
    private String configurationSnapshot;
    private LocalDateTime createdAt;

    public static RouteVersionResponse from(RouteConfigurationVersion version) {
        return new RouteVersionResponse(
                version.getId(),
                version.getRouteId(),
                version.getVersionNumber(),
                version.getChangeType(),
                version.getConfigurationSnapshot(),
                version.getCreatedAt()
        );
    }
}