package campussystem.algo;

/** Index found (-1 if none) and comparisons made. */
public class SearchResult {

    private final int index;
    private final int steps;

    public SearchResult(int index, int steps) {
        this.index = index;
        this.steps = steps;
    }

    public int getIndex() { return index; }
    public int getSteps() { return steps; }
    public boolean isFound() { return index >= 0; }
}
