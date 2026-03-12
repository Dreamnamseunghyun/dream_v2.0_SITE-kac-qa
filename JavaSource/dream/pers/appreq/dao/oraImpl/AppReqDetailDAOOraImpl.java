package dream.pers.appreq.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.appreq.dao.AppReqDetailDAO;
import dream.pers.appreq.dto.AppReqCommonDTO;
import dream.pers.appreq.dto.AppReqDetailDTO;

/**
 * 결재요청(요청문서작성)
 * @author javaworker
 * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
 * @since 1.0
 * @spring.bean id="appReqDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AppReqDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AppReqDetailDAO
{
    /**
     * 결재선조회
     * @author  javaworker
     * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public List findFlowUserList(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("       x.seq_no,                                      ");
        query.append("       SF2CODETODESC(x.wf_status, 'WF_STATUS'),       ");
        query.append("       x.app_date||x.app_time,                        ");
        query.append("       DECODE(x.seq_no, 0,                            ");
        query.append("          SF2CODETODESC(x.wf_status, 'WF_STATUS'),    "); // 0 인경우 요청(기안)으로 표시
        query.append("          SF2CODETODESC(x.app_type, 'APP_TYPE')       ");
        query.append("       ),                                             ");
        query.append("       x.user_id                                      ");
        query.append("       ||' / '||                                      ");
        query.append("       SF2CODETODESC(x.user_id, 'USER')               ");
        query.append("       ||' / '||                                      ");
        query.append("      (SELECT SF2CODETODESC(a.dept_no, 'DEPT')        ");
        query.append("       FROM   T4USERS a                               ");
        query.append("       WHERE  a.user_id = x.user_id) flowUserInfo,    ");
        query.append("       x.app_desc,                                    ");
        query.append("       x.user_id,                                     ");
        query.append("       x.app_flow_no                                  ");
        query.append("FROM   T2APP_FLOW x                                   ");
        query.append("WHERE  x.app_doc_no = ?                               ");
        query.append("  AND  x.seq_no <> '999'                              "); // 자동통보된 건은 보여주지 않는다.
        query.append("ORDER BY x.seq_no, x.user_id                          ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getAppDocNo()
        };

        return getJdbcTemplate().queryForList(query.toString(), objects);
    }

    /**
     * 요청문서 상세조회
     * @author  javaworker
     * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
     * @since   1.0
     * 
     * @param appReqCommonDTO
     * @return
     */
    public AppReqDetailDTO findMstrDetail(AppReqCommonDTO appReqCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                               ");
        query.append("       x.comp_no compNo,      ");
        query.append("       x.apprlist_id apprlistId,      ");
        query.append("       x.appr_type apprType,      ");
        query.append("       SFACODE_TO_DESC(x.appr_type,'APPR_TYPE','SYS','','"+loginUser.getLangId()+"')  apprTypeDesc,     ");
        query.append("       x.object_id objectId,      ");
        query.append("       x.appr_status apprStatus,      ");
        query.append("       SFACODE_TO_DESC(x.appr_status,'APPR_STATUS','SYS','','"+loginUser.getLangId()+"')  apprStatusDesc,       ");
        query.append("       req_by reqBy,      ");
        query.append("       (SELECT emp_name           ");
        query.append("        FROM   TAEMP      ");
        query.append("        WHERE  emp_id = req_by) reqByName,      ");
        query.append("       req_date reqDate,      ");
        query.append("       title,     ");
        query.append("       REMARK                 ");
        query.append("FROM   TAAPPRLIST x                               ");
        query.append("WHERE  1 = 1      ");
        query.getAndQuery("x.object_id", appReqCommonDTO.getObjectId());
        query.getAndQuery("x.appr_type", appReqCommonDTO.getApprType());
        query.getAndQuery("x.comp_no", appReqCommonDTO.getCompNo());


        return (AppReqDetailDTO)getJdbcTemplate().query(query.toString(), 
                new MwareExtractor(new AppReqDetailDTO()));
    }

    /**
     * 결재대상을 모두 대시 상태로 함
     * @author  javaworker
     * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
     * @since   1.0
     * 
     * @param appReqDetailDTO
     */
    public void updateDetail(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAAPPRLIST x                               ");
        query.append("SET    x.appr_status  = ?,                        ");
        query.append("       x.title        = ?,                        ");
        query.append("       x.remark       = ?                         ");
        query.append("WHERE  x.apprlist_id  = ?                         ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getTitle(),
                appReqDetailDTO.getRemark(),
                appReqDetailDTO.getApprlistId()
        };
            
        this.getJdbcTemplate().update(query.toString(), objects);  
    }

    /**
     * 취소 처리자 입력
     * @author  javaworker
     * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @param user
     */
    public void insertDetail(AppReqDetailDTO appReqDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAAPPRLIST (                          ");
        query.append("    comp_no,    	apprlist_id,                    ");
        query.append("    appr_type,    object_id,                      ");
        query.append("    appr_status,  req_by,                         ");
        query.append("    title,        REMARK,                         ");
        query.append("    req_date,     object_eqloc_id,                ");
        query.append("    object_dept_id                                ");
        query.append(")                                                 ");
        query.append("VALUES (                                          ");
        query.append("    ?,    ?,                                      ");
        query.append("    ?,    ?,                                      ");
        query.append("    ?,    ?,                                      ");
        query.append("    ?,    ?,                                      ");
        query.append("    TO_CHAR(SYSDATE, 'YYYYMMDD'), ?,              ");
        query.append("    ?                                             ");
        query.append(")                                                 ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getCompNo(),
                appReqDetailDTO.getApprlistId(),
                appReqDetailDTO.getApprType(),
                appReqDetailDTO.getObjectId(),
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getReqBy(),
                appReqDetailDTO.getTitle(),
                appReqDetailDTO.getRemark(),
                user.getEqLocId(),
                user.getDeptId()
        };
            
        this.getJdbcTemplate().update(query.toString(), objects);  
    }

    public void actionReq(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAAPPRLIST x                               ");
        query.append("SET    x.appr_status  = ?                         ");
        query.append("WHERE  x.apprlist_id  = ?                         ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(), //결재요청
                appReqDetailDTO.getApprlistId()
        };

        this.getJdbcTemplate().update(query.toString(), objects);  
    }
    
    public void setApprUsrStatus(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAAPPRUSR                  ");
        query.append("SET apprusr_action = ?            ");
        query.append("WHERE apprusr_id = (SELECT        ");
        query.append("                           DISTINCT first_value(apprusr_id) OVER (PARTITION BY apprlist_id ORDER BY appr_seq)        ");
        query.append("                    FROM   TAAPPRUSR                  ");
        query.append("                    WHERE  apprusr_action = 'Z'       ");
        query.append("                      AND  apprlist_id    = ?         ");
        query.append("                   )              ");

        Object[] objects = new Object[] {
                "P", //처리대상
                appReqDetailDTO.getApprlistId()
        };

        this.getJdbcTemplate().update(query.toString(), objects);  
    }
    public String checkUsr(AppReqDetailDTO appReqDetailDTO){
    	QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                ");
        query.append("       COUNT(1)                       ");
        query.append("FROM TAAPPRUSR x						");
        query.append("WHERE 1=1");
        query.getAndQuery("x.apprlist_id", appReqDetailDTO.getApprlistId());
        query.getAndQuery("x.comp_no", appReqDetailDTO.getCompNo());
        
        List resultList = getJdbcTemplate().queryForList(query.toString());

        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * 회수 결재내역 삭제
     * @author  javaworker
     * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
     * @since   1.0
     * 
     * @param appReqDetailDTO
     */
    public void deleteAppUser(AppReqDetailDTO appReqDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TAAPPRUSR x       							");
        query.append("WHERE  x.apprlist_id = (SELECT apprlist_id    			");
        query.append("						  FROM 	 TAAPPRLIST     			");
        query.append("						  WHERE  object_id = ?  			");
        query.append("						  AND	 appr_status IN ('P','R','D')	");
        query.append("						  AND	 appr_type = ?)				");
        

        Object[] objects = new Object[] {
                appReqDetailDTO.getObjectId()
                ,appReqDetailDTO.getApprType()
        };

        this.getJdbcTemplate().update(query.toString(), objects); 
    }
    
    public void deleteAppList(AppReqDetailDTO appReqDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TAAPPRLIST x			");
        query.append("WHERE  x.object_id	= ?  	   	");
        query.append("AND	 appr_status IN ('P','R','D')	");
        query.append("AND	 appr_type 		= ?			");

        Object[] objects = new Object[] {
                appReqDetailDTO.getObjectId()
                ,appReqDetailDTO.getApprType()
        };

        this.getJdbcTemplate().update(query.toString(), objects); 
    }
}