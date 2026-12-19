public class ArchivedState implements DocumentState {
    @Override
    public void edit(Document document,String content) {
        throw new IllegalStateException("Cannot edit an archived document");
    }

    @Override
    public void approve(Document document ) { throw new IllegalStateException("Cannot approve an archived document");}

    @Override
    public void reject(Document document ) {
        throw new IllegalStateException("Cannot reject an archived document");
    }

    @Override
    public void submit(Document document ) {
        throw new IllegalStateException("Cannot submit an archived document");
    }

    @Override
    public void unpublish(Document document ) {
        throw new IllegalStateException("Cannot unpublish an archived document");
    }

    @Override
    public void archive(Document document ) {throw new IllegalStateException("Cannot archive an archived document");}


    @Override
    public void restore(Document document ) {
        document.setState(new PublishedState());
    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.ARCHIVED;
    }
}
