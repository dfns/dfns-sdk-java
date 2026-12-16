package co.dfns.sdk.policies;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.policies.model.*;
import java.util.Map;
import java.util.List;
import co.dfns.sdk.PaginatedList;

public class PoliciesClient {
    private final DfnsHttpClient httpClient;

    public PoliciesClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** Get Policy */
    public Policy getPolicy(String policyId) {
        return httpClient.get("/v2/policies/" + policyId, java.util.Map.of(), Policy.class);
    }

    /** Update Policy */
    public Policy updatePolicy(String policyId, Object body) {
        return httpClient.put("/v2/policies/" + policyId, java.util.Map.of(), body, Policy.class, true);
    }

    /** Delete Policy */
    public Policy deletePolicy(String policyId) {
        return httpClient.delete("/v2/policies/" + policyId, java.util.Map.of(), null, Policy.class, true);
    }

    /** @deprecated Use {@link #deletePolicy} instead. */
    @Deprecated
    public Policy archivePolicy(String policyId) {
        return deletePolicy(policyId);
    }

    /** Create Approval Decision */
    public PolicyApproval createApprovalDecision(String approvalId, CreateApprovalDecisionRequest body) {
        return httpClient.post("/v2/policy-approvals/" + approvalId + "/decisions", java.util.Map.of(), body, PolicyApproval.class, true);
    }

    /** List Policies */
    public ListPoliciesResponse listPolicies(ListPoliciesQuery query) {
        return httpClient.get("/v2/policies", query.toMap(), ListPoliciesResponse.class);
    }

    /** Create Policy */
    public Policy createPolicy(Object body) {
        return httpClient.post("/v2/policies", java.util.Map.of(), body, Policy.class, true);
    }

    /** Get Sumsub Travel Rule public key */
    public GetSumsubTravelRulePublicKeyResponse getSumsubTravelRulePublicKey() {
        return httpClient.get("/v2/policies/travel-rule/sumsub/public-key", java.util.Map.of(), GetSumsubTravelRulePublicKeyResponse.class);
    }

    /** Get Approval */
    public PolicyApproval getApproval(String approvalId) {
        return httpClient.get("/v2/policy-approvals/" + approvalId, java.util.Map.of(), PolicyApproval.class);
    }

    /** List Approvals */
    public PaginatedList<PolicyApproval> listApprovals(ListApprovalsQuery query) {
        return httpClient.get("/v2/policy-approvals", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<PolicyApproval>>() {});
    }

    /** Look up the Sumsub Travel Rule VASP of a wallet address */
    public Object lookupSumsubTravelRuleVasp(LookupSumsubTravelRuleVaspRequest body) {
        return httpClient.post("/v2/policies/travel-rule/sumsub/vasp-lookup", java.util.Map.of(), body, Object.class, false);
    }
}
