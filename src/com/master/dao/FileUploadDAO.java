/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.FileUploadModel;
import java.sql.Connection;

public class FileUploadDAO {
    DBConnection connection = new DBConnection();

    public int insert_image(FileUploadModel fileUpload) {
        Connection conn = this.connection.getConnection();
        return 0;
    }
}

