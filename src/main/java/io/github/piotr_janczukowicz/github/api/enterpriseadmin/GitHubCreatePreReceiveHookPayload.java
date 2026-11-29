package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubCreatePreReceiveHookPayload(
        String name,
        String script,
        Map<String, Object> scriptRepository,
        Map<String, Object> environment,
        @Nullable String enforcement,
        @Nullable Boolean allowDownstreamConfiguration) {
    public GitHubCreatePreReceiveHookPayload {
        requireNonNull(name, "name");
        requireNonNull(script, "script");
        scriptRepository = MapUtils.copyWithNullValues(requireNonNull(scriptRepository, "scriptRepository"));
        environment = MapUtils.copyWithNullValues(requireNonNull(environment, "environment"));
    }
}
