package dream.work.cal.pmptrlmonth.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmptrlmonth.dao.WorkCalPmPtrlMonthListDAO;
import dream.work.cal.pmptrlmonth.dto.WorkCalPmPtrlMonthCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  youngjoo38
 * @version $Id: WorkCalPmPtrlMonthListDAO.java,v 1.0 2017/09/24 09:14:12 youngjoo38 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmPtrlMonthListDAOTarget"
 * @spring.txbn id="workCalPmPtrlMonthListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmPtrlMonthListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmPtrlMonthListDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: WorkCalPmPtrlMonthListDAO.java,v 1.0 2017/09/24 09:14:12 youngjoo38 Exp $
     * @since   1.0
     *
     * @param workCalPmPtrlMonthCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmPtrlMonthCommonDTO workCalPmPtrlMonthCommonDTO, User user)
    {

        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                        ");
        query.append("      ''                              AS seqNo                                ");
        query.append("      ,''                             AS isDelCheck                           ");
        query.append("      , x.sched_date                    AS schedDate                          ");
        query.append("      , y.pmptrlrsltlist_id             AS PMPTRLRSLTLISTID                   ");
        query.append("      , x.pmptrlsched_id                AS PMPTRLSCHEDID                      ");
        query.append("      , x.pm_id                         AS ptrlWorkNo                         ");
        query.append("      , y.description                   AS ptrlWorkTitle                      ");
        query.append("      , y.dept_id                       AS deptId                             ");
        query.append("      , (SELECT a.description FROM TADEPT a WHERE y.dept_id = a.dept_id)                AS dept                   ");
        query.append("      , y.shift_type                  AS shiftType                            ");
        query.append("      , y.pmsched_status                AS proStatusId                        ");
        query.append("      , SFACODE_TO_DESC(y.pmsched_status, 'PMSCHED_STATUS', 'SYS', y.comp_no, '"+user.getLangId()+"')   AS proStatus                ");
        query.append("      , y.end_date || ' ' || y.end_time   AS ptrlCompleteDate                 ");
        query.append("      , y.emp_id                        AS managerId                          ");
        query.append("      , (SELECT emp_name                                                      ");
        query.append("         FROM TAEMP a                                                         ");
        query.append("         WHERE y.emp_id = a.emp_id)   AS managerDesc                          ");
        query.append("      , y.close_id                      AS ptrlInspectorId                    ");
        query.append("      , (SELECT emp_name                                                      ");
        query.append("         FROM TAEMP a                                                         ");
        query.append("         WHERE y.close_id = a.emp_id) AS ptrlInspector                        ");
        query.append("      , y.REMARK                        AS REMARK                             ");
        query.append("FROM TAPMPTRLSCHED x JOIN TAPMPTRLRSLTLIST y                                  ");
        query.append("ON x.pmptrlrsltlist_id = y.pmptrlrsltlist_id                                  ");
        query.append("WHERE  1=1                                                                    ");
        query.append(this.getWhere(workCalPmPtrlMonthCommonDTO,user));
      //위치
        if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqLocId())||!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqLocDesc())){
            if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqLocId()))
            {
                query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMLST             ");
                query.append("                        WHERE comp_no=x.comp_no       ");
                query.append("                         AND eqloc_id= '"+workCalPmPtrlMonthCommonDTO.getFilterEqLocId()+"')      ");
            }
            else if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqLocDesc()))
            {
                query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMLST                 ");
                query.append("                WHERE comp_no=x.comp_no                   ");
                query.append("                AND eqloc_id=(SELECT eqloc_id             ");
                query.append("                              FROM TAEQLOC                                                                         ");
                query.append("                              WHERE comp_no=x.comp_no                                                              ");
                query.append("                              AND description  LIKE '%"+workCalPmPtrlMonthCommonDTO.getFilterEqLocDesc()+"%'       ");
                query.append("                                                                                 ))                                ");

            }
        }
        //종류
        if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqCtgDesc())){
            if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqCtgId()))
            {
                query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMLST             ");
                query.append("                WHERE comp_no=x.comp_no                                                                    ");
                query.append("                AND eqloc_id=(SELECT eqloc_id        ");
                query.append("                              FROM TAEQUIPMENT       ");
                query.append("                              WHERE comp_no=x.comp_no        ");
                query.append("                              AND eqctg_id=   '"+workCalPmPtrlMonthCommonDTO.getFilterEqCtgId()+"'    ) )    ");

            }
            else if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterEqCtgDesc()))
            {
                query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMLST                                                                                       ");
                query.append("                WHERE comp_no=x.comp_no                                                                                         ");
                query.append("                AND eqloc_id=(SELECT eqloc_id                                                                                   ");
                query.append("                              FROM TAEQUIPMENT                                                                                  ");
                query.append("                              WHERE comp_no=x.comp_no                                                                           ");
                query.append("                              AND eqctg_id=(SELECT eqctg_id                                                                     ");
                query.append("                                            FROM TAEQCTG                                                                        ");
                query.append("                                            WHERE comp_no=x.comp_no                                                             ");
                query.append("                                            AND description LIKE '%"+workCalPmPtrlMonthCommonDTO.getFilterEqCtgDesc()+"%')))     ");
                query.append("                              ");

            }
        }
        
        
        
        query.getOrderByQuery("x.pm_id", workCalPmPtrlMonthCommonDTO.getOrderBy(), workCalPmPtrlMonthCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString());
    }

    /**
     * find Schedule
     * @author  youngjoo38
     * @version $Id: WorkCalPmPtrlMonthListDAO.java,v 1.0 2017/09/24 09:14:12 youngjoo38 Exp $
     * @since   1.0
     *
     * @param workCalPmPtrlMonthCommonDTO
     * @return List
     */
    public String[][] findSchedule(WorkCalPmPtrlMonthCommonDTO workCalPmPtrlMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String yyyymm      = workCalPmPtrlMonthCommonDTO.getFilterYyyymm().substring(0, 6);
        
        query.append("select                                                                                         ");
        query.append("         a.tday                                                                        as  day ");
        query.append("        ,CEIL((TO_NUMBER(SUBSTR(a.tday, 7, 2)) + 7 - to_number(a.dow))/7)              as week ");
        query.append("        ,a.dow                                                                         as dow  ");
        query.append("        ,nvl(b.pCnt,0)                                                                 as pCnt ");
        query.append("        ,nvl(b.sCnt,0)                                                                 as sCnt ");
        query.append("        ,nvl(b.cCnt,0)                                                                 as cCnt ");
        query.append("from TADAY a left outer join                                                                   ");
        query.append("       (select                                                                                 ");
        query.append("               x.plan_date                                                                    ");
        query.append("              ,sum(1) pCnt                  ");
        query.append("              ,sum((case when z.pmsched_status = 'S' then 1 else 0 end)) sCnt                  ");
        query.append("              ,sum((case when z.pmsched_status = 'C' then 1 else 0 end)) cCnt                  ");
        query.append("        from TAPMPTRLSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id");
        
        query.append("        JOIN TAPMPTRLRSLTLIST z                                                                ");
        query.append("        ON x.pmptrlrsltlist_id = z.pmptrlrsltlist_id                                           ");
        query.append("        where 1=1                                    ");
        query.append(this.getWhere(workCalPmPtrlMonthCommonDTO,user));
        //위치
        query.getCodeLikeQuery("y.eqloc_id", "(SELECT description FROM TAEQLOC WHERE eqloc_id=y.eqloc_id)", workCalPmPtrlMonthCommonDTO.getFilterEqLocId(), workCalPmPtrlMonthCommonDTO.getFilterEqLocDesc());
        //종류
        query.getCodeLikeQuery("(SELECT eqctg_id FROM TAEQUIPMENT WHERE eqloc_id=y.eqloc_id)", "(SELECT description FROM TAEQCTG WHERE eqctg_id=(SELECT eqctg_id FROM TAEQUIPMENT WHERE eqloc_id =y.eqloc_id))", workCalPmPtrlMonthCommonDTO.getFilterEqCtgId(), workCalPmPtrlMonthCommonDTO.getFilterEqCtgDesc());
        query.append("            and x.comp_no=   '"+user.getCompNo()+"'  ");
        query.append("            and x.plan_date like '"+yyyymm +"%'     ");
        query.append("       group by x.plan_date                         ");
        query.append("       ) b on a.tday = b.plan_date                  ");
        query.append("where 1=1                                            ");
        query.append("    and a.tday like '"+yyyymm +"%'                   ");
        query.append("order by a.tday                                      ");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: WorkCalPmPtrlMonthListDAO.java,v 1.0 2017/09/24 09:14:12 youngjoo38 Exp $
     * @since   1.0
     *
     * @param day
     * @param status
     * @param compNo
     * @param deptId
     * @param deptDesc
     * @return
     * @throws Exception
     */
    private String getWhere(WorkCalPmPtrlMonthCommonDTO workCalPmPtrlMonthCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmPtrlMonthCommonDTO.getYyyymmdd();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        
    	query.append("  AND x.plan_date like        '"+yyyymmdd+"%'				");
    	// 순회업무명
        query.getLikeQuery("y.description", workCalPmPtrlMonthCommonDTO.getFilterPtrlWorkTitle());

        // 부서
        if (!"".equals(workCalPmPtrlMonthCommonDTO.getFilterDeptId()))
        {
            query.getAndQuery("y.dept_id", workCalPmPtrlMonthCommonDTO.getFilterDeptId());
            return query.toString();
        }
        else if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterDeptDesc()))
        {
            query.append("AND y.dept_id IN (SELECT a.dept_id        ");
            query.append("                    FROM   TAEMP a        ");
            query.append("                    WHERE  1=1            ");
            query.getLikeQuery("a.description", workCalPmPtrlMonthCommonDTO.getFilterDeptDesc());
            query.append("                    )                     ");
        }
        
        if("P".equals(workCalPmPtrlMonthCommonDTO.getSchedType())){
            query.append("  AND x.pmsched_status = 'P'                                                              ");
        }
        else if("S".equals(workCalPmPtrlMonthCommonDTO.getSchedType())){
            query.append("  AND x.pmsched_status = 'S'                                                              ");
        }
        else if("C".equals(workCalPmPtrlMonthCommonDTO.getSchedType())){
            query.append("  AND x.pmsched_status = 'C'                                                              ");
        }
        
        // 작업그룹
        query.getAndQuery("y.wkctr_id", workCalPmPtrlMonthCommonDTO.getFilterPtrlWorkGrpId());
        
        // 담당자
        if (!"".equals(workCalPmPtrlMonthCommonDTO.getFilterManagerId()))
        {
            query.getAndQuery("y.emp_id", workCalPmPtrlMonthCommonDTO.getFilterManagerId());
            return query.toString();
        }
        else if(!"".equals(workCalPmPtrlMonthCommonDTO.getFilterManagerDesc()))
        {
            query.append("AND y.emp_id IN (SELECT a.emp_id          ");
            query.append("                    FROM   TAEMP a        ");
            query.append("                    WHERE  1=1            ");
            query.getLikeQuery("a.emp_name", workCalPmPtrlMonthCommonDTO.getFilterManagerDesc());
            query.append("                    )                     ");
        }
        
        // 순회업무#
        query.getLikeQuery("x.pm_id", workCalPmPtrlMonthCommonDTO.getFilterPtrlWorkNo());
        
        //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmPtrlMonthCommonDTO.getFilterWoTypeId(),workCalPmPtrlMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        query.getSysCdQuery("y.pm_type", workCalPmPtrlMonthCommonDTO.getFilterPmTypeId(),workCalPmPtrlMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmPtrlMonthCommonDTO.getFilterWorkKindId(),workCalPmPtrlMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());

        return query.toString();
    }

    /**
     * delete
     * @author youngjoo38
     * @version $Id: WorkCalPmPtrlMonthListDAO.java,v 1.0 2017/09/24 08:25:47 youngjoo38 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, User user)
    {
    	
    	QueryBuffer query = new QueryBuffer();
    	
    	String pmPtrlSchedId = id;
    	
    	int result = 0;
        query.append("DELETE FROM TAPMPTRLSCHED     ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pmptrlsched_id =  ?     ");
        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmPtrlSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMPTRLRSLTLIST   ");
        query.append("WHERE comp_no = ?              ");
        query.append("  AND pmptrlsched_id =  ?      ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmPtrlSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }


    
}