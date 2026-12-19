import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocumentTest {

    @Test
    void newDocumentStartsInDraft() {
        Document doc = new Document("Title", "Original");
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void editInDraftChangesContent() {
        Document doc = new Document("Title", "Original");
        doc.edit("New text");
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("New text", doc.getContent());
    }

    @Test
    void submitInDraftMovesToInReview() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approveInDraftFails() {
        Document doc = new Document("Title", "Original");
        assertThrows(IllegalStateException.class, () -> doc.approve());
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectInDraftFails() {
        Document doc = new Document("Title", "Original");
        assertThrows(IllegalStateException.class, () -> doc.reject());
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishInDraftFails() {
        Document doc = new Document("Title", "Original");
        assertThrows(IllegalStateException.class, () -> doc.unpublish());
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void archiveInDraftFails() {
        Document doc = new Document("Title", "Original");
        assertThrows(IllegalStateException.class, () -> doc.archive());
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void restoreInDraftFails() {
        Document doc = new Document("Title", "Original");
        assertThrows(IllegalStateException.class, () -> doc.restore());
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    private Document inReviewDocument() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        return doc;
    }

    @Test
    void editInReviewFails() {
        Document doc = inReviewDocument();
        assertThrows(IllegalStateException.class, () -> doc.edit("New text"));
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void submitInReviewFails() {
        Document doc = inReviewDocument();
        assertThrows(IllegalStateException.class, () -> doc.submit());
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approveInReviewMovesToPublished() {
        Document doc = inReviewDocument();
        doc.approve();
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectInReviewMovesToDraft() {
        Document doc = inReviewDocument();
        doc.reject();
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishInReviewFails() {
        Document doc = inReviewDocument();
        assertThrows(IllegalStateException.class, () -> doc.unpublish());
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void archiveInReviewFails() {
        Document doc = inReviewDocument();
        assertThrows(IllegalStateException.class, () -> doc.archive());
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void restoreInReviewFails() {
        Document doc = inReviewDocument();
        assertThrows(IllegalStateException.class, () -> doc.restore());
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    private Document publishedDocument() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();
        return doc;
    }

    @Test
    void editPublishedFails() {
        Document doc = publishedDocument();
        assertThrows(IllegalStateException.class, () -> doc.edit("New text"));
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void submitPublishedFails() {
        Document doc = publishedDocument();
        assertThrows(IllegalStateException.class, () -> doc.submit());
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approvePublishedFails() {
        Document doc = publishedDocument();
        assertThrows(IllegalStateException.class, () -> doc.approve());
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectPublishedFails() {
        Document doc = publishedDocument();
        assertThrows(IllegalStateException.class, () -> doc.reject());
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishPublishedMovesToDraft() {
        Document doc = publishedDocument();
        doc.unpublish();
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void archivePublishedMovesToArchived() {
        Document doc = publishedDocument();
        doc.archive();
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void restorePublishedFails() {
        Document doc = publishedDocument();
        assertThrows(IllegalStateException.class, () -> doc.restore());
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void fullPublishingCycleWithRejection() {
        Document doc = new Document("Title", "Version 1");
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());

        doc.submit();
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Version 1", doc.getContent());

        doc.reject();
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Version 1", doc.getContent());

        doc.edit("Version 2");
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Version 2", doc.getContent());

        doc.submit();
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Version 2", doc.getContent());

        doc.approve();
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Version 2", doc.getContent());
    }

    @Test
    void twoDocuments() {
        Document doc1 = new Document("Title 1", "Original");
        Document doc2 = new Document("Title 2", "Original");
        assertEquals(DocumentStatus.DRAFT, doc1.getStatus());
        assertEquals(DocumentStatus.DRAFT, doc2.getStatus());

        doc1.submit();
        assertEquals(DocumentStatus.IN_REVIEW, doc1.getStatus());
        assertEquals("Title 1", doc1.getTitle());
        assertEquals("Original", doc1.getContent());

        doc1.approve();
        assertEquals(DocumentStatus.PUBLISHED, doc1.getStatus());
        assertEquals("Title 1", doc1.getTitle());
        assertEquals("Original", doc1.getContent());
        assertEquals(DocumentStatus.DRAFT, doc2.getStatus());
        assertEquals("Title 2", doc2.getTitle());
        assertEquals("Original", doc2.getContent());
    }

    private Document archivedDocument() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();
        doc.archive();
        return doc;
    }

    @Test
    void editArchivedFails() {
        Document doc = archivedDocument();
        assertThrows(IllegalStateException.class, () -> doc.edit("New text"));
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void submitArchivedFails() {
        Document doc = archivedDocument();
        assertThrows(IllegalStateException.class, () -> doc.submit());
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approveArchivedFails() {
        Document doc = archivedDocument();
        assertThrows(IllegalStateException.class, () -> doc.approve());
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectArchivedFails() {
        Document doc = archivedDocument();
        assertThrows(IllegalStateException.class, () -> doc.reject());
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishArchivedFails() {
        Document doc = archivedDocument();
        assertThrows(IllegalStateException.class, () -> doc.unpublish());
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void archiveArchivedFails() {
        Document doc = archivedDocument();
        assertThrows(IllegalStateException.class, () -> doc.archive());
        assertEquals(DocumentStatus.ARCHIVED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void restoreArchivedMovesToPublished() {
        Document doc = archivedDocument();
        doc.restore();
        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }
}