import java.util.HashMap;

class UrlStorage {
    private HashMap<String, Url> urls = new HashMap<>();
    private HashMap<String, Tracker> trackers = new HashMap<>();

    public void save(String code, Url url) {
        urls.put(code, url);
        trackers.put(code, new Tracker());
    }

    public Url find(String code) {
        return urls.get(code);
    }

    public void track(String code) {
        trackers.get(code).increment();
    }

    public int getCount(String code) {
        return trackers.get(code).getCount();
    }
}