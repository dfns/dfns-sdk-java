package co.dfns.sdk.permissions;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.permissions.model.*;
import java.util.Map;

public class PermissionsClient {
    private final DfnsHttpClient httpClient;

    public PermissionsClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** Archive Permission */
    public Permission archivePermission(String permissionId, ArchivePermissionRequest body) {
        return httpClient.put("/permissions/" + permissionId + "/archive", java.util.Map.of(), body, Permission.class, true);
    }

    /** Get Permission */
    public Permission getPermission(String permissionId) {
        return httpClient.get("/permissions/" + permissionId, java.util.Map.of(), Permission.class);
    }

    /** Update Permission */
    public Permission updatePermission(String permissionId, UpdatePermissionRequest body) {
        return httpClient.put("/permissions/" + permissionId, java.util.Map.of(), body, Permission.class, true);
    }

    /** Delete Permission */
    @SuppressWarnings("unchecked")
    public Map<String, Object> deletePermission(String permissionId) {
        return httpClient.delete("/permissions/" + permissionId, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** List Permission Assignments */
    public ListAssignmentsResponse listAssignments(String permissionId, ListAssignmentsQuery query) {
        return httpClient.get("/permissions/" + permissionId + "/assignments", query.toMap(), ListAssignmentsResponse.class);
    }

    /** @deprecated Use {@link #listAssignments} instead. */
    @Deprecated
    public ListAssignmentsResponse listPermissionAssignments(String permissionId, ListAssignmentsQuery query) {
        return listAssignments(permissionId, query);
    }

    /** Assign Permission */
    public AssignPermissionResponse assignPermission(String permissionId, AssignPermissionRequest body) {
        return httpClient.post("/permissions/" + permissionId + "/assignments", java.util.Map.of(), body, AssignPermissionResponse.class, true);
    }

    /** @deprecated Use {@link #assignPermission} instead. */
    @Deprecated
    public AssignPermissionResponse createAssignment(String permissionId, AssignPermissionRequest body) {
        return assignPermission(permissionId, body);
    }

    /** List Permissions */
    public ListPermissionsResponse listPermissions(ListPermissionsQuery query) {
        return httpClient.get("/permissions", query.toMap(), ListPermissionsResponse.class);
    }

    /** Create Permission */
    public Permission createPermission(CreatePermissionRequest body) {
        return httpClient.post("/permissions", java.util.Map.of(), body, Permission.class, true);
    }

    /** Revoke Permission */
    public Void revokePermission(String permissionId, String assignmentId, RevokePermissionRequest body) {
        return httpClient.delete("/permissions/" + permissionId + "/assignments/" + assignmentId, java.util.Map.of(), body, Void.class, true);
    }

    /** @deprecated Use {@link #revokePermission} instead. */
    @Deprecated
    public Void deleteAssignment(String permissionId, String assignmentId, RevokePermissionRequest body) {
        return revokePermission(permissionId, assignmentId, body);
    }
}
