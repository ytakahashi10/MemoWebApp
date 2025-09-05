package handler;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.Map;

import com.sun.net.httpserver.*;

import dao.MemoDataDAO;

public class IndexHandler implements HttpHandler {
    public void handle(HttpExchange exchange) throws IOException {
        MemoDataDAO dao = new MemoDataDAO();
        String template = readTemplate("templates/index.html");

        StringBuilder memoList = new StringBuilder();

        try {

            Map<Integer, String> data = dao.getAllTitles();
            for (Integer id : data.keySet()) {
                String title = data.get(id);

                // タイトルを10文字に制限し、11文字以上なら「...」を付加
                if (title.length() > 10) {
                    title = title.substring(0, 10) + "...";
                }
                // メモリストを表示
                memoList.append("<form action='/view' method='GET' style='display:inline;'>")
                        .append("<input type='hidden' name='id' value='").append(id).append("'/>")
                        .append("<button type='submit'>").append(id).append(" : ")
                        .append(title).append("</button>")
                        .append("</form> ");

            }
        } catch (SQLException e) {
            memoList.append("<p>データ取得失敗: ").append(e.getMessage()).append("</p>");
        }

        String response = template.replace("${memoList}", memoList.toString());

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private String readTemplate(String path) throws IOException {
        return new String(java.nio.file.Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
    }
}