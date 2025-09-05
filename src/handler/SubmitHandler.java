package handler;

import com.sun.net.httpserver.*;
import dao.MemoDataDAO;

import java.io.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

public class SubmitHandler implements HttpHandler {
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("POST"))
            return;

        InputStream is = exchange.getRequestBody();
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        String[] parts = body.split("&");
        String title = "", text = "";

        for (String part : parts) {
            String[] kv = part.split("=");
            if (kv.length == 2) {
                String key = kv[0];
                String value = URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
                if (key.equals("title"))
                    title = value;
                if (key.equals("text"))
                    text = value;
            }
        }

        try {
            new MemoDataDAO().insertMemo(title, text);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        exchange.getResponseHeaders().set("Location", "/");
        exchange.sendResponseHeaders(302, -1);
    }
}