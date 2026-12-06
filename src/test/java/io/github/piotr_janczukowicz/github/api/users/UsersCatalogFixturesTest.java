package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UsersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAuthenticatedUserIsCopied() {
        final GitHubAuthenticatedUser fixture = UsersCatalogFixtures.authenticatedUser();

        assertThat(GitHubAuthenticatedUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateGpgKeyPayloadIsCopied() {
        final GitHubCreateGpgKeyPayload fixture = UsersCatalogFixtures.createGpgKeyPayload();

        assertThat(GitHubCreateGpgKeyPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePublicSshKeyPayloadIsCopied() {
        final GitHubCreatePublicSshKeyPayload fixture = UsersCatalogFixtures.createPublicSshKeyPayload();

        assertThat(GitHubCreatePublicSshKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSshSigningKeyPayloadIsCopied() {
        final GitHubCreateSshSigningKeyPayload fixture = UsersCatalogFixtures.createSshSigningKeyPayload();

        assertThat(GitHubCreateSshSigningKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateUserIssueFieldOptionIsCopied() {
        final GitHubCreateUserIssueFieldOption fixture = UsersCatalogFixtures.createUserIssueFieldOption();

        assertThat(GitHubCreateUserIssueFieldOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateUserIssueFieldPayloadIsCopied() {
        final GitHubCreateUserIssueFieldPayload fixture = UsersCatalogFixtures.createUserIssueFieldPayload();

        assertThat(GitHubCreateUserIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEmailIsCopied() {
        final GitHubEmail fixture = UsersCatalogFixtures.email();

        assertThat(GitHubEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetUserContextFilterIsCopied() {
        final GitHubGetUserContextFilter fixture = UsersCatalogFixtures.getUserContextFilter();

        assertThat(GitHubGetUserContextFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGpgKeyIsCopied() {
        final GitHubGpgKey fixture = UsersCatalogFixtures.gpgKey();

        assertThat(GitHubGpgKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGpgKeyEmailIsCopied() {
        final GitHubGpgKeyEmail fixture = UsersCatalogFixtures.gpgKeyEmail();

        assertThat(GitHubGpgKeyEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGpgKeySubkeyIsCopied() {
        final GitHubGpgKeySubkey fixture = UsersCatalogFixtures.gpgKeySubkey();

        assertThat(GitHubGpgKeySubkeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenKeyIsCopied() {
        final GitHubKey fixture = UsersCatalogFixtures.key();

        assertThat(GitHubKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenKeySimpleIsCopied() {
        final GitHubKeySimple fixture = UsersCatalogFixtures.keySimple();

        assertThat(GitHubKeySimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPlanIsCopied() {
        final GitHubPlan fixture = UsersCatalogFixtures.plan();

        assertThat(GitHubPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetPrimaryEmailVisibilityPayloadIsCopied() {
        final GitHubSetPrimaryEmailVisibilityPayload fixture = UsersCatalogFixtures.setPrimaryEmailVisibilityPayload();

        assertThat(GitHubSetPrimaryEmailVisibilityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSocialAccountIsCopied() {
        final GitHubSocialAccount fixture = UsersCatalogFixtures.socialAccount();

        assertThat(GitHubSocialAccountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshSigningKeyIsCopied() {
        final GitHubSshSigningKey fixture = UsersCatalogFixtures.sshSigningKey();

        assertThat(GitHubSshSigningKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAuthenticatedUserPayloadIsCopied() {
        final GitHubUpdateAuthenticatedUserPayload fixture = UsersCatalogFixtures.updateAuthenticatedUserPayload();

        assertThat(GitHubUpdateAuthenticatedUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEmailsPayloadIsCopied() {
        final GitHubUpdateEmailsPayload fixture = UsersCatalogFixtures.updateEmailsPayload();

        assertThat(GitHubUpdateEmailsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSocialAccountsPayloadIsCopied() {
        final GitHubUpdateSocialAccountsPayload fixture = UsersCatalogFixtures.updateSocialAccountsPayload();

        assertThat(GitHubUpdateSocialAccountsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUserIssueFieldOptionIsCopied() {
        final GitHubUpdateUserIssueFieldOption fixture = UsersCatalogFixtures.updateUserIssueFieldOption();

        assertThat(GitHubUpdateUserIssueFieldOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUserIssueFieldPayloadIsCopied() {
        final GitHubUpdateUserIssueFieldPayload fixture = UsersCatalogFixtures.updateUserIssueFieldPayload();

        assertThat(GitHubUpdateUserIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIsCopied() {
        final GitHubUser fixture = UsersCatalogFixtures.user();

        assertThat(GitHubUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserContextIsCopied() {
        final GitHubUserContext fixture = UsersCatalogFixtures.userContext();

        assertThat(GitHubUserContextBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserContextItemIsCopied() {
        final GitHubUserContextItem fixture = UsersCatalogFixtures.userContextItem();

        assertThat(GitHubUserContextItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIssueFieldIsCopied() {
        final GitHubUserIssueField fixture = UsersCatalogFixtures.userIssueField();

        assertThat(GitHubUserIssueFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIssueFieldOptionIsCopied() {
        final GitHubUserIssueFieldOption fixture = UsersCatalogFixtures.userIssueFieldOption();

        assertThat(GitHubUserIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
