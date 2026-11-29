package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotSpaceOwner;
import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotSpaceOwnerUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterprise;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnvironmentReviewer;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnvironmentReviewerUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallationAccount;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallationAccountUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationInstallationRequestAccount;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationInstallationRequestAccountUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationOwner;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationOwnerUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubPendingDeploymentReviewer;
import io.github.piotr_janczukowicz.github.api.common.GitHubPendingDeploymentReviewerUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.projects.GitHubAddFieldForUserPayload;
import io.github.piotr_janczukowicz.github.api.projects.GitHubAddProjectFieldBasic;
import io.github.piotr_janczukowicz.github.api.projects.GitHubAddProjectFieldIssueField;
import io.github.piotr_janczukowicz.github.api.projects.GitHubAddProjectFieldIteration;
import io.github.piotr_janczukowicz.github.api.projects.GitHubAddProjectFieldPayload;
import io.github.piotr_janczukowicz.github.api.projects.GitHubAddProjectFieldSingleSelect;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GitHubDeductionUnionsMappingTest extends GitHubMappingTest {

    private static final String SINGLE_SELECT_OPTIONS = "\"single_select_options\": [{\"name\": \"Todo\"}]";
    private static final String ITERATION_CONFIGURATION =
            "\"iteration_configuration\": {\"start_date\": \"2022-04-28\", \"duration\": 14}";

    @Test
    void decode_shouldReturnEnterprise_whenSlugPresent() {
        final Object decoded = decode("enterprise.json", GitHubIntegrationOwner.class);

        assertThat(decoded).isInstanceOf(GitHubEnterprise.class);
    }

    @Test
    void decode_shouldReturnUser_whenLoginPresent() {
        final Object decoded = decode("simple-user-octocat.json", GitHubIntegrationOwner.class);

        assertThat(decoded).isInstanceOf(GitHubSimpleUser.class);
    }

    @Test
    void decode_shouldReturnUnknown_whenOwnerShapeMatchesNoBranch() {
        final GitHubIntegrationOwner decoded =
                decode("integration-owner-unknown-shape.json", GitHubIntegrationOwner.class);

        assertThat(decoded).isEqualTo(new GitHubIntegrationOwnerUnknown(Map.of("id", 1)));
    }

    @Test
    void decode_shouldReturnUnknown_whenInstallationAccountShapeMatchesNoBranch() {
        final GitHubInstallationAccount decoded = decodeText("{\"id\": 1}", GitHubInstallationAccount.class);

        assertThat(decoded).isEqualTo(new GitHubInstallationAccountUnknown(Map.of("id", 1)));
    }

    @Test
    void decode_shouldReturnUnknown_whenIntegrationInstallationRequestAccountShapeMatchesNoBranch() {
        final GitHubIntegrationInstallationRequestAccount decoded =
                decodeText("{\"id\": 1}", GitHubIntegrationInstallationRequestAccount.class);

        assertThat(decoded).isEqualTo(new GitHubIntegrationInstallationRequestAccountUnknown(Map.of("id", 1)));
    }

    @Test
    void decode_shouldReturnUnknown_whenEnvironmentReviewerShapeMatchesNoBranch() {
        final GitHubEnvironmentReviewer decoded = decodeText("{\"id\": 1}", GitHubEnvironmentReviewer.class);

        assertThat(decoded).isEqualTo(new GitHubEnvironmentReviewerUnknown(Map.of("id", 1)));
    }

    @Test
    void decode_shouldReturnUnknown_whenPendingDeploymentReviewerShapeMatchesNoBranch() {
        final GitHubPendingDeploymentReviewer decoded =
                decodeText("{\"id\": 1}", GitHubPendingDeploymentReviewer.class);

        assertThat(decoded).isEqualTo(new GitHubPendingDeploymentReviewerUnknown(Map.of("id", 1)));
    }

    @Test
    void decode_shouldReturnUnknown_whenCopilotSpaceOwnerShapeMatchesNoBranch() {
        final GitHubCopilotSpaceOwner decoded = decodeText("{\"id\": 1}", GitHubCopilotSpaceOwner.class);

        assertThat(decoded).isEqualTo(new GitHubCopilotSpaceOwnerUnknown(Map.of("id", 1)));
    }

    @Test
    void decode_shouldReturnIssueField_whenProjectFieldPayloadHasItsUniqueProperty() {
        final GitHubAddProjectFieldPayload decoded =
                decode("add-project-field-payload-issue-field.json", GitHubAddProjectFieldPayload.class);

        assertThat(decoded).isInstanceOf(GitHubAddProjectFieldIssueField.class);
    }

    @Test
    void decode_shouldReturnSingleSelect_whenProjectFieldPayloadHasItsUniqueProperty() {
        final GitHubAddProjectFieldPayload decoded =
                decode("add-project-field-payload-single-select.json", GitHubAddProjectFieldPayload.class);

        assertThat(decoded).isInstanceOf(GitHubAddProjectFieldSingleSelect.class);
    }

    @Test
    void decode_shouldReturnIteration_whenProjectFieldPayloadHasItsUniqueProperty() {
        final GitHubAddProjectFieldPayload decoded =
                decode("add-project-field-payload-iteration.json", GitHubAddProjectFieldPayload.class);

        assertThat(decoded).isInstanceOf(GitHubAddProjectFieldIteration.class);
    }

    @Test
    void decode_shouldReturnBasic_whenProjectFieldPayloadHasItsUniqueProperty() {
        final GitHubAddProjectFieldPayload decoded =
                decode("add-project-field-payload-basic.json", GitHubAddProjectFieldPayload.class);

        assertThat(decoded).isInstanceOf(GitHubAddProjectFieldBasic.class);
    }

    @Test
    void decode_shouldFollowDocumentOrder_whenProjectFieldPayloadHasTwoUniqueProperties() {
        final GitHubAddProjectFieldPayload optionsFirst = decodeText(
                "{\"name\": \"n\", \"data_type\": \"single_select\", " + SINGLE_SELECT_OPTIONS + ", "
                        + ITERATION_CONFIGURATION + "}",
                GitHubAddProjectFieldPayload.class);
        final GitHubAddProjectFieldPayload configurationFirst = decodeText(
                "{\"name\": \"n\", \"data_type\": \"iteration\", " + ITERATION_CONFIGURATION + ", "
                        + SINGLE_SELECT_OPTIONS + "}",
                GitHubAddProjectFieldPayload.class);

        assertSoftly(softly -> {
            softly.assertThat(optionsFirst).isInstanceOf(GitHubAddProjectFieldSingleSelect.class);
            softly.assertThat(configurationFirst).isInstanceOf(GitHubAddProjectFieldIteration.class);
        });
    }

    @Test
    void decode_shouldIgnoreIssueFieldId_whenUserFieldBodyHasIt() {
        final GitHubAddFieldForUserPayload decoded = decodeText(
                "{\"name\": \"Team notes\", \"data_type\": \"text\", \"issue_field_id\": 3}",
                GitHubAddFieldForUserPayload.class);

        assertThat(decoded).isInstanceOf(GitHubAddProjectFieldBasic.class);
    }
}
