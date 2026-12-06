package io.github.piotr_janczukowicz.github.api.classroom;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;

@Deprecated
@SuppressWarnings("PMD.LinguisticNaming")
public final class GitHubClassroomApi extends GitHubResourceApi {
    private static final String SINCE_2026_05_22 = "2026-05-22";
    private static final String REMOVED_MESSAGE = "This operation is no longer available as of August 28, 2026.";

    public GitHubClassroomApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get an assignment ({@code GET /assignments/{assignment_id}}).
     *
     * @param assignmentId the assignment id
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2026_05_22)
    public void getAnAssignment(final long assignmentId) {
        requireFlavor("classroom/get-an-assignment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }

    /**
     * List accepted assignments for an assignment ({@code GET /assignments/{assignment_id}/accepted_assignments}).
     *
     * @param assignmentId the assignment id
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2026_05_22)
    public void listAcceptedAssignmentsForAnAssignment(final long assignmentId) {
        requireFlavor("classroom/list-accepted-assignments-for-an-assignment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }

    /**
     * Get assignment grades ({@code GET /assignments/{assignment_id}/grades}).
     *
     * @param assignmentId the assignment id
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2026_05_22)
    public void getAssignmentGrades(final long assignmentId) {
        requireFlavor("classroom/get-assignment-grades", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }

    /**
     * List classrooms ({@code GET /classrooms}).
     *
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2026_05_22)
    public void listClassrooms() {
        requireFlavor("classroom/list-classrooms", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }

    /**
     * Get aclassroom ({@code GET /classrooms/{classroom_id}}).
     *
     * @param classroomId the classroom id
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2026_05_22)
    public void getAClassroom(final long classroomId) {
        requireFlavor("classroom/get-a-classroom", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }

    /**
     * List assignments for aclassroom ({@code GET /classrooms/{classroom_id}/assignments}).
     *
     * @param classroomId the classroom id
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2026_05_22)
    public void listAssignmentsForAClassroom(final long classroomId) {
        requireFlavor("classroom/list-assignments-for-a-classroom", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }
}
