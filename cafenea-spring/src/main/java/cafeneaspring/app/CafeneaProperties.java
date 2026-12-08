package cafeneaspring.app;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "cafeanea")
public record CafeneaProperties(
        String nume,
        String moneda,
        String program
) {
}
