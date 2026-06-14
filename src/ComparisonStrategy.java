public interface ComparisonStrategy {

    boolean isDifferent(String oldContent, String newContent);
}