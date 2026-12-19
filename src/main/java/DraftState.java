public class DraftState implements DocumentState {
    @Override
    public void edit(Document document,String content) {
        document.setContent(content);
    }

    @Override
    public void submit(Document document ) {
        document.setState(new InReviewState());

    }

    @Override
    public void approve(Document document ) {
        throw new IllegalStateException("Cannot approve a draft");
    }

    @Override
    public void reject(Document document ) {
        throw new IllegalStateException("Cannot reject a draft");
    }

    @Override
    public void unpublish(Document document ) {
        throw new IllegalStateException("Cannot unpublish a draft");    }

    @Override
    public void archive(Document document ) {
        throw new IllegalStateException("Cannot archive a draft");    }

    @Override
    public void restore(Document document ) {
        throw new IllegalStateException("Cannot restore a draft");    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.DRAFT;
    }
}
