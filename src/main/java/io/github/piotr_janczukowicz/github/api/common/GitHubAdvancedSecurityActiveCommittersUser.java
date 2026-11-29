package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubAdvancedSecurityActiveCommittersUser(
        String userLogin, LocalDate lastPushedDate, String lastPushedEmail) {

    public GitHubAdvancedSecurityActiveCommittersUser {
        requireNonNull(userLogin, "userLogin");
        requireNonNull(lastPushedDate, "lastPushedDate");
        requireNonNull(lastPushedEmail, "lastPushedEmail");
    }
}
