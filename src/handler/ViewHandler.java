package handler;

import com.sun.net.httpserver.*;
import dao.MemoDataDAO;
import model.Memo;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

public class ViewHandler implements HttpHandler {
    public void handle(HttpExchange exchange) throws IOException {
        // id取得
        String query = exchange.getRequestURI().getQuery();
        int id = -1;
        if (query != null) {
            for (String param : query.split("&")) {
                String[] pair = param.split("=");
                if (pair.length == 2 && pair[0].equals("id")) {
                    id = Integer.parseInt(pair[1]);
                }
            }
        }
        if (id == -1) {
            exchange.sendResponseHeaders(400, -1);
            return;
        }

        // データ取得
        MemoDataDAO dao = new MemoDataDAO();
        Memo memo = null;
        try {
            memo = dao.findById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            exchange.sendResponseHeaders(500, -1);
            return;
        }
        if (memo == null) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        String template = readTemplate("templates/view.html");
        String html = template.replace("${id}", String.valueOf(memo.getId()))
                .replace("${title}", escapeHtml(memo.getTitle()))
                .replace("${text}", escapeHtml(memo.getText()));

        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private String readTemplate(String path) throws IOException {
        return new String(java.nio.file.Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
    }

    private String escapeHtml(String input) {
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
