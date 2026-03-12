package dream.pers.appstb.ready.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.pers.appstb.ready.dao.AppReadyListDAO;
import dream.pers.appstb.ready.dto.AppReadyCommonDTO;

/**
 * 목록
 * @author  javaworker
 * @version $Id: maAppLineUsrPopupDetailListDAO.java,v 1.1 2013/08/30 09:12:11 javaworker Exp $
 * @since   1.0
 * @spring.bean id="appReadyListDAOTarget"
 * @spring.txbn id="appReadyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AppReadyListDAOOraImpl extends BaseJdbcDaoSupportOra implements AppReadyListDAO
{
    public List findList(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                    ");
        query.append("        '' seqNo,                         ");
        query.append("        '' isDelCheck,                    ");
        query.getDate("req_date", "reqDate,");
        query.append("        title,                            ");
        query.append("        (SELECT emp_name                  ");
        query.append("         FROM TAEMP                       ");
        query.append("         WHERE emp_id = req_by) reqBy,    ");
        query.append("        x.REMARK,                         ");
        query.append("        y.apprusr_id apprusrId,           ");
        query.append("        y.apprlist_id apprlistId,         ");
        query.append("        x.appr_type apprType,             ");
        query.append("        x.zappr_proc_status zapprProcStatusId,             ");
        query.append("        SFACODE_TO_DESC(x.appr_type,'APPR_TYPE','SYS','','ko') apprTypeDesc,      ");
        query.append("        SFACODE_TO_DESC(x.appr_status,'APPR_STATUS','SYS','','ko')  apprStatusDesc,        ");
        query.append("        SFACODE_TO_DESC(x.zappr_proc_status, 'ZAPPR_PROC_STATUS', 'SYS', '', 'ko') zapprProcStatusDesc         ");
        query.append("       ,x.object_id objectId              ");
        query.append("		 ,(SELECT c.description													");
        query.append("		   FROM TAEDUWORKTABLE a  												");
        query.append("				INNER JOIN TADAILYWORKTABLE b ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id  ");
        query.append("			 	INNER JOIN TAEQLOC c ON a.comp_no = b.comp_no AND a.eqloc_id = c.eqloc_id					");
        query.append(" 		   WHERE b.emp_id = x.req_by  											");
        query.append(" 	 	   AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')		 				");
        query.append(" 	 	   AND b.comp_no = '"+user.getCompNo()+"'		 						");
        query.append(" 	 	   )										eqLocDesc 					");
        query.append("FROM  TAAPPRLIST x , TAAPPRUSR y          ");
        query.append(getWhere(appReadyCommonDTO, user));
        query.getOrderByQuery("x.req_date ", appReadyCommonDTO.getOrderBy(), appReadyCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(appReadyCommonDTO.getIsLoadMaxCount(), appReadyCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = appReadyCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAAPPRLIST x , TAAPPRUSR y          ");
        query.append(getWhere(appReadyCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  javaworker
     * @version $Id: maAppLineUsrPopupDetailListDAO.java,v 1.1 2013/08/30 09:12:11 javaworker Exp $
     * @since   1.0
     * 
     * @param appReadyCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(AppReadyCommonDTO appReadyCommonDTO,User user)
    {        
        QueryBuffer query = new QueryBuffer();

        query.append("WHERE 1=1    ");

        query.append("   AND x.apprlist_id = y.apprlist_id      ");
        query.append("   AND x.comp_no = y.comp_no              ");
        query.append("   AND y.apprusr_action = 'P'             ");
        query.append("   AND x.appr_status IN ('R','P')         "); //결재요청, 진행중

        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("y.appr_by", user.getEmpId());

        if(!"".equals(appReadyCommonDTO.getApprusrId()))
        {
            query.getAndQuery("y.apprusr_id", appReadyCommonDTO.getApprusrId());
            return query.toString();
        }
        if(!"".equals(appReadyCommonDTO.getApprlistId()))
        {
            query.getAndQuery("x.apprlist_id", appReadyCommonDTO.getApprlistId());
            return query.toString();
        }

        query.getAndDateQuery("x.req_date", appReadyCommonDTO.getStartDate(), appReadyCommonDTO.getEndDate());

        return query.toString();
    }

    public int deleteLine(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();

        query = new QueryBuffer();
        
        query.append("DELETE FROM TAAPPRUSR               ");
        query.append("WHERE apprusr_id     = "+id+"       ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    /**
     * 결재자 상태 및 액션 수정
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @param apprAction
     * @param apprStatus
     * @return
     */
    public int approveLine(String apprUsrId, String compNo, String apprAction, String apprStatus, AppReadyCommonDTO appReadyCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAAPPRUSR                   ");
        query.append("SET apprusr_action  = ?            ");
        query.append("    ,apprusr_status = ?            ");
        query.append("    ,appr_date = TO_CHAR(SYSDATE, 'YYYYMMDD') ");
        query.append("    ,appr_time = TO_CHAR(SYSDATE, 'HH24MISS') ");
        query.append("    ,remark         = ?            ");
        query.append("WHERE apprusr_id    = ?            ");

        Object[] objects = new Object[] {
                apprAction, // 결제처리 진행상태 [P:처리대상,C:처리완료 Z:대기]    
                apprStatus, // 결재처리상태[C:승인,D:반려,Z:대기] 
                appReadyCommonDTO.getRemark(),
                apprUsrId             
        };

        return this.getJdbcTemplate().update(query.toString(), objects);  
    }

    /**
     * 다음결재자 선정
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param apprlistId
     * @param compNo
     * @return
     */
    public int updateLine(String apprlistId, String compNo)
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
                apprlistId
        };

        return this.getJdbcTemplate().update(query.toString(), objects);  
    }

    /**
     * 결재 요청 상태 변경
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param apprlistId
     * @param compNo
     * @param apprStatus
     */
    public int updateList(String apprlistId, String compNo, String apprStatus)
    {
        QueryBuffer query = new QueryBuffer();
        String apprProcStatus = ("CD".indexOf(apprStatus) >= 0) ? "CM" : ""; // C나 D인 경우만 시스템 처리완료


        query.append("UPDATE TAAPPRLIST                             ");
        query.append("SET appr_status       = ?                     ");
        query.append("   ,zappr_proc_status = ?                     ");
        query.append("WHERE comp_no         = ?                     ");
        query.append("  AND apprlist_id     = ?                     ");

        Object[] objects = new Object[] {
                apprStatus, // 결재진행상태[W:작성중 R:결재요청 P:결재진행 C:결재완료 D:결재반려]
                apprProcStatus,
                compNo,
                apprlistId
        };

        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public AppReqDetailDTO findListDetail(String apprlistId, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       x.comp_no 				AS compNo      	");
        query.append("       ,x.apprlist_id 		AS apprlistId   ");
        query.append("       ,x.appr_type 			AS apprType     ");
        query.append("       ,SFACODE_TO_DESC(x.appr_type,'APPR_TYPE','SYS','','"+loginUser.getLangId()+"') AS apprTypeDesc     ");
        query.append("       ,x.object_id 			AS objectId     ");
        query.append("       ,x.appr_status 		AS apprStatus	");
        query.append("       ,SFACODE_TO_DESC(x.appr_status,'APPR_STATUS','SYS','','"+loginUser.getLangId()+"')  AS apprStatusDesc	");
        query.append("       ,req_by 				AS reqBy      	");
        query.append("       ,(SELECT emp_name           			");
        query.append("         FROM   TAEMP      					");
        query.append("         WHERE  emp_id = req_by      			");
        query.append("        ) 					AS reqByName    ");
        query.append("       ,req_date 				AS reqDate     	");
        query.append("       ,title     							");
        query.append("       ,REMARK                 				");
        query.append("FROM   TAAPPRLIST x                           ");
        query.append("WHERE  1 = 1      							");
        query.getAndQuery("x.apprlist_id", apprlistId);

        return (AppReqDetailDTO)getJdbcTemplate().query(query.toString(), 
                new MwareExtractor(new AppReqDetailDTO()));
    }

    /**
     * 결재처리상태 업데이트
     * @author  javaworker
     * @version $Id:$
     * @since   1.0
     *
     * @param appReadyCommonDTO
     * @param user
     * @return
     */
    @Override
    public int updateZapprProcStatus(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAAPPRLIST                       ");
        query.append("   SET zappr_proc_status = ?            ");
        query.append(" WHERE comp_no = ?                      ");
        query.append("   AND apprlist_id = ?                  ");

        Object[] objects = new Object[] {
                appReadyCommonDTO.getZapprProcStatusId()
                ,user.getCompNo()
                ,appReadyCommonDTO.getApprlistId()
        };

        return this.getJdbcTemplate().update(query.toString(), objects);
    }

}