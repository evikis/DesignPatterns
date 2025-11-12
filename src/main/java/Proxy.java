import java.util.HashMap;
import java.util.Map;

public class Proxy {
    public static void main(String[] args) {
        System.out.println("\n~Кэширующий HTTP‑клиент~");
        CachingProxy proxy = new CachingProxy();

        try {
            System.out.println(proxy.get("https://example.com"));
            System.out.println(proxy.get("https://example.com"));
        } catch (Exception e){
            e.printStackTrace();
        }

    }
}

interface HttpService{
    String get(String url) throws Exception;
}

class RealHttpService implements HttpService{
    @Override
    public String get(String url) throws Exception {
        Thread.sleep(1000);
        return "Содержание: " + url;
    }
}

class CachingProxy implements HttpService{
    private final RealHttpService realService = new RealHttpService();
    private final Map<String, String> cahe = new HashMap<>();

    @Override
    public String get(String url) throws Exception {
        if (cahe.containsKey(url)){
            System.out.println("КЭШ: " + url);
            return cahe.get(url);
        } else {
            System.out.println("Выборка из сети: " + url);
            String result = realService.get(url);
            cahe.put(url, result);
            return result;
        }
    }
}













