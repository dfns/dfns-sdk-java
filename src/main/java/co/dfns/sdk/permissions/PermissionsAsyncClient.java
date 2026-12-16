package co.dfns.sdk.permissions;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.permissions.model.*;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class PermissionsAsyncClient {
    private final DfnsHttpClient httpClient;

    public PermissionsAsyncClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** Archive Permission */
    public CompletableFuture<Permission> archivePermission(String permissionId, ArchivePermissionRequest body) {
        return httpClient.putAsync("/permissions/" + permissionId + "/archive", java.util.Map.of(), body, Permission.class, true);
    }

    /** Get Permission */
    public CompletableFuture<Permission> getPermission(String permissionId) {
        return httpClient.getAsync("/permissions/" + permissionId, java.util.Map.of(), Permission.class);
    }

    /** Update Permission */
    public CompletableFuture<Permission> updatePermission(String permissionId, UpdatePermissionRequest body) {
        return httpClient.putAsync("/permissions/" + permissionId, java.util.Map.of(), body, Permission.class, true);
    }

    /** Delete Permission */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> deletePermission(String permissionId) {
        return httpClient.deleteAsync("/permissions/" + permissionId, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** List Permission Assignments */
    public CompletableFuture<ListAssignmentsResponse> listAssignments(String permissionId, ListAssignmentsQuery query) {
        return httpClient.getAsync("/permissions/" + permissionId + "/assignments", query.toMap(), ListAssignmentsResponse.class);
    }

    /** @deprecated Use {@link #listAssignments} instead. */
    @Deprecated
    public CompletableFuture<ListAssignmentsResponse> listPermissionAssignments(String permissionId, ListAssignmentsQuery query) {
        return listAssignments(permissionId, query);
    }

    /** Assign Permission */
    public CompletableFuture<AssignPermissionResponse> assignPermission(String permissionId, AssignPermissionRequest body) {
        return httpClient.postAsync("/permissions/" + permissionId + "/assignments", java.util.Map.of(), body, AssignPermissionResponse.class, true);
    }

    /** @deprecated Use {@link #assignPermission} instead. */
    @Deprecated
    public CompletableFuture<AssignPermissionResponse> createAssignment(String permissionId, AssignPermissionRequest body) {
        return assignPermission(permissionId, body);
    }

    /** List Permissions */
    public CompletableFuture<ListPermissionsResponse> listPermissions(ListPermissionsQuery query) {
        return httpClient.getAsync("/permissions", query.toMap(), ListPermissionsResponse.class);
    }

    /** Create Permission */
    public CompletableFuture<Permission> createPermission(CreatePermissionRequest body) {
        return httpClient.postAsync("/permissions", java.util.Map.of(), body, Permission.class, true);
    }

    /** Revoke Permission */
    public CompletableFuture<Void> revokePermission(String permissionId, String assignmentId, RevokePermissionRequest body) {
        return httpClient.deleteAsync("/permissions/" + permissionId + "/assignments/" + assignmentId, java.util.Map.of(), body, Void.class, true);
    }

    /** @deprecated Use {@link #revokePermission} instead. */
    @Deprecated
    public CompletableFuture<Void> deleteAssignment(String permissionId, String assignmentId, RevokePermissionRequest body) {
        return revokePermission(permissionId, assignmentId, body);
    }
}
