public class ContentSizeStrategy implements ComparisonStrategy {

    @Override
    public boolean isDifferent(String oldContent, String newContent) {

        return oldContent.length() != newContent.length();
    }
}