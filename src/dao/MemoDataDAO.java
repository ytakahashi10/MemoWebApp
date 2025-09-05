package dao;

import java.sql.*;
import java.util.*;

import constants.SettingsConstants;
import model.Memo;

public class MemoDataDAO {

    /**
     * 新規メモを保存
     *
     * @param title 新規メモのタイトル
     * @param text  新規メモの本文
     * @throws SQLException
     */
    // 要修正箇所を埋めて完成させてください
    public void insertMemo(String title, String text) throws SQLException {
        String sql = "";

        try (Connection conn = DriverManager.getConnection(SettingsConstants.URL, SettingsConstants.USER,
                SettingsConstants.PASS);
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, text);
            stmt.executeUpdate();
        }
    }

    /**
     * 指定された ID のメモを取得し、タイトルと本文を取得
     *
     * @param id 取得対象のメモのID
     * @return タイトルと本文
     * @throws SQLException
     */
    // 要修正箇所を埋めて完成させてください
    public Map<String, String> getMemoById(int id) throws SQLException {
        String sql = "";
        Map<String, String> result = new HashMap<>();

        try (Connection conn = DriverManager.getConnection(SettingsConstants.URL, SettingsConstants.USER,
                SettingsConstants.PASS);
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                result.put("title", rs.getString("title"));
                result.put("text", rs.getString("text"));
            }
        }
        return result;
    }

    /**
     * 全てのメモのタイトルと ID を取得
     *
     * @return 全てのメモのタイトルと ID
     * @throws SQLException
     */
    // 要修正箇所を埋めて完成させてください
    public Map<Integer, String> getAllTitles() throws SQLException {
        String sql = "";
        Map<Integer, String> data = new LinkedHashMap<>();

        try (Connection conn = DriverManager.getConnection(SettingsConstants.URL, SettingsConstants.USER,
                SettingsConstants.PASS);
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                data.put(rs.getInt("id"), rs.getString("title"));
            }
        }

        return data;
    }

    /**
     * 指定された ID のメモを削除
     *
     * @param id 削除対象のメモのID
     * @throws SQLException
     */
    // 既存メモを削除するメソッドをいちから作成してください
    public void delete(int id) throws SQLException {

    }

    /**
     * 指定された ID のメモを更新
     *
     * @param id    更新対象のメモのID
     * @param title 新しいタイトル
     * @param text  新しい本文
     * @throws SQLException
     */
    // 既存メモを変更するメソッドをいちから作成してください
    public void update(int id, String title, String text) throws SQLException {

    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                SettingsConstants.URL,
                SettingsConstants.USER,
                SettingsConstants.PASS);
    }

    /**
     * 指定された ID に対応するメモをデータベースから取得
     *
     *
     * @param id 取得対象のメモのID
     * @return 指定 ID のメモ
     * @throws SQLException
     */
    // 要修正箇所を埋めて完成させてください
    public Memo findById(int id) throws SQLException {
        String sql = "";
        try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Memo(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("text"));
                }
            }
        }
        return null;
    }

}
