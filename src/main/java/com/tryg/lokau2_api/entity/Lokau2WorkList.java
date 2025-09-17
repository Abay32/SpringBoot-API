package com.tryg.lokau2_api.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "lokau2_work_list")
public class Lokau2WorkList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Assuming there's a primary key column with auto-increment
    @Column(name = "WORKLISTITEM_ID", nullable = false, unique = true) // Replace with the actual primary key column
                                                                       // name, if applicable
    private String worklistItemId;

    @Column(name = "REGISTRERINGS_NUMMER", nullable = false)
    private String regnr;

    @Column(name = "INNKOMMET", nullable = false)
    private LocalDateTime innkommet;

    @Column(name = "KUNDE_FODSEL_ELLER_ORG_NUM", nullable = false)
    private Long eierFdato;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "BESKRIVELSE")
    private String beskrivelse;

    @Column(name = "SEGMENT")
    private String segment;

    @Column(name = "FORS_FODSEL_ELLER_ORG_NUM")
    private String policyHolderId;

    @Column(name = "SAKSBEHANDLER")
    private String saksbehandler;

    @Column(name = "ANTALL_RESERVASJONER")
    private Integer antallReservasjoner;

    @Column(name = "EIER_TILORDNET_DATO")
    private LocalDateTime eierTilordnetDato;

    @Column(name = "LUKKET")
    private Integer lukket;

    @Column(name = "SELSKAPS_KODE") // New field for selskaps_kode
    private String selskapsKode;

    // Getters and Setters
    public String getWorklistItemId() {
        return worklistItemId;
    }

    public void setWorklistItemId(String worklistItemId) {
        this.worklistItemId = worklistItemId;
    }

    public String getRegnr() {
        return regnr;
    }

    public void setRegnr(String regnr) {
        this.regnr = regnr;
    }

    public LocalDateTime getInnkommet() {
        return innkommet;
    }

    public void setInnkommet(LocalDateTime innkommet) {
        this.innkommet = innkommet;
    }

    public Long getEierFdato() {
        return eierFdato;
    }

    public void setEierFdato(Long eierFdato) {
        this.eierFdato = eierFdato;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBeskrivelse() {
        return beskrivelse;
    }

    public void setBeskrivelse(String beskrivelse) {
        this.beskrivelse = beskrivelse;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getPolicyHolderId() {
        return policyHolderId;
    }

    public void setPolicyHolderId(String policyHolderId) {
        this.policyHolderId = policyHolderId;
    }

    public String getSaksbehandler() {
        return saksbehandler;
    }

    public void setSaksbehandler(String saksbehandler) {
        this.saksbehandler = saksbehandler;
    }

    public Integer getAntallReservasjoner() {
        return antallReservasjoner;
    }

    public void setAntallReservasjoner(Integer antallReservasjoner) {
        this.antallReservasjoner = antallReservasjoner;
    }

    public LocalDateTime getEierTilordnetDato() {
        return eierTilordnetDato;
    }

    public void setEierTilordnetDato(LocalDateTime eierTilordnetDato) {
        this.eierTilordnetDato = eierTilordnetDato;
    }

    public Integer getLukket() {
        return lukket;
    }

    public void setLukket(Integer lukket) {
        this.lukket = lukket;
    }

    public String getSelskapsKode() {
        return selskapsKode;
    }

    public void setSelskapsKode(String selskapsKode) {
        this.selskapsKode = selskapsKode;
    }

}
