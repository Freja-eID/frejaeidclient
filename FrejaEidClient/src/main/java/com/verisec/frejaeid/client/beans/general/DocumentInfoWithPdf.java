package com.verisec.frejaeid.client.beans.general;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.verisec.frejaeid.client.enums.Country;
import com.verisec.frejaeid.client.enums.DocumentType;

import java.util.Objects;

public class DocumentInfoWithPdf {
    private final SsnUserInfo ssn;
    private final BasicUserInfo basicUserInfo;
    private final String dateOfBirth;
    private final String gender;
    private final DocumentType type;
    private final Country country;
    private final String serialNumber;
    private final String expirationDate;
    private final String nationality;
    private final String pdf;
    private final String documentPhoto;
    private final String nfcIdPhoto;

    public DocumentInfoWithPdf(SsnUserInfo ssn, BasicUserInfo basicUserInfo, String dateOfBirth, String gender,
                               DocumentType type, String serialNumber, Country country, String expirationDate,
                               String pdf, String documentPhoto, String nfcIdPhoto) {
        this(ssn, basicUserInfo, dateOfBirth, gender, type, serialNumber, country, expirationDate, null,
             pdf, documentPhoto, nfcIdPhoto);
    }

    @JsonCreator
    public DocumentInfoWithPdf(
            @JsonProperty("ssn") SsnUserInfo ssn,
            @JsonProperty("basicUserInfo") BasicUserInfo basicUserInfo,
            @JsonProperty("dateOfBirth") String dateOfBirth,
            @JsonProperty("gender") String gender,
            @JsonProperty("type") DocumentType type,
            @JsonProperty("serialNumber") String serialNumber,
            @JsonProperty("country") Country country,
            @JsonProperty("expirationDate") String expirationDate,
            @JsonProperty("nationality") String nationality,
            @JsonProperty("pdf") String pdf,
            @JsonProperty("documentPhoto") String documentPhoto,
            @JsonProperty("nfcIdPhoto") String nfcIdPhoto) {
        this.ssn = ssn;
        this.basicUserInfo = basicUserInfo;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.type = type;
        this.serialNumber = serialNumber;
        this.country = country;
        this.expirationDate = expirationDate;
        this.nationality = nationality;
        this.pdf = pdf;
        this.documentPhoto = documentPhoto;
        this.nfcIdPhoto = nfcIdPhoto;
    }

    public SsnUserInfo getSsn() {
        return ssn;
    }

    public BasicUserInfo getBasicUserInfo() {
        return basicUserInfo;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public DocumentType getType() {
        return type;
    }

    public Country getCountry() {
        return country;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    /**
     * For Swedish national IDs, the API returns {@code SE} for Swedish nationality
     * or {@code NON_SE} for non-Swedish nationality. Future values are preserved.
     *
     * @return the nationality value supplied by the API, or {@code null} if omitted
     */
    public String getNationality() {
        return nationality;
    }

    public String getPdf() {
        return pdf;
    }

    public String getDocumentPhoto() {
        return documentPhoto;
    }

    public String getNfcIdPhoto() {
        return nfcIdPhoto;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DocumentInfoWithPdf that = (DocumentInfoWithPdf) o;
        return Objects.equals(ssn, that.ssn) &&
                Objects.equals(basicUserInfo, that.basicUserInfo) &&
                Objects.equals(dateOfBirth, that.dateOfBirth) &&
                Objects.equals(gender, that.gender) &&
                type == that.type &&
                country == that.country &&
                Objects.equals(serialNumber, that.serialNumber) &&
                Objects.equals(expirationDate, that.expirationDate) &&
                Objects.equals(nationality, that.nationality) &&
                Objects.equals(pdf, that.pdf) &&
                Objects.equals(documentPhoto, that.documentPhoto) &&
                Objects.equals(nfcIdPhoto, that.nfcIdPhoto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ssn, basicUserInfo, dateOfBirth, gender,
                type, country, serialNumber, expirationDate, nationality, pdf, documentPhoto, nfcIdPhoto);
    }
}
