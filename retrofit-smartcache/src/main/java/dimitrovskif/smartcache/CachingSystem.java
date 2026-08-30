package dimitrovskif.smartcache;

import okhttp3.Request;
import retrofit2.Response;

public interface CachingSystem {
    <T> void addInCache(Response<T> response, byte[] rawResponse);
    <T> byte[] getFromCache(Request request);
    void clearCache();
    void purgeCache(Request request);

    interface RequestFilter {
        boolean cacheRequest(Request r);
    }
}
