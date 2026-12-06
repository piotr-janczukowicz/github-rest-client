package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubManageMaintenanceStatusBuilder {

    private String hostname;
    private String uuid;
    private GitHubManageMaintenanceStatusStatus status;
    private Instant scheduledTime;
    private List<GitHubManageMaintenanceStatusConnectionService> connectionServices;
    private Boolean canUnsetMaintenance;
    private List<String> ipExceptionList;
    private String maintenanceModeMessage;

    private GitHubManageMaintenanceStatusBuilder() {}

    public static GitHubManageMaintenanceStatusBuilder builder() {
        return new GitHubManageMaintenanceStatusBuilder();
    }

    public static GitHubManageMaintenanceStatusBuilder builder(final GitHubManageMaintenanceStatus from) {
        return new GitHubManageMaintenanceStatusBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .status(from.status())
                .scheduledTime(from.scheduledTime())
                .connectionServices(from.connectionServices())
                .canUnsetMaintenance(from.canUnsetMaintenance())
                .ipExceptionList(from.ipExceptionList())
                .maintenanceModeMessage(from.maintenanceModeMessage());
    }

    public GitHubManageMaintenanceStatusBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder status(final GitHubManageMaintenanceStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder scheduledTime(final Instant scheduledTime) {
        this.scheduledTime = scheduledTime;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder connectionServices(final List<GitHubManageMaintenanceStatusConnectionService> connectionServices) {
        this.connectionServices = connectionServices;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder canUnsetMaintenance(final Boolean canUnsetMaintenance) {
        this.canUnsetMaintenance = canUnsetMaintenance;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder ipExceptionList(final List<String> ipExceptionList) {
        this.ipExceptionList = ipExceptionList;
        return this;
    }

    public GitHubManageMaintenanceStatusBuilder maintenanceModeMessage(final String maintenanceModeMessage) {
        this.maintenanceModeMessage = maintenanceModeMessage;
        return this;
    }

    public GitHubManageMaintenanceStatus build() {
        return new GitHubManageMaintenanceStatus(hostname, uuid, status, scheduledTime, connectionServices, canUnsetMaintenance, ipExceptionList, maintenanceModeMessage);
    }
}
