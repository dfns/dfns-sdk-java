package co.dfns.sdk.auth;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.auth.model.*;
import java.util.Map;
import java.util.List;
import co.dfns.sdk.PaginatedList;
import java.util.concurrent.CompletableFuture;

public class AuthAsyncClient {
    private final DfnsHttpClient httpClient;

    public AuthAsyncClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** Create User Action Signature */
    public CompletableFuture<CreateUserActionSignatureResponse> createUserActionSignature(CreateUserActionSignatureRequest body) {
        return httpClient.postAsync("/auth/action", java.util.Map.of(), body, CreateUserActionSignatureResponse.class, false);
    }

    /** Create User Action Challenge */
    public CompletableFuture<CreateUserActionChallengeResponse> createUserActionChallenge(CreateUserActionChallengeRequest body) {
        return httpClient.postAsync("/auth/action/init", java.util.Map.of(), body, CreateUserActionChallengeResponse.class, false);
    }

    /** List Audit Logs */
    public CompletableFuture<Object> listAuditLogs(ListAuditLogsQuery query) {
        return httpClient.getAsync("/auth/action/logs", query.toMap(), Object.class);
    }

    /** Get Audit Log */
    public CompletableFuture<AuditLog> getAuditLog(Object id) {
        return httpClient.getAsync("/auth/action/logs/" + id, java.util.Map.of(), AuditLog.class);
    }

    /** List Credentials */
    public CompletableFuture<ListCredentialsResponse> listCredentials() {
        return httpClient.getAsync("/auth/credentials", java.util.Map.of(), ListCredentialsResponse.class);
    }

    /** Create Credential */
    public CompletableFuture<Credential> createCredential(Object body) {
        return httpClient.postAsync("/auth/credentials", java.util.Map.of(), body, Credential.class, true);
    }

    /** Create Credential Challenge */
    public CompletableFuture<Object> createCredentialChallenge(CreateCredentialChallengeRequest body) {
        return httpClient.postAsync("/auth/credentials/init", java.util.Map.of(), body, Object.class, false);
    }

    /** Activate Credential */
    public CompletableFuture<ActivateCredentialResponse> activateCredential(ActivateCredentialRequest body) {
        return httpClient.putAsync("/auth/credentials/activate", java.util.Map.of(), body, ActivateCredentialResponse.class, true);
    }

    /** Delete Credential */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> deleteCredential(String credentialUuid) {
        return httpClient.deleteAsync("/auth/credentials/" + credentialUuid, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** @deprecated Use {@link #deleteCredential} instead. */
    @Deprecated
    public CompletableFuture<Map<String, Object>> archiveCredential(String credentialUuid) {
        return deleteCredential(credentialUuid);
    }

    /** Deactivate Credential */
    public CompletableFuture<DeactivateCredentialResponse> deactivateCredential(DeactivateCredentialRequest body) {
        return httpClient.putAsync("/auth/credentials/deactivate", java.util.Map.of(), body, DeactivateCredentialResponse.class, true);
    }

    /** Create Credential Code */
    public CompletableFuture<CreateCredentialCodeResponse> createCredentialCode(CreateCredentialCodeRequest body) {
        return httpClient.postAsync("/auth/credentials/code", java.util.Map.of(), body, CreateCredentialCodeResponse.class, true);
    }

    /** Create Credential Challenge With Code */
    public CompletableFuture<Object> createCredentialChallengeWithCode(CreateCredentialChallengeWithCodeRequest body) {
        return httpClient.postAsync("/auth/credentials/code/init", java.util.Map.of(), body, Object.class, false);
    }

    /** Create Credential With Code */
    public CompletableFuture<Credential> createCredentialWithCode(Object body) {
        return httpClient.postAsync("/auth/credentials/code/verify", java.util.Map.of(), body, Credential.class, false);
    }

    /** Release Password Protected Key */
    public CompletableFuture<ReleasePasswordProtectedKeyResponse> releasePasswordProtectedKey(ReleasePasswordProtectedKeyRequest body) {
        return httpClient.postAsync("/auth/credentials/ppk/release", java.util.Map.of(), body, ReleasePasswordProtectedKeyResponse.class, false);
    }

    /** Create Login Challenge */
    public CompletableFuture<CreateLoginChallengeResponse> createLoginChallenge(CreateLoginChallengeRequest body) {
        return httpClient.postAsync("/auth/login/init", java.util.Map.of(), body, CreateLoginChallengeResponse.class, false);
    }

    /** Delegated Login */
    public CompletableFuture<DelegatedLoginResponse> delegatedLogin(DelegatedLoginRequest body) {
        return httpClient.postAsync("/auth/login/delegated", java.util.Map.of(), body, DelegatedLoginResponse.class, true);
    }

    /** Complete User Login */
    public CompletableFuture<Object> login(LoginRequest body) {
        return httpClient.postAsync("/auth/login", java.util.Map.of(), body, Object.class, false);
    }

    /** @deprecated Use {@link #login} instead. */
    @Deprecated
    public CompletableFuture<Object> completeUserLogin(LoginRequest body) {
        return login(body);
    }

    /** Logout */
    public CompletableFuture<LogoutResponse> logout(LogoutRequest body) {
        return httpClient.putAsync("/auth/logout", java.util.Map.of(), body, LogoutResponse.class, false);
    }

    /** Oidc Login Credentials */
    public CompletableFuture<Credential> oidcLoginCredentials(Object body) {
        return httpClient.postAsync("/auth/login/oidc/credentials", java.util.Map.of(), body, Credential.class, false);
    }

    /** Complete OIDC Login */
    public CompletableFuture<OidcLoginResponse> oidcLogin(OidcLoginRequest body) {
        return httpClient.postAsync("/auth/login/oidc", java.util.Map.of(), body, OidcLoginResponse.class, false);
    }

    /** @deprecated Use {@link #oidcLogin} instead. */
    @Deprecated
    public CompletableFuture<OidcLoginResponse> completeOidcLogin(OidcLoginRequest body) {
        return oidcLogin(body);
    }

    /** Initiate OIDC Login */
    public CompletableFuture<OidcLoginInitResponse> oidcLoginInit(OidcLoginInitRequest body) {
        return httpClient.postAsync("/auth/login/oidc/init", java.util.Map.of(), body, OidcLoginInitResponse.class, false);
    }

    /** @deprecated Use {@link #oidcLoginInit} instead. */
    @Deprecated
    public CompletableFuture<OidcLoginInitResponse> initiateOidcLogin(OidcLoginInitRequest body) {
        return oidcLoginInit(body);
    }

    /** Send Login Code */
    public CompletableFuture<SendLoginCodeResponse> sendLoginCode(SendLoginCodeRequest body) {
        return httpClient.postAsync("/auth/login/code", java.util.Map.of(), body, SendLoginCodeResponse.class, false);
    }

    /** Social Login */
    public CompletableFuture<SocialLoginResponse> socialLogin(SocialLoginRequest body) {
        return httpClient.postAsync("/auth/login/social", java.util.Map.of(), body, SocialLoginResponse.class, false);
    }

    /** Complete SSO Login */
    public CompletableFuture<SsoLoginResponse> ssoLogin(SsoLoginRequest body) {
        return httpClient.postAsync("/auth/login/sso", java.util.Map.of(), body, SsoLoginResponse.class, false);
    }

    /** @deprecated Use {@link #ssoLogin} instead. */
    @Deprecated
    public CompletableFuture<SsoLoginResponse> completeSsoLogin(SsoLoginRequest body) {
        return ssoLogin(body);
    }

    /** Initiate SSO Login */
    public CompletableFuture<SsoLoginInitResponse> ssoLoginInit(SsoLoginInitRequest body) {
        return httpClient.postAsync("/auth/login/sso/init", java.util.Map.of(), body, SsoLoginInitResponse.class, false);
    }

    /** @deprecated Use {@link #ssoLoginInit} instead. */
    @Deprecated
    public CompletableFuture<SsoLoginInitResponse> initiateSsoLogin(SsoLoginInitRequest body) {
        return ssoLoginInit(body);
    }

    /** Create Secrets Import Session */
    public CompletableFuture<CreateSecretsImportSessionResponse> createSecretsImportSession() {
        return httpClient.postAsync("/auth/secrets/import-sessions", java.util.Map.of(), null, CreateSecretsImportSessionResponse.class, false);
    }

    /** Exchange Access Token */
    public CompletableFuture<ExchangeAccessTokenResponse> exchangeAccessToken(ExchangeAccessTokenRequest body) {
        return httpClient.postAsync("/auth/tokens", java.util.Map.of(), body, ExchangeAccessTokenResponse.class, false);
    }

    /** List Personal Access Tokens */
    public CompletableFuture<ListPersonalAccessTokensResponse> listPersonalAccessTokens() {
        return httpClient.getAsync("/auth/pats", java.util.Map.of(), ListPersonalAccessTokensResponse.class);
    }

    /** Create Personal Access Token */
    public CompletableFuture<CreatePersonalAccessTokenResponse> createPersonalAccessToken(CreatePersonalAccessTokenRequest body) {
        return httpClient.postAsync("/auth/pats", java.util.Map.of(), body, CreatePersonalAccessTokenResponse.class, true);
    }

    /** Get Personal Access Token */
    public CompletableFuture<PersonalAccessToken> getPersonalAccessToken(String tokenId) {
        return httpClient.getAsync("/auth/pats/" + tokenId, java.util.Map.of(), PersonalAccessToken.class);
    }

    /** Update Personal Access Token */
    public CompletableFuture<PersonalAccessToken> updatePersonalAccessToken(String tokenId, UpdatePersonalAccessTokenRequest body) {
        return httpClient.putAsync("/auth/pats/" + tokenId, java.util.Map.of(), body, PersonalAccessToken.class, true);
    }

    /** Delete Personal Access Token */
    public CompletableFuture<PersonalAccessToken> deletePersonalAccessToken(String tokenId) {
        return httpClient.deleteAsync("/auth/pats/" + tokenId, java.util.Map.of(), null, PersonalAccessToken.class, true);
    }

    /** @deprecated Use {@link #deletePersonalAccessToken} instead. */
    @Deprecated
    public CompletableFuture<PersonalAccessToken> archivePersonalAccessToken(String tokenId) {
        return deletePersonalAccessToken(tokenId);
    }

    /** Activate Personal Access Token */
    public CompletableFuture<PersonalAccessToken> activatePersonalAccessToken(String tokenId) {
        return httpClient.putAsync("/auth/pats/" + tokenId + "/activate", java.util.Map.of(), null, PersonalAccessToken.class, true);
    }

    /** Deactivate Personal Access Token */
    public CompletableFuture<PersonalAccessToken> deactivatePersonalAccessToken(String tokenId) {
        return httpClient.putAsync("/auth/pats/" + tokenId + "/deactivate", java.util.Map.of(), null, PersonalAccessToken.class, true);
    }

    /** Create Delegated Recovery Challenge */
    public CompletableFuture<CreateDelegatedRecoveryChallengeResponse> createDelegatedRecoveryChallenge(CreateDelegatedRecoveryChallengeRequest body) {
        return httpClient.postAsync("/auth/recover/user/delegated", java.util.Map.of(), body, CreateDelegatedRecoveryChallengeResponse.class, true);
    }

    /** Recover User */
    public CompletableFuture<RecoverResponse> recover(RecoverRequest body) {
        return httpClient.postAsync("/auth/recover/user", java.util.Map.of(), body, RecoverResponse.class, false);
    }

    /** @deprecated Use {@link #recover} instead. */
    @Deprecated
    public CompletableFuture<RecoverResponse> recoverUser(RecoverRequest body) {
        return recover(body);
    }

    /** Create Recovery Challenge */
    public CompletableFuture<CreateRecoveryChallengeResponse> createRecoveryChallenge(CreateRecoveryChallengeRequest body) {
        return httpClient.postAsync("/auth/recover/user/init", java.util.Map.of(), body, CreateRecoveryChallengeResponse.class, false);
    }

    /** Send Recovery Code Email */
    public CompletableFuture<SendRecoveryCodeResponse> sendRecoveryCode(SendRecoveryCodeRequest body) {
        return httpClient.postAsync("/auth/recover/user/code", java.util.Map.of(), body, SendRecoveryCodeResponse.class, false);
    }

    /** @deprecated Use {@link #sendRecoveryCode} instead. */
    @Deprecated
    public CompletableFuture<SendRecoveryCodeResponse> sendRecoveryCodeEmail(SendRecoveryCodeRequest body) {
        return sendRecoveryCode(body);
    }

    /** Create Delegated Registration Challenge */
    public CompletableFuture<CreateDelegatedRegistrationChallengeResponse> createDelegatedRegistrationChallenge(CreateDelegatedRegistrationChallengeRequest body) {
        return httpClient.postAsync("/auth/registration/delegated", java.util.Map.of(), body, CreateDelegatedRegistrationChallengeResponse.class, true);
    }

    /** Create Registration Challenge */
    public CompletableFuture<CreateRegistrationChallengeResponse> createRegistrationChallenge(CreateRegistrationChallengeRequest body) {
        return httpClient.postAsync("/auth/registration/init", java.util.Map.of(), body, CreateRegistrationChallengeResponse.class, false);
    }

    /** Create Social Registration Challenge */
    public CompletableFuture<CreateSocialRegistrationChallengeResponse> createSocialRegistrationChallenge(CreateSocialRegistrationChallengeRequest body) {
        return httpClient.postAsync("/auth/registration/social", java.util.Map.of(), body, CreateSocialRegistrationChallengeResponse.class, false);
    }

    /** Complete User Registration */
    public CompletableFuture<RegisterResponse> register(RegisterRequest body) {
        return httpClient.postAsync("/auth/registration", java.util.Map.of(), body, RegisterResponse.class, false);
    }

    /** @deprecated Use {@link #register} instead. */
    @Deprecated
    public CompletableFuture<RegisterResponse> completeUserRegistration(RegisterRequest body) {
        return register(body);
    }

    /** Complete End User Registration with Wallets */
    public CompletableFuture<RegisterEndUserResponse> registerEndUser(RegisterEndUserRequest body) {
        return httpClient.postAsync("/auth/registration/enduser", java.util.Map.of(), body, RegisterEndUserResponse.class, false);
    }

    /** @deprecated Use {@link #registerEndUser} instead. */
    @Deprecated
    public CompletableFuture<RegisterEndUserResponse> completeEndUserRegistrationWithWallets(RegisterEndUserRequest body) {
        return registerEndUser(body);
    }

    /** Resend Registration Code */
    public CompletableFuture<ResendRegistrationCodeResponse> resendRegistrationCode(ResendRegistrationCodeRequest body) {
        return httpClient.putAsync("/auth/registration/code", java.util.Map.of(), body, ResendRegistrationCodeResponse.class, false);
    }

    /** List Service Accounts */
    public CompletableFuture<ListServiceAccountsResponse> listServiceAccounts() {
        return httpClient.getAsync("/auth/service-accounts", java.util.Map.of(), ListServiceAccountsResponse.class);
    }

    /** Create Service Account */
    public CompletableFuture<CreateServiceAccountResponse> createServiceAccount(CreateServiceAccountRequest body) {
        return httpClient.postAsync("/auth/service-accounts", java.util.Map.of(), body, CreateServiceAccountResponse.class, true);
    }

    /** Get Service Account */
    public CompletableFuture<GetServiceAccountResponse> getServiceAccount(String serviceAccountId) {
        return httpClient.getAsync("/auth/service-accounts/" + serviceAccountId, java.util.Map.of(), GetServiceAccountResponse.class);
    }

    /** Update Service Account */
    public CompletableFuture<UpdateServiceAccountResponse> updateServiceAccount(String serviceAccountId, UpdateServiceAccountRequest body) {
        return httpClient.putAsync("/auth/service-accounts/" + serviceAccountId, java.util.Map.of(), body, UpdateServiceAccountResponse.class, true);
    }

    /** Delete Service Account */
    public CompletableFuture<DeleteServiceAccountResponse> deleteServiceAccount(String serviceAccountId, DeleteServiceAccountQuery query) {
        return httpClient.deleteAsync("/auth/service-accounts/" + serviceAccountId, query.toMap(), null, DeleteServiceAccountResponse.class, true);
    }

    /** @deprecated Use {@link #deleteServiceAccount} instead. */
    @Deprecated
    public CompletableFuture<DeleteServiceAccountResponse> archiveServiceAccount(String serviceAccountId, DeleteServiceAccountQuery query) {
        return deleteServiceAccount(serviceAccountId, query);
    }

    /** Activate Service Account */
    public CompletableFuture<ActivateServiceAccountResponse> activateServiceAccount(String serviceAccountId) {
        return httpClient.putAsync("/auth/service-accounts/" + serviceAccountId + "/activate", java.util.Map.of(), null, ActivateServiceAccountResponse.class, true);
    }

    /** Deactivate Service Account */
    public CompletableFuture<DeactivateServiceAccountResponse> deactivateServiceAccount(String serviceAccountId, DeactivateServiceAccountRequest body) {
        return httpClient.putAsync("/auth/service-accounts/" + serviceAccountId + "/deactivate", java.util.Map.of(), body, DeactivateServiceAccountResponse.class, true);
    }

    /** Create Service Account Credential */
    public CompletableFuture<Credential> createServiceAccountCredential(CreateServiceAccountCredentialRequest body) {
        return httpClient.postAsync("/auth/service-accounts/credentials", java.util.Map.of(), body, Credential.class, true);
    }

    /** Delete Service Account Credential */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> deleteServiceAccountCredential(String credentialUuid) {
        return httpClient.deleteAsync("/auth/service-accounts/credentials/" + credentialUuid, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** Activate User */
    public CompletableFuture<User> activateUser(String userId) {
        return httpClient.putAsync("/auth/users/" + userId + "/activate", java.util.Map.of(), null, User.class, true);
    }

    /** Deactivate User */
    public CompletableFuture<User> deactivateUser(String userId, DeactivateUserRequest body) {
        return httpClient.putAsync("/auth/users/" + userId + "/deactivate", java.util.Map.of(), body, User.class, true);
    }

    /** Get User */
    public CompletableFuture<User> getUser(String userId) {
        return httpClient.getAsync("/auth/users/" + userId, java.util.Map.of(), User.class);
    }

    /** Update User */
    public CompletableFuture<User> updateUser(String userId, UpdateUserRequest body) {
        return httpClient.putAsync("/auth/users/" + userId, java.util.Map.of(), body, User.class, true);
    }

    /** Delete User */
    public CompletableFuture<User> deleteUser(String userId) {
        return httpClient.deleteAsync("/auth/users/" + userId, java.util.Map.of(), null, User.class, true);
    }

    /** @deprecated Use {@link #deleteUser} instead. */
    @Deprecated
    public CompletableFuture<User> archiveUser(String userId) {
        return deleteUser(userId);
    }

    /** List Users */
    public CompletableFuture<PaginatedList<User>> listUsers(ListUsersQuery query) {
        return httpClient.getAsync("/auth/users", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<User>>() {});
    }

    /** Create User */
    public CompletableFuture<User> createUser(CreateUserRequest body) {
        return httpClient.postAsync("/auth/users", java.util.Map.of(), body, User.class, true);
    }

    /** Invite Tenant User */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> inviteTenantUser(InviteTenantUserRequest body) {
        return httpClient.postAsync("/auth/users/invite", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** List User Groups */
    public CompletableFuture<PaginatedList<UserGroup>> listUserGroups(ListUserGroupsQuery query) {
        return httpClient.getAsync("/auth/user-groups", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<UserGroup>>() {});
    }

    /** Create User Group */
    public CompletableFuture<UserGroup> createUserGroup(CreateUserGroupRequest body) {
        return httpClient.postAsync("/auth/user-groups", java.util.Map.of(), body, UserGroup.class, true);
    }

    /** Get User Group */
    public CompletableFuture<UserGroup> getUserGroup(String userGroupId) {
        return httpClient.getAsync("/auth/user-groups/" + userGroupId, java.util.Map.of(), UserGroup.class);
    }

    /** Update User Group */
    public CompletableFuture<UserGroup> updateUserGroup(String userGroupId, UpdateUserGroupRequest body) {
        return httpClient.putAsync("/auth/user-groups/" + userGroupId, java.util.Map.of(), body, UserGroup.class, true);
    }

    /** Delete User Group */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> deleteUserGroup(String userGroupId) {
        return httpClient.deleteAsync("/auth/user-groups/" + userGroupId, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** List User Group Members */
    public CompletableFuture<PaginatedList<UserGroupMember>> listUserGroupMembers(String userGroupId, ListUserGroupMembersQuery query) {
        return httpClient.getAsync("/auth/user-groups/" + userGroupId + "/members", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<UserGroupMember>>() {});
    }

    /** Add User Group Members */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> addUserGroupMembers(String userGroupId, AddUserGroupMembersRequest body) {
        return httpClient.postAsync("/auth/user-groups/" + userGroupId + "/members", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** Remove User Group Members */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> removeUserGroupMembers(String userGroupId, RemoveUserGroupMembersRequest body) {
        return httpClient.deleteAsync("/auth/user-groups/" + userGroupId + "/members", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }
}
