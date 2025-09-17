package com.tryg.lokau2_api.dot;

import java.time.LocalDateTime;

public class WorkListResponse {
    private String agreementnr; // Transformed from "beskrivelse"
    // private String worklistItemId;
    private String regnr;
    private Long eierFdato;
    private String policyHolderId;
    private LocalDateTime innkommet;
    private String type;
    private String segment;
    // private String selskapsKode;

    // Constructor
    public WorkListResponse(
            String agreementnr,
            String regnr,
            Long eierFdato,
            String policyHolderId,
            String selskapsKode,
            LocalDateTime innkommet,
            String type,
            String segment) {

        this.agreementnr = agreementnr;
        this.regnr = regnr;
        this.eierFdato = eierFdato;
        this.policyHolderId = policyHolderId;
        // this.worklistItemId = worklistItemId;
        this.innkommet = innkommet;
        this.type = type;
        // this.selskapsKode = selskapsKode;
        this.segment = segment;
    }

    // Getters and Setters (or use Lombok @Getter/@Setter to avoid boilerplate)
    public String getAgreementnr() {
        return agreementnr;
    }

    public void setAgreementnr(String agreementnr) {
        this.agreementnr = agreementnr;
    }

    /*
     * public String getSelskspsKode(){
     * return selskapsKode;
     * }
     * 
     * public void setSelskapsKode(String selskapsKode){
     * this.selskapsKode = selskapsKode;
     * }
     */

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

    public Long getEierFdato() {
        return eierFdato;
    }

    public void setEierFdato(Long eierFdato) {
        this.eierFdato = eierFdato;
    }

    /*
     * public String getWorklistItemId() {
     * return worklistItemId;
     * }
     * 
     * public void setWorklistItemId(String worklistItemId) {
     * this.worklistItemId = worklistItemId;
     * }
     */

    public LocalDateTime getInnkommet() {
        return innkommet;
    }

    public void setInnkommet(LocalDateTime innkommet) {
        this.innkommet = innkommet;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }
}
