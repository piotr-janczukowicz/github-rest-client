package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCvssSeveritiesBuilder {

    private GitHubCvssScore cvssV3;
    private GitHubCvssScore cvssV4;

    private GitHubCvssSeveritiesBuilder() {}

    public static GitHubCvssSeveritiesBuilder builder() {
        return new GitHubCvssSeveritiesBuilder();
    }

    public static GitHubCvssSeveritiesBuilder builder(final GitHubCvssSeverities from) {
        return new GitHubCvssSeveritiesBuilder()
                .cvssV3(from.cvssV3())
                .cvssV4(from.cvssV4());
    }

    public GitHubCvssSeveritiesBuilder cvssV3(final GitHubCvssScore cvssV3) {
        this.cvssV3 = cvssV3;
        return this;
    }

    public GitHubCvssSeveritiesBuilder cvssV4(final GitHubCvssScore cvssV4) {
        this.cvssV4 = cvssV4;
        return this;
    }

    public GitHubCvssSeverities build() {
        return new GitHubCvssSeverities(cvssV3, cvssV4);
    }
}
