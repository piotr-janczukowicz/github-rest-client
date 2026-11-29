package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UsersCatalogFixturesTest {

    @Test
    void authenticatedUser_shouldEqualItsBuilderCopy() {
        final GitHubAuthenticatedUser fixture = UsersCatalogFixtures.authenticatedUser();

        assertThat(GitHubAuthenticatedUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createGpgKeyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateGpgKeyPayload fixture = UsersCatalogFixtures.createGpgKeyPayload();

        assertThat(GitHubCreateGpgKeyPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPublicSshKeyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePublicSshKeyPayload fixture = UsersCatalogFixtures.createPublicSshKeyPayload();

        assertThat(GitHubCreatePublicSshKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createSshSigningKeyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateSshSigningKeyPayload fixture = UsersCatalogFixtures.createSshSigningKeyPayload();

        assertThat(GitHubCreateSshSigningKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createUserIssueFieldOption_shouldEqualItsBuilderCopy() {
        final GitHubCreateUserIssueFieldOption fixture = UsersCatalogFixtures.createUserIssueFieldOption();

        assertThat(GitHubCreateUserIssueFieldOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createUserIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateUserIssueFieldPayload fixture = UsersCatalogFixtures.createUserIssueFieldPayload();

        assertThat(GitHubCreateUserIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void email_shouldEqualItsBuilderCopy() {
        final GitHubEmail fixture = UsersCatalogFixtures.email();

        assertThat(GitHubEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getUserContextFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetUserContextFilter fixture = UsersCatalogFixtures.getUserContextFilter();

        assertThat(GitHubGetUserContextFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gpgKey_shouldEqualItsBuilderCopy() {
        final GitHubGpgKey fixture = UsersCatalogFixtures.gpgKey();

        assertThat(GitHubGpgKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gpgKeyEmail_shouldEqualItsBuilderCopy() {
        final GitHubGpgKeyEmail fixture = UsersCatalogFixtures.gpgKeyEmail();

        assertThat(GitHubGpgKeyEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gpgKeySubkey_shouldEqualItsBuilderCopy() {
        final GitHubGpgKeySubkey fixture = UsersCatalogFixtures.gpgKeySubkey();

        assertThat(GitHubGpgKeySubkeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void key_shouldEqualItsBuilderCopy() {
        final GitHubKey fixture = UsersCatalogFixtures.key();

        assertThat(GitHubKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void keySimple_shouldEqualItsBuilderCopy() {
        final GitHubKeySimple fixture = UsersCatalogFixtures.keySimple();

        assertThat(GitHubKeySimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void plan_shouldEqualItsBuilderCopy() {
        final GitHubPlan fixture = UsersCatalogFixtures.plan();

        assertThat(GitHubPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setPrimaryEmailVisibilityPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetPrimaryEmailVisibilityPayload fixture = UsersCatalogFixtures.setPrimaryEmailVisibilityPayload();

        assertThat(GitHubSetPrimaryEmailVisibilityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void socialAccount_shouldEqualItsBuilderCopy() {
        final GitHubSocialAccount fixture = UsersCatalogFixtures.socialAccount();

        assertThat(GitHubSocialAccountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sshSigningKey_shouldEqualItsBuilderCopy() {
        final GitHubSshSigningKey fixture = UsersCatalogFixtures.sshSigningKey();

        assertThat(GitHubSshSigningKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAuthenticatedUserPayload fixture = UsersCatalogFixtures.updateAuthenticatedUserPayload();

        assertThat(GitHubUpdateAuthenticatedUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEmailsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEmailsPayload fixture = UsersCatalogFixtures.updateEmailsPayload();

        assertThat(GitHubUpdateEmailsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateSocialAccountsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSocialAccountsPayload fixture = UsersCatalogFixtures.updateSocialAccountsPayload();

        assertThat(GitHubUpdateSocialAccountsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateUserIssueFieldOption_shouldEqualItsBuilderCopy() {
        final GitHubUpdateUserIssueFieldOption fixture = UsersCatalogFixtures.updateUserIssueFieldOption();

        assertThat(GitHubUpdateUserIssueFieldOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateUserIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateUserIssueFieldPayload fixture = UsersCatalogFixtures.updateUserIssueFieldPayload();

        assertThat(GitHubUpdateUserIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void user_shouldEqualItsBuilderCopy() {
        final GitHubUser fixture = UsersCatalogFixtures.user();

        assertThat(GitHubUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userContext_shouldEqualItsBuilderCopy() {
        final GitHubUserContext fixture = UsersCatalogFixtures.userContext();

        assertThat(GitHubUserContextBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userContextItem_shouldEqualItsBuilderCopy() {
        final GitHubUserContextItem fixture = UsersCatalogFixtures.userContextItem();

        assertThat(GitHubUserContextItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userIssueField_shouldEqualItsBuilderCopy() {
        final GitHubUserIssueField fixture = UsersCatalogFixtures.userIssueField();

        assertThat(GitHubUserIssueFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userIssueFieldOption_shouldEqualItsBuilderCopy() {
        final GitHubUserIssueFieldOption fixture = UsersCatalogFixtures.userIssueFieldOption();

        assertThat(GitHubUserIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
