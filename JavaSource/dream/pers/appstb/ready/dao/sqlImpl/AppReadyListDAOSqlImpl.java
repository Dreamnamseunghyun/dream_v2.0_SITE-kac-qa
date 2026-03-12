package dream.pers.appstb.ready.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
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
public class AppReadyListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AppReadyListDAO
{
    public List findList(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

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
        query.append("        dbo.SFACODE_TO_DESC(x.appr_type,'APPR_TYPE','SYS','','ko') apprTypeDesc,      ");
        query.append("        dbo.SFACODE_TO_DESC(x.appr_status,'APPR_STATUS','SYS','','ko')  apprStatusDesc,        ");
        query.append("        x.object_id objectId              ");
        query.append("FROM  TAAPPRLIST x , TAAPPRUSR y          ");
        query.append("WHERE x.apprlist_id = y.apprlist_id       ");
        query.append("   AND y.apprusr_action = 'P'             ");
        query.append("   AND x.appr_status IN ('R','P')         "); //결재요청, 진행중
        query.append(getWhere(appReadyCommonDTO, user));
        query.append("ORDER BY req_date                         ");
 
        return getJdbcTemplate().queryForList(query.toString(appReadyCommonDTO.getIsLoadMaxCount(),""));
    }
    @Override
    public String findTotalCount(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(appReadyCommonDTO.getApprusrId()))
        {
            query.getAndQuery("y.apprusr_id", appReadyCommonDTO.getApprusrId());
            return query.toString();
        }
        
        query.getAndDateQuery("x.req_date", appReadyCommonDTO.getStartDate(), appReadyCommonDTO.getEndDate());
        query.getAndQuery("y.appr_by", user.getEmpId());
        
        return query.toString();
    }

    public int deleteLine(String id, String compNo)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query = new QuerySqlBuffer();
        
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAAPPRUSR                   ");
        query.append("SET apprusr_action  = ?            ");
        query.append("    ,apprusr_status = ?            ");
        query.append("    ,appr_date = CONVERT(VARCHAR, GETDATE(), 112) ");
        query.append("    ,appr_time = REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':','') ");
        query.append("    ,remark         = ?            ");
        query.append("WHERE apprusr_id    = ?            ");

        Object[] objects = new Object[] {
                apprAction, // 결제처리 진행상태 [P:처리대상,C:처리완료 Z:대기]    
                apprStatus, // 결재처리상태[C:승인,D:반려,Z:대기] 
                appReadyCommonDTO.getRemark(),
                apprUsrId             
        };

        return this.getJdbcTemplate().update(query.toString(), getObject(objects));  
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
                apprlistId
        };

        return this.getJdbcTemplate().update(query.toString(), getObject(objects));  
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAAPPRLIST                             ");
        query.append("SET appr_status      = ?                      ");
        query.append("WHERE apprlist_id    = ?                      ");

        Object[] objects = new Object[] {
                apprStatus, // 결재진행상태[W:작성중 R:결재요청 P:결재진행 C:결재완료 D:결재반려]
                apprlistId            
        };

        return this.getJdbcTemplate().update(query.toString(), getObject(objects));  
    }

    public AppReqDetailDTO findListDetail(String apprlistId, User loginUser)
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
        query.getAndQuery("x.apprlist_id", apprlistId);

        return (AppReqDetailDTO)getJdbcTemplate().query(query.toString(), 
                new MwareExtractor(new AppReqDetailDTO()));
    }

    @Override
    public int updateZapprProcStatus(AppReadyCommonDTO appReadyCommonDTO, User user) {
        return 0;
    }
}