package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateEmailsPayload(List<String> emails) {
    public GitHubUpdateEmailsPayload {
        emails = ListUtils.copyOf(requireNonEmpty(emails, "emails"), "emails");
    }
}
