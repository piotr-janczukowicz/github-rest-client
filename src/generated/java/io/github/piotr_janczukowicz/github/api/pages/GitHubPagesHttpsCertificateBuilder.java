package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubPagesHttpsCertificateBuilder {

    private GitHubPagesHttpsCertificateState state;
    private String description;
    private List<String> domains;
    private LocalDate expiresAt;

    private GitHubPagesHttpsCertificateBuilder() {}

    public static GitHubPagesHttpsCertificateBuilder builder() {
        return new GitHubPagesHttpsCertificateBuilder();
    }

    public static GitHubPagesHttpsCertificateBuilder builder(final GitHubPagesHttpsCertificate from) {
        return new GitHubPagesHttpsCertificateBuilder()
                .state(from.state())
                .description(from.description())
                .domains(from.domains())
                .expiresAt(from.expiresAt());
    }

    public GitHubPagesHttpsCertificateBuilder state(final GitHubPagesHttpsCertificateState state) {
        this.state = state;
        return this;
    }

    public GitHubPagesHttpsCertificateBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubPagesHttpsCertificateBuilder domains(final List<String> domains) {
        this.domains = domains;
        return this;
    }

    public GitHubPagesHttpsCertificateBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubPagesHttpsCertificate build() {
        return new GitHubPagesHttpsCertificate(state, description, domains, expiresAt);
    }
}
