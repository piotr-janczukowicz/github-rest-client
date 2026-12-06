package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodingAgentCustomPropertyBuilder {

    private String propertyName;
    private List<String> values;

    private GitHubCodingAgentCustomPropertyBuilder() {}

    public static GitHubCodingAgentCustomPropertyBuilder builder() {
        return new GitHubCodingAgentCustomPropertyBuilder();
    }

    public static GitHubCodingAgentCustomPropertyBuilder builder(final GitHubCodingAgentCustomProperty from) {
        return new GitHubCodingAgentCustomPropertyBuilder()
                .propertyName(from.propertyName())
                .values(from.values());
    }

    public GitHubCodingAgentCustomPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCodingAgentCustomPropertyBuilder values(final List<String> values) {
        this.values = values;
        return this;
    }

    public GitHubCodingAgentCustomProperty build() {
        return new GitHubCodingAgentCustomProperty(propertyName, values);
    }
}
