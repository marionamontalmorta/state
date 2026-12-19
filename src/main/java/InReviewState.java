public class InReviewState implements DocumentState {
    @Override
    public void edit(Document document,String content) {
        throw new IllegalStateException("Cannot edit an In review document");
    }

    @Override
    public void submit(Document document ) {
        throw new IllegalStateException("Cannot submit an In review document");
    }

    @Override
    public void approve(Document document ) {
        document.setState(new PublishedState());
    }

    @Override
    public void reject(Document document ) {
        document.setState(new DraftState());
    }

    @Override
    public void unpublish(Document document ) {
        throw new IllegalStateException("Cannot unpublish an In review document");    }

    @Override
    public void archive(Document document ) {
        throw new IllegalStateException("Cannot archive an In review document");    }

    @Override
    public void restore(Document document ) {
        throw new IllegalStateException("Cannot restore an In review document");    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.IN_REVIEW;
    }
}
