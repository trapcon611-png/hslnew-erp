/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.MeetingFormDAO;
import com.master.model.MeetingFormModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class MeetingFormAction
extends ActionSupport
implements ModelDriven {
    private MeetingFormModel meetingForm = new MeetingFormModel();
    private List<MeetingFormModel> meetingForm1;
    private List<MeetingFormModel> editMeetingForm;
    private List<MeetingFormModel> meetingForm2;

    public List<MeetingFormModel> getMeetingForm2() {
        return this.meetingForm2;
    }

    public void setMeetingForm2(List<MeetingFormModel> meetingForm2) {
        this.meetingForm2 = meetingForm2;
    }

    public List<MeetingFormModel> getEditMeetingForm() {
        return this.editMeetingForm;
    }

    public void setEditMeetingForm(List<MeetingFormModel> editMeetingForm) {
        this.editMeetingForm = editMeetingForm;
    }

    public MeetingFormModel getMeetingForm() {
        return this.meetingForm;
    }

    public void setMeetingForm(MeetingFormModel meetingForm) {
        this.meetingForm = meetingForm;
    }

    public List<MeetingFormModel> getMeetingForm1() {
        return this.meetingForm1;
    }

    public void setMeetingForm1(List<MeetingFormModel> meetingForm1) {
        this.meetingForm1 = meetingForm1;
    }

    public String execute() {
        return "success";
    }

    public String insert_meetingForm_details() {
        System.out.println("in action");
        int status = new MeetingFormDAO().insert_meeting_details(this.meetingForm);
        String response = status > 0 ? "success" : "fail";
        return response;
    }

    public String fetchMeetingDetails() {
        String response = "";
        System.out.println("in action");
        HttpServletRequest request = ServletActionContext.getRequest();
        this.meetingForm1 = new MeetingFormDAO().fetchMeetingFormDetails(this.meetingForm);
        response = this.meetingForm1 != null ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateMeetingDetails() {
        System.out.println("in action");
        HttpServletRequest request = ServletActionContext.getRequest();
        String fetch_meeting_id = request.getParameter("meeting_id");
        this.meetingForm2 = new MeetingFormDAO().fetchForUpdateMeetingDetails(this.meetingForm, fetch_meeting_id);
        String response = this.meetingForm2 != null ? "success" : "fail";
        return response;
    }

    public String saveMeeting() {
        String response;
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_serial_no");
        System.out.println("lead_no:" + lead_no);
        int i = new MeetingFormDAO().saveMeeting(this.meetingForm, lead_no);
        if (i > 0) {
            System.out.println("in action ");
            response = "success";
        } else {
            response = "fail";
        }
        return response;
    }

    public String delete_meetingForm_details() {
        System.out.println("in action");
        HttpServletRequest request = ServletActionContext.getRequest();
        String meeting_id = request.getParameter("meeting_id");
        int status = new MeetingFormDAO().delete_meetingForm_details(this.meetingForm, meeting_id);
        String response = status > 0 ? "success" : "fail";
        return response;
    }

    public String update_Meeting_From_Details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String meeting_id = request.getParameter("update_meeting_id");
        int status = new MeetingFormDAO().update_Meeting_From_Details(this.meetingForm, meeting_id);
        String response = status > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.meetingForm;
    }
}

