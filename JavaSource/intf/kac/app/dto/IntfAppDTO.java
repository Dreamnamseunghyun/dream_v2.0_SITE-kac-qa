package intf.kac.app.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 관리검사 공통 DTO
 * @author  kim21017
 * @version $Id: WorkMnginsCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class IntfAppDTO extends BaseDTO
{
    
    /** 자재요청 id */
    private String serialNum     = "";
    /** 자재요청 id */
    private String protID     = "";
    /** 자재요청 id */
    private String userID     = "";
    /** 자재요청 id */
    private String jobID     = "EMT001";
    /** 자재요청 id */
    private String docID     = "";
    
    
	/** 자재요청 id */
	private String documentType 	= "";

	/** 자재요청 id */
    private String documentID     = "";
    
    /** 자재요청 id */
    private String createSystem     = "CMMS";
    
    /** 자재요청 id */
    private String createServer     = "CMMS";
    
    /** 자재요청 id */
    private String creator     = "";
    
    /** 자재요청 id */
    private String subject     = "";
    
    /** 자재요청 id */
    private String destinationSystem     = "SmartFlow XF";
    
    /** 자재요청 id */
    private String recipient     = "";
    
    /** 자재요청 id */
    private String documentStatus     = "CreateDoc";
    
    /** 자재요청 id */
    private String jobName     = "";
    
    /** 자재요청 id */
    private String deptName     = "";
    
    /** 자재요청 id */
    private String email     = "";
    
    /** 자재요청 id */
    private String empId     = "";
    
    /** 자재요청 id */
    private String phone     = "";
    
    /** 자재요청 id */
    private String description     = "";
    
    /** 자재요청 id */
    private String attachName     = "";
    
    /** 자재요청 id */
    private String createTime     = "";
    
    /** 자재요청 id */
    private String modifiedTime     = "";
    
    /** 자재요청 id */
    private String url     = "";

    /** 자재요청 id */
    private String returnStatus     = "";
    /** 자재요청 id */
    private String returnCode     = "";

    /** 자재요청 id */
    private String reportName     = "";
    /** Report Name */
    private String reportNameArr   = "";
    /** 자재요청 id */
    private String wrkDayRptId     = "";
    /** 자재요청 id */
    private String arg     = "";
    private String fileName     = "";
    
    //////Email
    
    private String mailReqId     = "";
    
    private String senderId     = "";
    
    //수신자 사원번호
    private String mailUserId     = "";
    
    private String title     = "";
    
    private String content     = "";
    
    private String type     = "";
    
    private String mailStatus     = "";
    
    private String mailCode     = "";
    
    public String getReportNameArr() {
		return reportNameArr;
	}

	public void setReportNameArr(String reportNameArr) {
		this.reportNameArr = reportNameArr;
	}

	public String getMailReqId()
    {
        return mailReqId;
    }

    public void setMailReqId(String mailReqId)
    {
        this.mailReqId = mailReqId;
    }

    public String getSenderId()
    {
        return senderId;
    }

    public void setSenderId(String senderId)
    {
        this.senderId = senderId;
    }

  

    public String getMailUserId()
    {
        return mailUserId;
    }

    public void setMailUserId(String mailUserId)
    {
        this.mailUserId = mailUserId;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public String getType()
    {
        return type;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public String getMailStatus()
    {
        return mailStatus;
    }

    public void setMailStatus(String mailStatus)
    {
        this.mailStatus = mailStatus;
    }

    public String getMailCode()
    {
        return mailCode;
    }

    public void setMailCode(String mailCode)
    {
        this.mailCode = mailCode;
    }

    public String getFileName()
    {
        return fileName;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    public String getArg()
    {
        return arg;
    }

    public void setArg(String arg)
    {
        this.arg = arg;
    }

    public String getReportName()
    {
        return reportName;
    }

    public void setReportName(String reportName)
    {
        this.reportName = reportName;
    }

    public String getWrkDayRptId()
    {
        return wrkDayRptId;
    }

    public void setWrkDayRptId(String wrkDayRptId)
    {
        this.wrkDayRptId = wrkDayRptId;
    }

    public String getReturnCode()
    {
        return returnCode;
    }

    public void setReturnCode(String returnCode)
    {
        this.returnCode = returnCode;
    }

    public String getReturnStatus()
    {
        return returnStatus;
    }

    public void setReturnStatus(String returnStatus)
    {
        this.returnStatus = returnStatus;
    }

    public String getSerialNum()
    {
        return serialNum;
    }

    public void setSerialNum(String serialNum)
    {
        this.serialNum = serialNum;
    }

    public String getProtID()
    {
        return protID;
    }

    public void setProtID(String protID)
    {
        this.protID = protID;
    }

    public String getUserID()
    {
        return userID;
    }

    public void setUserID(String userID)
    {
        this.userID = userID;
    }

    public String getJobID()
    {
        return jobID;
    }

    public void setJobID(String jobID)
    {
        this.jobID = jobID;
    }

    public String getDocID()
    {
        return docID;
    }

    public void setDocID(String docID)
    {
        this.docID = docID;
    }

    public String getCreateTime()
    {
        return createTime;
    }

    public void setCreateTime(String createTime)
    {
        this.createTime = createTime;
    }

    public String getModifiedTime()
    {
        return modifiedTime;
    }

    public void setModifiedTime(String modifiedTime)
    {
        this.modifiedTime = modifiedTime;
    }

    public String getCreateServer()
    {
        return createServer;
    }

    public void setCreateServer(String createServer)
    {
        this.createServer = createServer;
    }

    public String getDocumentType()
    {
        return documentType;
    }

    public void setDocumentType(String documentType)
    {
        this.documentType = documentType;
    }

    public String getDocumentID()
    {
        return documentID;
    }

    public void setDocumentID(String documentID)
    {
        this.documentID = documentID;
    }

    public String getCreateSystem()
    {
        return createSystem;
    }

    public void setCreateSystem(String createSystem)
    {
        this.createSystem = createSystem;
    }

    public String getCreator()
    {
        return creator;
    }

    public void setCreator(String creator)
    {
        this.creator = creator;
    }

    public String getSubject()
    {
        return subject;
    }

    public void setSubject(String subject)
    {
        this.subject = subject;
    }

    public String getDestinationSystem()
    {
        return destinationSystem;
    }

    public void setDestinationSystem(String destinationSystem)
    {
        this.destinationSystem = destinationSystem;
    }

    public String getRecipient()
    {
        return recipient;
    }

    public void setRecipient(String recipient)
    {
        this.recipient = recipient;
    }

    public String getDocumentStatus()
    {
        return documentStatus;
    }

    public void setDocumentStatus(String documentStatus)
    {
        this.documentStatus = documentStatus;
    }

    public String getJobName()
    {
        return jobName;
    }

    public void setJobName(String jobName)
    {
        this.jobName = jobName;
    }

    public String getDeptName()
    {
        return deptName;
    }

    public void setDeptName(String deptName)
    {
        this.deptName = deptName;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getEmpId()
    {
        return empId;
    }

    public void setEmpId(String empId)
    {
        this.empId = empId;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getAttachName()
    {
        return attachName;
    }

    public void setAttachName(String attachName)
    {
        this.attachName = attachName;
    }

    public String getUrl()
    {
        return url;
    }

    public void setUrl(String url)
    {
        this.url = url;
    }
    
    
    
    
}
