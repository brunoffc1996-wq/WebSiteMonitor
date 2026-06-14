public class HtmlContentStrategy implements ComparisonStrategy {

    @Override
    public boolean isDifferent(String oldContent, String newContent) {

        return !oldContent.equals(newContent);
    }
}