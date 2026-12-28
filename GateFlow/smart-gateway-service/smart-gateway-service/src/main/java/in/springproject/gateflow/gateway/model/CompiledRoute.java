package in.springproject.gateflow.gateway.model;

import in.springproject.gateflow.gateway.dto.GatewayRoute;

import lombok.AllArgsConstructor;
import lombok.Getter;

import org.springframework.web.util.pattern.PathPattern;

@Getter
@AllArgsConstructor
public class CompiledRoute {

    private GatewayRoute gatewayRoute;
    private PathPattern pathPattern;
    private String sourcePathPrefix;
}
