package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateAuthenticatedUserPayloadBuilder {

    private String name;
    private String email;
    private String blog;
    private OptionalNull<String> twitterUsername;
    private String company;
    private String location;
    private Boolean hireable;
    private String bio;

    private GitHubUpdateAuthenticatedUserPayloadBuilder() {}

    public static GitHubUpdateAuthenticatedUserPayloadBuilder builder() {
        return new GitHubUpdateAuthenticatedUserPayloadBuilder();
    }

    public static GitHubUpdateAuthenticatedUserPayloadBuilder builder(final GitHubUpdateAuthenticatedUserPayload from) {
        return new GitHubUpdateAuthenticatedUserPayloadBuilder()
                .name(from.name())
                .email(from.email())
                .blog(from.blog())
                .twitterUsername(from.twitterUsername())
                .company(from.company())
                .location(from.location())
                .hireable(from.hireable())
                .bio(from.bio());
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder blog(final String blog) {
        this.blog = blog;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder twitterUsername(final OptionalNull<String> twitterUsername) {
        this.twitterUsername = twitterUsername;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder hireable(final Boolean hireable) {
        this.hireable = hireable;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayloadBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitHubUpdateAuthenticatedUserPayload build() {
        return new GitHubUpdateAuthenticatedUserPayload(name, email, blog, twitterUsername, company, location, hireable, bio);
    }
}
