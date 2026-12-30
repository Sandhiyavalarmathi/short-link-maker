public interface Shortner {
    String shorten(String url);
    String getOriginalUrl(String code) throws Exception;
}
