package com.verisec.frejaeid.client.beans.general;

import com.verisec.frejaeid.client.enums.Country;
import com.verisec.frejaeid.client.enums.DocumentType;
import com.verisec.frejaeid.client.exceptions.FrejaEidClientInternalException;
import com.verisec.frejaeid.client.util.JsonService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class DocumentNationalityTest {

    private final JsonService jsonService = new JsonService();

    @ParameterizedTest
    @ValueSource(strings = {"SE", "NON_SE", "UNKNOWN"})
    void readsNationalityFromBothAttributes(String nationality) throws FrejaEidClientInternalException {
        String json = "{\"document\":{\"type\":\"NATID\",\"country\":\"SE\",\"nationality\":\"" + nationality + "\"},"
                + "\"documentInfoWithPdf\":{\"type\":\"NATID\",\"country\":\"SE\",\"nationality\":\"" + nationality
                + "\",\"pdf\":\"pdf\",\"documentPhoto\":\"photo\",\"nfcIdPhoto\":\"nfc\"},"
                + "\"childrenDocumentInfoWithPdf\":[{\"type\":\"PASS\",\"country\":\"SE\"}]}";

        RequestedAttributes attributes = readAttributes(json);

        assertEquals(nationality, attributes.getDocument().getNationality());
        assertEquals(nationality, attributes.getDocumentInfoWithPdf().getNationality());
        assertEquals("pdf", attributes.getDocumentInfoWithPdf().getPdf());
        assertEquals("photo", attributes.getDocumentInfoWithPdf().getDocumentPhoto());
        assertEquals("nfc", attributes.getDocumentInfoWithPdf().getNfcIdPhoto());
        assertNull(attributes.getChildrenDocumentInfoWithPdf().get(0).getNationality());
        assertEquals(attributes, readAttributes(jsonService.serializeToJson(attributes)));
    }

    @Test
    void legacyDocumentsOmitNationality() throws FrejaEidClientInternalException {
        String json = "{\"document\":{\"type\":\"NATID\",\"country\":\"SE\"},"
                + "\"documentInfoWithPdf\":{\"type\":\"NATID\",\"country\":\"SE\",\"pdf\":\"pdf\"}}";

        RequestedAttributes attributes = readAttributes(json);

        assertNull(attributes.getDocument().getNationality());
        assertNull(attributes.getDocumentInfoWithPdf().getNationality());
    }

    @Test
    void nationalityParticipatesInDocumentEquality() {
        DocumentInfo legacy = new DocumentInfo(DocumentType.NATIONAL_ID, "123", Country.SWEDEN, "2030-01-01");
        assertEquals(legacy, document(null));
        assertEquals(legacy.hashCode(), document(null).hashCode());
        assertNotEquals(document("SE"), document("NON_SE"));
        assertNotEquals(document("SE").hashCode(), document("NON_SE").hashCode());

        DocumentInfoWithPdf legacyPdf = new DocumentInfoWithPdf(null, null, null, null, DocumentType.NATIONAL_ID,
                "123", Country.SWEDEN, "2030-01-01", "pdf", "photo", "nfc");
        assertEquals(legacyPdf, documentWithPdf(null));
        assertEquals(legacyPdf.hashCode(), documentWithPdf(null).hashCode());
        assertNotEquals(documentWithPdf("SE"), documentWithPdf("NON_SE"));
        assertNotEquals(documentWithPdf("SE").hashCode(), documentWithPdf("NON_SE").hashCode());
    }

    private RequestedAttributes readAttributes(String json) throws FrejaEidClientInternalException {
        return jsonService.deserializeFromJson(json.getBytes(StandardCharsets.UTF_8), RequestedAttributes.class);
    }

    private DocumentInfo document(String nationality) {
        return new DocumentInfo(DocumentType.NATIONAL_ID, "123", Country.SWEDEN, "2030-01-01", nationality);
    }

    private DocumentInfoWithPdf documentWithPdf(String nationality) {
        return new DocumentInfoWithPdf(null, null, null, null, DocumentType.NATIONAL_ID, "123", Country.SWEDEN,
                                       "2030-01-01", nationality, "pdf", "photo", "nfc");
    }
}
