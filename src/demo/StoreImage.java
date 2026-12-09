/*
 * Decompiled with CFR 0.152.
 */
package demo;

import com.DB.DBConnection;
import java.sql.Connection;

public class StoreImage {
    public static void main(String[] args) {
        DBConnection conn = new DBConnection();
        Connection connection = conn.getConnection();
    }
}

