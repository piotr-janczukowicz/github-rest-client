package io.github.piotr_janczukowicz.github.api.classroom;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubClassroomApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubClassroomApi api() {
        return new GitHubClassroomApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubClassroomApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAnAssignment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAnAssignment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAnAssignment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAnAssignment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAnAssignment_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().getAnAssignment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAcceptedAssignmentsForAnAssignment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listAcceptedAssignmentsForAnAssignment(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAcceptedAssignmentsForAnAssignment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listAcceptedAssignmentsForAnAssignment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAcceptedAssignmentsForAnAssignment_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().listAcceptedAssignmentsForAnAssignment(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAssignmentGrades_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAssignmentGrades(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAssignmentGrades_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAssignmentGrades(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAssignmentGrades_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().getAssignmentGrades(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listClassrooms_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listClassrooms);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listClassrooms_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listClassrooms);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listClassrooms_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().listClassrooms());

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAClassroom_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAClassroom(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAClassroom_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAClassroom(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAClassroom_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().getAClassroom(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAssignmentsForAClassroom_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAssignmentsForAClassroom(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAssignmentsForAClassroom_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubClassroomApi otherFlavor =
                new GitHubClassroomApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAssignmentsForAClassroom(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAssignmentsForAClassroom_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().listAssignmentsForAClassroom(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }
}
