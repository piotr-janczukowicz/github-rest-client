package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEmailsPayloadBuilder {

    private List<String> emails;

    private GitHubUpdateEmailsPayloadBuilder() {}

    public static GitHubUpdateEmailsPayloadBuilder builder() {
        return new GitHubUpdateEmailsPayloadBuilder();
    }

    public static GitHubUpdateEmailsPayloadBuilder builder(final GitHubUpdateEmailsPayload from) {
        return new GitHubUpdateEmailsPayloadBuilder()
                .emails(from.emails());
    }

    public GitHubUpdateEmailsPayloadBuilder emails(final List<String> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubUpdateEmailsPayload build() {
        return new GitHubUpdateEmailsPayload(emails);
    }
}
