public class PublishedState implements DocumentState {
    @Override
    public void edit(Document document,String content) {
        throw new IllegalStateException("Cannot edit a published document");
    }

    @Override
    public void submit(Document document ) {
        throw new IllegalStateException("Cannot submit  a published document");
    }

    @Override
    public void approve(Document document ) {
        throw new IllegalStateException("Cannot approve a published document");
    }

    @Override
    public void reject(Document document ) {
        throw new IllegalStateException("Cannot reject a published document");
    }

    @Override
    public void unpublish(Document document ) {
        document.setState(new DraftState());
    }

    @Override
    public void archive(Document document ) {document.setState(new ArchivedState());}

    @Override
    public void restore(Document document ) {
        throw new IllegalStateException("Cannot restore a published document");    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.PUBLISHED;
    }
}
