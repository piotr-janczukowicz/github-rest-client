package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOidcCustomSubRepo(
        boolean useDefault,
        @Nullable List<String> includeClaimKeys,
        @Nullable Boolean useImmutableSubject,
        @Nullable String subClaimPrefix) {}
