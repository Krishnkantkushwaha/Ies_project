package ies.adminApi.properties;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "admin")
public class AppProperties {

	private Map<String, String> message =new HashMap<>();
}
