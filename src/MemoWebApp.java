import com.sun.net.httpserver.HttpServer;
import handler.IndexHandler;
import handler.SubmitHandler;
import handler.UpdateHandler;
import handler.ViewHandler;
import handler.DeleteHandler;
import handler.FileHandler;

import java.io.IOException;
import java.net.InetSocketAddress;

public class MemoWebApp {
    HttpServer server;

    public MemoWebApp() throws IOException {
        server = HttpServer.create(new InetSocketAddress(8000), 0);
    }

    public void start() {
        server.createContext("/", new IndexHandler());
        server.createContext("/submit", new SubmitHandler());
        server.createContext("/view", new ViewHandler());
        server.createContext("/static/", new FileHandler("static"));
        server.createContext("/edit", new UpdateHandler());
        server.createContext("/delete", new DeleteHandler());

        server.setExecutor(null);
        server.start();

        // 出力先のURLをコンソールに表示
        System.out.println("Server started on http://localhost:8000/");
    }
}
