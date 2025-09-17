package com.tryg.lokau2_api.dot;

public class UpdateLukketRequest {
    private String type;
    private String selskapsKode;
    private String policyHolderId;
    private String regnr;

    public UpdateLukketRequest(
            String type,
            String selskapsKode,
            String policyHolderId,
            String regnr) {
        this.type = type;
        this.selskapsKode = selskapsKode;
        this.policyHolderId = policyHolderId;
        this.regnr = regnr;
    }

    public String getSelskapsKode() {
        return selskapsKode;
    }

    public void setSelskapsKode(String selskapsKode) {
        this.selskapsKode = selskapsKode;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRegnr() {
        return regnr;
    }

    public String getPolicyHolderId() {
        return policyHolderId;
    }

    public void setPolicyHolderId(String policyHolderId) {
        this.policyHolderId = policyHolderId;
    }

    public void setRegnr(String regnr) {
        this.regnr = regnr;
    }
}