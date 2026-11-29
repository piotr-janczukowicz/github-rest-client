package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPagesHttpsCertificate(
        GitHubPagesHttpsCertificateState state,
        String description,
        List<String> domains,
        @Nullable LocalDate expiresAt) {
    public GitHubPagesHttpsCertificate {
        requireNonNull(state, "state");
        requireNonNull(description, "description");
        requireNonNull(domains, "domains");
    }
}
