public interface DocumentState {
    void edit(Document document,String content);
    void submit(Document document);
    void approve(Document document);
    void reject(Document document);
    void unpublish(Document document);
    void archive(Document document);
    void restore(Document document);
    DocumentStatus getStatus();
}
