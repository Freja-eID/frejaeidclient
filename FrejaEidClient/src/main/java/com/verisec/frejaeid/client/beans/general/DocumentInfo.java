package com.verisec.frejaeid.client.beans.general;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.verisec.frejaeid.client.enums.Country;
import com.verisec.frejaeid.client.enums.DocumentType;

import java.util.Objects;

/**
 * DocumentInfo contains information about the user's physical document. It can be requested as
 * an attribute.
 */
public class DocumentInfo {

    private final DocumentType type;
    private final String serialNumber;
    private final Country country;
    /**
     * Document expiration date in YYYY-MM-DD format
     */
    private final String expirationDate;
    private final String nationality;

    public DocumentInfo(DocumentType type, String serialNumber, Country country, String expirationDate) {
        this(type, serialNumber, country, expirationDate, null);
    }

    @JsonCreator
    public DocumentInfo(@JsonProperty("type") DocumentType type,
                        @JsonProperty("serialNumber") String serialNumber,
                        @JsonProperty("country") Country country,
                        @JsonProperty("expirationDate") String expirationDate,
                        @JsonProperty("nationality") String nationality) {
        this.type = type;
        this.serialNumber = serialNumber;
        this.country = country;
        this.expirationDate = expirationDate;
        this.nationality = nationality;
    }

    public DocumentType getType() {
        return type;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public Country getCountry() {
        return country;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DocumentInfo that = (DocumentInfo) o;
        return type == that.type && Objects.equals(serialNumber, that.serialNumber) &&
                country == that.country && Objects.equals(expirationDate, that.expirationDate) &&
                Objects.equals(nationality, that.nationality);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, serialNumber, country, expirationDate, nationality);
    }

    @Override
    public String toString() {
        return "DocumentInfo{" +
                "documentType=" + type +
                ", serialNumber='" + serialNumber + '\'' +
                ", country=" + country +
                ", expirationDate='" + expirationDate + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}
