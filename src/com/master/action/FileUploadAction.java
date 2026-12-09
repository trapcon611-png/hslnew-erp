/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.FileUploadDAO;
import com.master.model.FileUploadModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class FileUploadAction
extends ActionSupport
implements ModelDriven {
    private FileUploadModel fileupload = new FileUploadModel();

    public String execute() {
        return "success";
    }

    public String insert_image() {
        String response = null;
        int i = new FileUploadDAO().insert_image(this.fileupload);
        return response;
    }

    public Object getModel() {
        return this.fileupload;
    }

    public FileUploadModel getFileupload() {
        return this.fileupload;
    }

    public void setFileupload(FileUploadModel fileupload) {
        this.fileupload = fileupload;
    }
}

