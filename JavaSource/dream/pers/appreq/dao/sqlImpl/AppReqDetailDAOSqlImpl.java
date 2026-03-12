package dream.pers.appreq.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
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
public class AppReqDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements AppReqDetailDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                ");
        query.append("       x.seq_no,                                      ");
        query.append("       SF2CODETODESC(x.wf_status, 'WF_STATUS'),       ");
        query.append("       x.app_date+x.app_time,                        ");
        query.append("       CASE x.seq_no WHEN 0                           ");
        query.append("       	THEN dbo.SF2CODETODESC(x.wf_status, 'WF_STATUS')	"); // 0 인경우 요청(기안)으로 표시
        query.append("          ELSE dbo.SF2CODETODESC(x.app_type, 'APP_TYPE')		");
        query.append("       END,                                           ");
        query.append("       x.user_id                                      ");
        query.append("       +' / '+                                      	");
        query.append("       dbo.SF2CODETODESC(x.user_id, 'USER')           ");
        query.append("       +' / '+                                      	");
        query.append("      (SELECT dbo.SF2CODETODESC(a.dept_no, 'DEPT')    ");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                               ");
        query.append("       x.comp_no compNo,      ");
        query.append("       x.apprlist_id apprlistId,      ");
        query.append("       x.appr_type apprType,      ");
        query.append("       dbo.SFACODE_TO_DESC(x.appr_type,'APPR_TYPE','SYS','','"+loginUser.getLangId()+"')  apprTypeDesc,     ");
        query.append("       x.object_id objectId,      ");
        query.append("       x.appr_status apprStatus,      ");
        query.append("       dbo.SFACODE_TO_DESC(x.appr_status,'APPR_STATUS','SYS','','"+loginUser.getLangId()+"')  apprStatusDesc,       ");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAAPPRLIST                               ");
        query.append("SET    appr_status  = ?,                        ");
        query.append("       title        = ?,                        ");
        query.append("       remark       = ?                         ");
        query.append("WHERE  apprlist_id  = ?                         ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getTitle(),
                appReqDetailDTO.getRemark(),
                appReqDetailDTO.getApprlistId()
        };
            
        this.getJdbcTemplate().update(query.toString(), getObject(objects));  
    }

    /**
     * 취소 처리자 입력
     * @author  javaworker
     * @version $Id: AppReqDetailDAO.java,v 1.2 2014/03/07 05:35:54 javaworker Exp $
     * @since   1.0
     * 
     * @param appReqDetailDTO
     */
    public void insertDetail(AppReqDetailDTO appReqDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAAPPRLIST (                          ");
        query.append("    comp_no,    apprlist_id,                      ");
        query.append("    appr_type,    object_id,                      ");
        query.append("    appr_status,  req_by,                         ");
        query.append("    title,        REMARK,                         ");
        query.append("    req_date                                      ");
        query.append(")                                                 ");
        query.append("VALUES (                                          ");
        query.append("    ?,    ?,                                      ");
        query.append("    ?,    ?,                                      ");
        query.append("    ?,    ?,                                      ");
        query.append("    ?,    ?,                                      ");
        query.append("    CONVERT(VARCHAR, getdate(), 112)              ");
        query.append(")                                                 ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getCompNo(),
                appReqDetailDTO.getApprlistId(),
                appReqDetailDTO.getApprType(),
                appReqDetailDTO.getObjectId(),
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getReqBy(),
                appReqDetailDTO.getTitle(),
                appReqDetailDTO.getRemark()
        };
            
        this.getJdbcTemplate().update(query.toString(), getObject(objects));  
    }

    public void actionReq(AppReqDetailDTO appReqDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAAPPRLIST                               ");
        query.append("SET    appr_status  = ?                         ");
        query.append("WHERE  apprlist_id  = ?                         ");

        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(), //결재요청
                appReqDetailDTO.getApprlistId()
        };

        this.getJdbcTemplate().update(query.toString(), getObject(objects));  
    }
    
    public void setApprUsrStatus(AppReqDetailDTO appReqDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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

        this.getJdbcTemplate().update(query.toString(), getObject(objects));  
    }
    public String checkUsr(AppReqDetailDTO appReqDetailDTO){
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                                ");
        query.append("       COUNT(1)                       ");
        query.append("FROM TAAPPRUSR x						");
        query.append("WHERE 1=1");
        query.getAndQuery("x.apprlist_id", appReqDetailDTO.getApprlistId());
        query.getAndQuery("x.comp_no", appReqDetailDTO.getCompNo());
        
        List resultList = getJdbcTemplate().queryForList(query.toString());

        return QuerySqlBuffer.listToString(resultList);
    }

	@Override
	public void deleteAppUser(AppReqDetailDTO appReqDetailDTO) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteAppList(AppReqDetailDTO appReqDetailDTO) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void insertDetail(AppReqDetailDTO appReqDetailDTO, User user) {
		// TODO Auto-generated method stub
		
	}
}