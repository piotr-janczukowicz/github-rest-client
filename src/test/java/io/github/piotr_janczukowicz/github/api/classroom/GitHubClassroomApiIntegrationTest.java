package io.github.piotr_janczukowicz.github.api.classroom;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubClassroomApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitHubClassroomApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubClassroomApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAnAssignment_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubClassroomApi> request = api -> api.getAnAssignment(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAcceptedAssignmentsForAnAssignment_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubClassroomApi> request =
                api -> api.listAcceptedAssignmentsForAnAssignment(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAssignmentGrades_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubClassroomApi> request = api -> api.getAssignmentGrades(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listClassrooms_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubClassroomApi> request = GitHubClassroomApi::listClassrooms;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAClassroom_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubClassroomApi> request = api -> api.getAClassroom(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAssignmentsForAClassroom_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubClassroomApi> request = api -> api.listAssignmentsForAClassroom(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }
}
