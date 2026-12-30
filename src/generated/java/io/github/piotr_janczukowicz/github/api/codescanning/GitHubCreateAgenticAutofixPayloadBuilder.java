package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateAgenticAutofixPayloadBuilder {

    private List<Integer> alertNumbers;

    private GitHubCreateAgenticAutofixPayloadBuilder() {}

    public static GitHubCreateAgenticAutofixPayloadBuilder builder() {
        return new GitHubCreateAgenticAutofixPayloadBuilder();
    }

    public static GitHubCreateAgenticAutofixPayloadBuilder builder(final GitHubCreateAgenticAutofixPayload from) {
        return new GitHubCreateAgenticAutofixPayloadBuilder()
                .alertNumbers(from.alertNumbers());
    }

    public GitHubCreateAgenticAutofixPayloadBuilder alertNumbers(final List<Integer> alertNumbers) {
        this.alertNumbers = alertNumbers;
        return this;
    }

    public GitHubCreateAgenticAutofixPayload build() {
        return new GitHubCreateAgenticAutofixPayload(alertNumbers);
    }
}
