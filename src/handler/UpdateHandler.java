package handler;

import com.sun.net.httpserver.*;
import dao.MemoDataDAO;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.Map;

public class UpdateHandler implements HttpHandler {
    public void handle(HttpExchange exchange) throws IOException {
        Map<String, String> params = parsePostParams(exchange);

        int id = Integer.parseInt(params.get("id"));
        String title = params.get("title");
        String text = params.get("text");

        MemoDataDAO dao = new MemoDataDAO();
        try {
            dao.update(id, title, text);
        } catch (SQLException e) {
            e.printStackTrace();
            exchange.sendResponseHeaders(500, -1);
            return;
        }

        // 編集後、詳細ページへリダイレクト
        exchange.getResponseHeaders().add("Location", "/view?id=" + id);
        exchange.sendResponseHeaders(302, -1);
    }

    private Map<String, String> parsePostParams(HttpExchange exchange) throws IOException {
        InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
        BufferedReader br = new BufferedReader(isr);
        StringBuilder buf = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            buf.append(line);
        }
        String[] pairs = buf.toString().split("&");
        Map<String, String> params = new java.util.HashMap<>();
        for (String pair : pairs) {
            if (pair.isEmpty())
                continue;
            String[] keyVal = pair.split("=", 2);
            if (keyVal.length == 2) {
                params.put(java.net.URLDecoder.decode(keyVal[0], "UTF-8"),
                        java.net.URLDecoder.decode(keyVal[1], "UTF-8"));
            }
        }
        return params;
    }

}
