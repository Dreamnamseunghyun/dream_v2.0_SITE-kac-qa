package intf.kac.app.dao.oraImpl;

import java.util.List;


import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import enhance.kac.mngins.dao.WorkMnginsDetailDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;
import intf.kac.app.dao.IntfAppDAO;
import intf.kac.app.dto.IntfAppDTO;

/**
 * 관리검사 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="intfAppDAOTarget"
 * @spring.txbn id="intfAppDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IntfAppDAOOraImpl extends BaseJdbcDaoSupportOra implements IntfAppDAO
{

    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertDetail(IntfAppDTO intfAppDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TXAPP							");
    	query.append("	(SERIAL_NUM,		DOCUMENTTYPE,	DOCUMENTID,	");
    	query.append("	 CREATETIME,	    MODIFIEDTIME,       CREATESYSTEM,		");
    	query.append("	 CREATESERVER,		CREATOR,	SUBJECT,			");
    	query.append("	 DESTINATIONSYSTEM,   RECIPIENT,    	DOCUMENTSTATUS,								");
    	query.append("	 JOB_NAME,      DEPT_NAME,    	EMAIL,									");
    	query.append("	 ATTACH_NAME,        ATTACH_URL,         RETURN_STATUS								");
    	query.append("								");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?				");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    	        intfAppDTO.getSerialNum()
    	        ,intfAppDTO.getDocumentType()
    	        ,intfAppDTO.getDocumentID()
    	        ,intfAppDTO.getCreateTime()
    	        ,intfAppDTO.getModifiedTime()
    	        ,intfAppDTO.getCreateSystem()
    	        ,intfAppDTO.getCreateServer()
    	        ,intfAppDTO.getCreator()
    	        ,intfAppDTO.getSubject()
    	        ,intfAppDTO.getDestinationSystem()
    	        ,intfAppDTO.getRecipient()
    	        ,intfAppDTO.getDocumentStatus()
    	        ,intfAppDTO.getJobName()
    	        ,intfAppDTO.getDeptName()
    	        ,intfAppDTO.getEmail()
    	        ,intfAppDTO.getAttachName()
    	        ,intfAppDTO.getUrl()
    	        ,intfAppDTO.getReturnStatus()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updateDetail(IntfAppDTO intfAppDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TXAPP SET                        ");
        query.append("  return_status     = ?,        ");
        query.append("  return_code       = ?        ");
        query.append("WHERE serial_num    = ?                         ");
        
        Object[] objects = new Object[] {
                intfAppDTO.getReturnStatus()
                ,intfAppDTO.getReturnCode()
                ,intfAppDTO.getSerialNum()
        };
        
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateMailRslt(IntfAppDTO intfAppDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TXMAILREQ SET                        ");
        query.append("  return_status     = ?,        ");
        query.append("  return_code       = ?        ");
        query.append("WHERE mailreq_id    = ?                         ");
        
        Object[] objects = new Object[] {
                intfAppDTO.getReturnStatus()
                ,intfAppDTO.getReturnCode()
                ,intfAppDTO.getMailReqId()
        };
        
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
  
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int woDayRptUpdate(IntfAppDTO intfAppDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAWRKDAYRPT SET                        ");
        query.append("  intf_serial_num     = ?                     ");
        query.append("  ,wrk_date     		= TO_CHAR(sysdate, 'YYYYMMDD')	");
        query.append("WHERE wrkdayrpt_id    = ?                     ");
        query.append("AND comp_no           = ?                     ");
        
        Object[] objects = new Object[] {
                intfAppDTO.getSerialNum()
                ,intfAppDTO.getWrkDayRptId()
                ,intfAppDTO.getCompNo()
        };
        
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    /* (non-Javadoc)
     * @see intf.kac.app.dao.IntfAppDAO#insertAppRslt(java.lang.String, java.lang.String)
     */
    @Override
    public int insertAppRslt(String serialNum, String status, String jobId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TXAPPRSLT                         ");
        query.append("  (SERIAL_NUM,        JOBID,   DOCUMENTID, ");
        query.append("   STATUS     ");
        query.append("                              ");
        query.append("  )   VALUES                                      ");
        query.append("  (SQASERIAL_NUM_RSLT.NEXTVAL,             ?,              ?,              ");
        query.append("   ?                                              ");
        query.append("  )                                               ");
        
        Object[] objects = new Object[] {
                jobId
                ,serialNum
                ,status
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateWrkDayRpt(String serialNum, String status, String jobId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAWRKDAYRPT SET                        ");
        query.append("  wrkdayrpt_status    = ?                     ");
        query.append("WHERE wrkdayrpt_id    = (SELECT documentid FROM TXAPP WHERE serial_num=?)                     ");
        
        Object[] objects = new Object[] {
                status
                ,serialNum
        };
        
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertTxMail(IntfAppDTO intfAppDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TXMAILREQ                         ");
        query.append("  (MAILREQ_ID,        SENDER_ID,   USER_LIST_STRING, ");
        query.append("   TITLE,        MAIL_CONTENT,       RETURN_TYPE       ");
        query.append("                              ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?,              ?,              ");
        query.append("   ?,             ?,              ?               ");
        query.append("  )                                               ");
        
        Object[] objects = new Object[] {
                intfAppDTO.getMailReqId()
                ,intfAppDTO.getSenderId()
                ,intfAppDTO.getMailUserId()
                ,intfAppDTO.getTitle()
                ,intfAppDTO.getContent()
                ,intfAppDTO.getType()
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public List findAppInfo(String serialNum)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT  					");
        query.append("    	 documentid 		");
        query.append("    	 ,documentType 		");
        query.append("	FROM TXAPP 				");
        query.append(" WHERE serial_num = ?		");
        
        Object[] objects = new Object[] {
                serialNum
        };
        
        return getJdbcTemplate().queryForList(query.toString(),objects);
    }
    
    public List findWrkdayrptId(String docId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT  										");
        query.append("    	 comp_no 		AS compNo 				");
        query.append("    	 ,emp_id 		AS empId 				");
        query.append("	FROM TAWRKDAYRPT 							");
        query.append(" WHERE wrkdayrpt_id = ?						");
        
        Object[] objects = new Object[] {
        		docId
        };
        
        return getJdbcTemplate().queryForList(query.toString(),objects);
    }
}
