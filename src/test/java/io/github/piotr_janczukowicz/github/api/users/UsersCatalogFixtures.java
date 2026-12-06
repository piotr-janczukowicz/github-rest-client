package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class UsersCatalogFixtures {

    private UsersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAuthenticatedUser authenticatedUser() {
        return GitHubAuthenticatedUserBuilder.builder()
                .login("octocat")
                .id(3_000_000_000L)
                .userViewType(GitHubUserViewType.PUBLIC)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .gravatarId("41d064eb2195891e12d0413f63227ea7")
                .url("https://api.github.com/users/octocat")
                .htmlUrl("https://github.com/octocat")
                .followersUrl("https://api.github.com/users/octocat/followers")
                .followingUrl("https://api.github.com/users/octocat/following{/other_user}")
                .gistsUrl("https://api.github.com/users/octocat/gists{/gist_id}")
                .starredUrl("https://api.github.com/users/octocat/starred{/owner}{/repo}")
                .subscriptionsUrl("https://api.github.com/users/octocat/subscriptions")
                .organizationsUrl("https://api.github.com/users/octocat/orgs")
                .reposUrl("https://api.github.com/users/octocat/repos")
                .eventsUrl("https://api.github.com/users/octocat/events{/privacy}")
                .receivedEventsUrl("https://api.github.com/users/octocat/received_events")
                .type("User")
                .siteAdmin(true)
                .name("monalisa octocat")
                .company("GitHub")
                .blog("https://github.com/blog")
                .location("San Francisco")
                .email("octocat@github.com")
                .notificationEmail("octocat@github.com")
                .hireable(true)
                .bio("There once was...")
                .twitterUsername("monalisa")
                .publicRepos(1)
                .publicGists(1)
                .followers(1)
                .following(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .privateGists(1)
                .totalPrivateRepos(1)
                .ownedPrivateRepos(1)
                .diskUsage(1)
                .collaborators(1)
                .twoFactorAuthentication(true)
                .plan(plan())
                .businessPlus(true)
                .ldapDn("ldap_dn")
                .build();
    }

    public static GitHubCreateGpgKeyPayload createGpgKeyPayload() {
        return GitHubCreateGpgKeyPayloadBuilder.builder()
                .name("name")
                .armoredPublicKey("armored_public_key")
                .build();
    }

    public static GitHubCreatePublicSshKeyPayload createPublicSshKeyPayload() {
        return GitHubCreatePublicSshKeyPayloadBuilder.builder()
                .title("Personal MacBook Air")
                .key("ssh-rsa ")
                .build();
    }

    public static GitHubCreateSshSigningKeyPayload createSshSigningKeyPayload() {
        return GitHubCreateSshSigningKeyPayloadBuilder.builder()
                .title("Personal MacBook Air")
                .key("ssh-rsa ")
                .build();
    }

    public static GitHubCreateUserIssueFieldOption createUserIssueFieldOption() {
        return GitHubCreateUserIssueFieldOptionBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .color(GitHubCreateUserIssueFieldOptionColor.GRAY)
                .priority(1)
                .build();
    }

    public static GitHubCreateUserIssueFieldPayload createUserIssueFieldPayload() {
        return GitHubCreateUserIssueFieldPayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .dataType(GitHubCreateUserIssueFieldDataType.TEXT)
                .visibility(GitHubCreateUserIssueFieldVisibility.RESTRICTED)
                .options(OptionalNull.of(List.of(createUserIssueFieldOption())))
                .build();
    }

    public static GitHubEmail email() {
        return GitHubEmailBuilder.builder()
                .email("octocat@github.com")
                .primary(true)
                .verified(true)
                .visibility("public")
                .build();
    }

    public static GitHubGetUserContextFilter getUserContextFilter() {
        return GitHubGetUserContextFilterBuilder.builder()
                .subjectType(GitHubUserContextSubjectType.ORGANIZATION)
                .subjectId("subject_id")
                .build();
    }

    public static GitHubGpgKey gpgKey() {
        return GitHubGpgKeyBuilder.builder()
                .id(3_000_000_000L)
                .name("Octocat's GPG Key")
                .primaryKeyId(3_000_000_000L)
                .keyId("3262EFF25BA0D270")
                .publicKey("xsBNBFayYZ...")
                .emails(List.of(gpgKeyEmail()))
                .subkeys(List.of(gpgKeySubkey()))
                .canSign(true)
                .canEncryptComms(true)
                .canEncryptStorage(true)
                .canCertify(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .revoked(true)
                .rawKey("raw_key")
                .build();
    }

    public static GitHubGpgKeyEmail gpgKeyEmail() {
        return GitHubGpgKeyEmailBuilder.builder().email("email").verified(true).build();
    }

    public static GitHubGpgKeySubkey gpgKeySubkey() {
        return GitHubGpgKeySubkeyBuilder.builder()
                .id(3_000_000_000L)
                .primaryKeyId(3_000_000_000L)
                .keyId("key_id")
                .publicKey("public_key")
                .emails(List.of(gpgKeyEmail()))
                .subkeys(List.of())
                .canSign(true)
                .canEncryptComms(true)
                .canEncryptStorage(true)
                .canCertify(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .rawKey("raw_key")
                .revoked(true)
                .build();
    }

    public static GitHubKey key() {
        return GitHubKeyBuilder.builder()
                .key("key")
                .id(3_000_000_000L)
                .url("url")
                .title("title")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .verified(true)
                .readOnly(true)
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubKeySimple keySimple() {
        return GitHubKeySimpleBuilder.builder()
                .id(3_000_000_000L)
                .key("key")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPlan plan() {
        return GitHubPlanBuilder.builder()
                .collaborators(1)
                .name("name")
                .space(1)
                .privateRepos(1)
                .build();
    }

    public static GitHubSetPrimaryEmailVisibilityPayload setPrimaryEmailVisibilityPayload() {
        return GitHubSetPrimaryEmailVisibilityPayloadBuilder.builder()
                .visibility(GitHubEmailVisibility.PUBLIC)
                .build();
    }

    public static GitHubSocialAccount socialAccount() {
        return GitHubSocialAccountBuilder.builder()
                .provider("linkedin")
                .url("https://www.linkedin.com/company/github/")
                .build();
    }

    public static GitHubSshSigningKey sshSigningKey() {
        return GitHubSshSigningKeyBuilder.builder()
                .key("key")
                .id(3_000_000_000L)
                .title("title")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubUpdateAuthenticatedUserPayload updateAuthenticatedUserPayload() {
        return GitHubUpdateAuthenticatedUserPayloadBuilder.builder()
                .name("Omar Jahandar")
                .email("omar@example.com")
                .blog("blog.example.com")
                .twitterUsername(OptionalNull.of("therealomarj"))
                .company("Acme corporation")
                .location("Berlin, Germany")
                .hireable(true)
                .bio("bio")
                .build();
    }

    public static GitHubUpdateEmailsPayload updateEmailsPayload() {
        return GitHubUpdateEmailsPayloadBuilder.builder()
                .emails(List.of("username@example.com"))
                .build();
    }

    public static GitHubUpdateSocialAccountsPayload updateSocialAccountsPayload() {
        return GitHubUpdateSocialAccountsPayloadBuilder.builder()
                .accountUrls(List.of("https://twitter.com/github"))
                .build();
    }

    public static GitHubUpdateUserIssueFieldOption updateUserIssueFieldOption() {
        return GitHubUpdateUserIssueFieldOptionBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description(OptionalNull.of("description"))
                .color(GitHubUpdateUserIssueFieldOptionColor.GRAY)
                .priority(1)
                .build();
    }

    public static GitHubUpdateUserIssueFieldPayload updateUserIssueFieldPayload() {
        return GitHubUpdateUserIssueFieldPayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .visibility(GitHubUpdateUserIssueFieldVisibility.RESTRICTED)
                .options(List.of(updateUserIssueFieldOption()))
                .build();
    }

    public static GitHubUser user() {
        return GitHubUserBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .userViewType(GitHubUserViewType.PUBLIC)
                .nodeId("node_id")
                .avatarUrl("avatar_url")
                .gravatarId("gravatar_id")
                .url("url")
                .htmlUrl("html_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .organizationsUrl("organizations_url")
                .reposUrl("repos_url")
                .eventsUrl("events_url")
                .receivedEventsUrl("received_events_url")
                .type(GitHubUserType.USER)
                .siteAdmin(true)
                .name("name")
                .company("company")
                .blog("blog")
                .location("location")
                .email("email")
                .notificationEmail("notification_email")
                .hireable(true)
                .bio("bio")
                .twitterUsername("twitter_username")
                .publicRepos(1)
                .publicGists(1)
                .followers(1)
                .following(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .plan(plan())
                .privateGists(1)
                .totalPrivateRepos(1)
                .ownedPrivateRepos(1)
                .diskUsage(1)
                .collaborators(1)
                .build();
    }

    public static GitHubUserContext userContext() {
        return GitHubUserContextBuilder.builder()
                .contexts(List.of(userContextItem()))
                .build();
    }

    public static GitHubUserContextItem userContextItem() {
        return GitHubUserContextItemBuilder.builder()
                .message("message")
                .octicon("octicon")
                .build();
    }

    public static GitHubUserIssueField userIssueField() {
        return GitHubUserIssueFieldBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .description("description")
                .dataType(GitHubUserIssueFieldDataType.TEXT)
                .visibility(GitHubUserIssueFieldVisibility.RESTRICTED)
                .options(List.of(userIssueFieldOption()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubUserIssueFieldOption userIssueFieldOption() {
        return GitHubUserIssueFieldOptionBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .color(GitHubUserIssueFieldOptionColor.GRAY)
                .priority(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
