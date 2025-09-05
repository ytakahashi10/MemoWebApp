package constants;

/**
 * 設定値の定数クラス
 */
public final class SettingsConstants {
    // URLはjdbc:oracle:thin:@//<ホスト名>:<ポート番号（デフォルトは1521）>/<データベース名>を入れること
    public static final String URL = "jdbc:oracle:thin:@//localhost:1521/learn_db";
    // USERにはデータベースに接続するユーザー名を入れること
    public static final String USER = "testuser";
    // PASSにはユーザーのパスワードを入れること
    public static final String PASS = "password";

    /**
     * インスタンス化防止のためのプライベートコンストラクタ
     */
    private SettingsConstants() {
    }
}
