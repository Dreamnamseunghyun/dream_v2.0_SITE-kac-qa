package dream.note.dayrpt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.note.dayrpt.dao.MaWoDayRptListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;

/**
 * 업무일지 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDayRptListDAOTarget"
 * @spring.txbn id="maWoDayRptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDayRptListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoDayRptListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @return List
     */
    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
            query.append("SELECT  DISTINCT                                            											");
            query.append("        ''                        												seqNo               ");
            query.append("        ,''                       												isDelCheck          ");
            query.append("        ,x.wrkdayrpt_id             												appReqNo            ");
            query.append("        ,x.wrkdayrpt_id             												wrkDayRptId         ");
            query.append("        ,(SELECT A.emp_name                                											");
            query.append("         	  FROM TAEMP A                                         										");
            query.append("         	 WHERE A.comp_no = x.comp_no                          										");
            query.append("             AND A.emp_id = x.emp_id)             								empDesc      		");
            query.append("        ,x.title 																	title               ");
            query.append("        ,x.emp_id 																empId               ");
            query.append("        ,x.wrk_date 																wkorDate            ");
            query.append("        ,x.start_date 															startDate           ");
            query.append("        ,x.end_date  																endDate             ");
            query.append("        ,x.wrk_time 																workTime            ");
            query.append("        ,x.dept_id 																deptId              ");
            query.append("        ,x.wrkdayrpt_status 														wrkdayrptStatusId	");
            query.append("        ,(SELECT SFACODE_TO_DESC(x.wrkdayrpt_status,'WRKDAYRPT_STATUS','SYS','','ko') FROM DUAL)		wrkdayrptStatus   	");
            query.append("        ,(SELECT A.description                             											");
            query.append("         	  FROM TADEPT A                                        										");
            query.append("         	 WHERE A.comp_no = x.comp_no                          										");
            query.append("             AND A.dept_id = x.dept_id)           								deptDesc     		");
            query.append("        ,x.CONTENTS                             									CONTENTS      		");
            query.append("        ,(SELECT A.full_desc                                  										");
            query.append("            FROM TAEQLOC A                     														");
            query.append("           WHERE A.comp_no = x.comp_no																");
            query.append("             AND A.eqloc_id = x.eqloc_id)                                     	eqLocDesc           ");
            query.append("        ,(SELECT SFACODE_TO_DESC(x.wrkdayrpt_type,'WRKDAYRPT_TYPE','SYS','','ko') FROM DUAL)			wrkdayrptTypeDesc   ");
            query.append("        ,(SELECT A.apprlist_id                                                         				");
            query.append("            FROM TAAPPRLIST A                                                          				");
            query.append("           WHERE 1=1                                                                   				");
            query.append("             AND A.object_id  = x.wrkdayrpt_id                                       					");
            query.append("             AND A.appr_type = 'WRKDAYRPT')  										apprNo              ");
            query.append("        ,(select a.emp_name from taemp a where a.comp_no = x.comp_no and a.emp_id = x.appr_by)    appUser             ");
            query.append("        ,x.appr_date  									                        apprDate            ");
            query.append("  FROM TAWRKDAYRPT x                                                                                  ");
            query.append("        LEFT OUTER JOIN TAWRKDAYRPTPM y                                                      ");
            query.append("           ON  x.comp_no = y.comp_no                                               ");
            query.append("           AND x.wrkdayrpt_id  = y.wrkdayrpt_id                                                   ");
            query.append(" WHERE 1=1                     																		");
            query.append(this.getWhere(maWoDayRptCommonDTO, user));
            query.getOrderByQuery("x.dept_id, x.emp_id, x.start_date desc, x.wrk_time ", maWoDayRptCommonDTO.getOrderBy(), maWoDayRptCommonDTO.getDirection());
            
            return getJdbcTemplate().queryForList(query.toString(maWoDayRptCommonDTO.getIsLoadMaxCount(), maWoDayRptCommonDTO.getFirstRow()));
    }

    public String  findTotalCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoDayRptCommonDTO.getCompNo();

        query.append("SELECT COUNT(DISTINCT x.wrkdayrpt_id)                                                          		");
        query.append("  FROM TAWRKDAYRPT x                                                                                  ");
        query.append("			LEFT OUTER JOIN TAWRKDAYRPTPM y                                 							");
        query.append("				ON  x.comp_no = y.comp_no 																");
        query.append("				AND x.wrkdayrpt_id  = y.wrkdayrpt_id                                   					");
        query.append(" WHERE 1=1                     																		");
        query.append(this.getWhere(maWoDayRptCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        // 회사코드
        query.getAndQuery("x.comp_no", user.getCompNo());

        // 1. 단건 조회 ID는 최우선 처리
        if(!"".equals(maWoDayRptCommonDTO.getWrkDayRptId()))
        {
            query.getAndQuery("x.wrkdayrpt_id", maWoDayRptCommonDTO.getWrkDayRptId());
            return query.toString();
        }

        // 점검분류별 그룹
        if("RINS".equals(maWoDayRptCommonDTO.getWorkKindGrp()))
        {
            query.append("  AND ( EXISTS (SELECT 1 FROM TAPMLST mstr INNER JOIN TAPMINSLIST ins     ");
            query.append("            ON mstr.comp_no = ins.comp_no AND mstr.pm_id = ins.pm_id      ");
            query.append("            AND NVL(mstr.work_kind, 'N') = 'N'                            ");
            query.append("            AND (mstr.pm_type = 'RINS' or mstr.pm_type = 'EINS')          ");
            query.append("            WHERE 1 = 1                                                   ");
            query.append("              AND mstr.comp_no = x.comp_no                                ");
            query.append("              AND y.pmins_id = ins.pminslist_id)                          ");
            query.append("     OR                                                                   ");
            query.append("        EXISTS (SELECT 1 FROM TAPMLST mstr INNER JOIN TAPMINSDLIST ins    ");
            query.append("            ON mstr.comp_no = ins.comp_no AND mstr.pm_id = ins.pm_id      ");
            query.append("            AND NVL(mstr.work_kind,'N') = 'N'                             ");
            query.append("            AND (mstr.pm_type = 'DINS' or mstr.pm_type = 'EINS')          ");
            query.append("            WHERE 1 = 1                                                   ");
            query.append("              AND mstr.comp_no = x.comp_no                                ");
            query.append("              AND y.pmins_id = ins.pminsdlist_id)                         ");
            query.append("     )                                                                    ");
        }
        else if(!"".equals(maWoDayRptCommonDTO.getWorkKindGrp()))
        {
            query.append("  AND ( EXISTS (SELECT 1 FROM TAPMLST mstr INNER JOIN TAPMINSLIST ins     ");
            query.append("            ON mstr.comp_no = ins.comp_no AND mstr.pm_id = ins.pm_id      ");
            query.append("            AND (mstr.pm_type = 'RINS' or mstr.pm_type = 'EINS')          ");
            query.append("            AND mstr.work_kind IN (SELECT a.cdsysd_no                     ");
            query.append("                                     FROM TACDSYSD a                      ");
            query.append("                                    WHERE a.list_type = 'WORK_KIND'       ");
            query.append("                                      AND a.param1 = '"+maWoDayRptCommonDTO.getWorkKindGrp()+"')  ");
            query.append("            WHERE 1 = 1                                                   ");
            query.append("              AND mstr.comp_no = x.comp_no                                ");
            query.append("              AND y.pmins_id = ins.pminslist_id)                          ");
            query.append("     OR                                                                   ");
            query.append("        EXISTS (SELECT 1 FROM TAPMLST mstr INNER JOIN TAPMINSDLIST ins    ");
            query.append("            ON mstr.comp_no = ins.comp_no AND mstr.pm_id = ins.pm_id      ");
            query.append("            AND (mstr.pm_type = 'DINS' or mstr.pm_type = 'EINS')          ");
            query.append("            AND mstr.work_kind IN (SELECT a.cdsysd_no                     ");
            query.append("                                     FROM TACDSYSD a                      ");
            query.append("                                    WHERE a.list_type = 'WORK_KIND'       ");
            query.append("                                      AND a.param1 = '"+maWoDayRptCommonDTO.getWorkKindGrp()+"')  ");
            query.append("            WHERE 1 = 1                                                   ");
            query.append("              AND mstr.comp_no = x.comp_no                                ");
            query.append("              AND y.pmins_id = ins.pminsdlist_id)                         ");
            query.append("     )                                                                    ");
        }

        query.getSysCdQuery(
            "x.wrkdayrpt_status",
            maWoDayRptCommonDTO.getFilterWrkdayrptStatusId(),
            maWoDayRptCommonDTO.getFilterWrkdayrptStatusDesc(),
            "WRKDAYRPT_STATUS",
            user.getCompNo(),
            user.getLangId()
        );

        query.getSysCdQuery(
            "x.wrkdayrpt_type",
            maWoDayRptCommonDTO.getFilterWrkdayrptTypeId(),
            maWoDayRptCommonDTO.getFilterWrkdayrptTypeDesc(),
            "WRKDAYRPT_TYPE",
            user.getCompNo(),
            user.getLangId()
        );

        query.getAndDateQuery("x.wrk_date",
            maWoDayRptCommonDTO.getWrkDateFrom(),
            maWoDayRptCommonDTO.getWrkDateTo()
        );

        query.getDateToDateQuery("x.start_date", "x.end_date",
            maWoDayRptCommonDTO.getFilterStartDate(),
            maWoDayRptCommonDTO.getFilterEndDate()
        );

        query.getDeptLevelQuery(
            "x.dept_id",
            maWoDayRptCommonDTO.getFilterDeptId(),
            maWoDayRptCommonDTO.getFilterDeptDesc(),
            user.getCompNo()
        );

        query.getCodeLikeQuery(
            "x.emp_id",
            "(SELECT emp_name FROM TAEMP WHERE comp_no = x.comp_no AND emp_id = x.emp_id)",
            maWoDayRptCommonDTO.getFilterEmpId(),
            maWoDayRptCommonDTO.getFilterEmpDesc()
        );

        // 결재요청번호 필터
        query.getLikeQuery("x.wrkdayrpt_id", maWoDayRptCommonDTO.getFilterAppReqNo());
        query.getLikeQuery("(SELECT A.apprlist_id  FROM TAAPPRLIST A WHERE A.object_id  = x.wrkdayrpt_id AND A.appr_type = 'WRKDAYRPT')", maWoDayRptCommonDTO.getFilterApprNo());

        return query.toString();
    }

    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWRKDAYRPT                ");
        query.append("WHERE wrkdayrpt_id     = "+id+"        ");
        query.append("  AND comp_no          = '"+compNo+"'  ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    
}