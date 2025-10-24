public class WikiPage {
    public final String url;
    public final String title;
    public final List<String> path; // Ścieżka do tego węzła

    public Page(String url, String title, List<String> parentPath) {
        this.url = url;
        this.title = title;
        // Tworzenie nowej ścieżki na podstawie ścieżki rodzica
        this.path = new ArrayList<>(parentPath);
        this.path.add(title);
    }

    // Nadpisanie hashCode i equals do użycia w Set/Map
    @Override
    public int hashCode() {
        return url.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Page other = (Page) obj;
        return url.equals(other.url);
    }
}
