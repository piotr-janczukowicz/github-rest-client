package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
public record GitHubUpdatePreReceiveHookPayload(
        @Nullable String name,
        @Nullable String script,
        @Nullable Map<String, Object> scriptRepository,
        @Nullable Map<String, Object> environment,
        @Nullable String enforcement,
        @Nullable Boolean allowDownstreamConfiguration) {
    public GitHubUpdatePreReceiveHookPayload {
        scriptRepository = MapUtils.copyWithNullValues(scriptRepository);
        environment = MapUtils.copyWithNullValues(environment);
    }
}
