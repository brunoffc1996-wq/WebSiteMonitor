public class TextContentStrategy implements ComparisonStrategy {

    @Override
    public boolean isDifferent(String oldContent, String newContent) {
        String oldText = oldContent.replaceAll("<[^>]*>", "").trim();
        String newText = newContent.replaceAll("<[^>]*>", "").trim();

        return !oldText.equals(newText);
    }
}

