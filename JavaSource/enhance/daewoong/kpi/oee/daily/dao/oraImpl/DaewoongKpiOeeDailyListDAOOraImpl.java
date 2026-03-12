package enhance.daewoong.kpi.oee.daily.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.daewoong.kpi.oee.daily.dao.DaewoongKpiOeeDailyListDAO;
import enhance.daewoong.kpi.oee.daily.dto.DaewoongKpiOeeDailyCommonDTO;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyListForm;

/**
 * 설비효율(일별) 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="daewoongKpiOeeDailyListDAOTarget"
 * @spring.txbn id="daewoongKpiOeeDailyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DaewoongKpiOeeDailyListDAOOraImpl extends BaseJdbcDaoSupportOra implements DaewoongKpiOeeDailyListDAO
{
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findPlantList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                       seqNo                    ");
        query.append("    ,''                      isDelCheck               ");
        query.append("    ,y.plantcd           plantcd                      ");
        query.append("    ,y.plantnm          plantnm           ");
        query.append("    ,ROUND(AVG(y.rateOfLoadOp),2) rateOfLoadOp     ");
        query.append("    ,ROUND(AVG(y.AVAILABILITY),2) AVAILABILITY     ");
        query.append("    ,ROUND(AVG(y.productivity),2) productivity     ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT                            ");
        query.append("        x.plantcd           plantcd                   ");
        query.append("        ,x.plantnm          plantnm           ");
        query.append("        ,x.deptcd            deptcd                   ");
        query.append("        ,x.deptnm           deptnm            ");
        query.append("        ,x.partcd            partcd                   ");
        query.append("        ,x.partnm           partnm            ");
        query.append("        ,x.eqpcd             eqpcd                    ");
        query.append("        ,x.eqpnm            eqpnm                     ");
        query.append("        ,ROUND(SUM(CASE WHEN x.workse LIKE '%R' THEN x.sumworktime END)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime))*100,2) rateOfLoadOp      ");
        query.append("        ,ROUND(SUM(x.sumworktime)/DECODE((COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60),0,NULL,(COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60))*100,2) AVAILABILITY          ");
        query.append("        ,ROUND((SUM(x.resultqty)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime)))/(x.eqplogicqty/DECODE(x.stdrun,0,NULL,x.stdrun))*100,2)       productivity                 ");
        query.append("    FROM              ");
        query.append("        (                     ");
        query.append("        SELECT                        ");
        query.append("            TO_CHAR(a.workentm,'YYYY-MM-DD')      DAY                     ");
        query.append("            ,a.workse                           workse                ");
        query.append("            ,(a.workentm-a.worksttm)*24*60                  sumworktime               ");
        query.append("            ,a.workentm                       workentm                ");
        query.append("            ,a.resultqty                         resultqty            ");
        query.append("            ,a.plantcd                           plantcd                      ");
        query.append("            ,a.plantnm                          plantnm               ");
        query.append("            ,a.deptcd                           deptcd                    ");
        query.append("            ,a.deptnm                          deptnm             ");
        query.append("            ,a.partcd                           partcd                    ");
        query.append("            ,a.partnm                          partnm             ");
        query.append("            ,a.eqpcd                           eqpcd                      ");
        query.append("            ,a.eqpnm                          eqpnm               ");
        query.append("            ,b.loadtm                            loadtm               ");
        query.append("            ,b.eqplogicqty                     eqplogicqty                ");
        query.append("            ,b.stdrun                            stdrun               ");
        query.append("        FROM TXDWHP_POPEQACT a INNER JOIN TXDWHP_POPEQ b              ");
        query.append("        ON a.eqpid = b.eqpid              ");
        query.append("        WHERE 1=1                     ");
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
        query.append("        ) x                       ");
        query.append("    GROUP BY                      ");
        query.append("        x.plantcd                         ");
        query.append("        ,x.plantnm        ");
        query.append("        ,x.deptcd                                             ");
        query.append("        ,x.deptnm                                 ");
        query.append("        ,x.partcd                                 ");
        query.append("        ,x.partnm                                 ");
        query.append("        ,x.eqpcd                                      ");
        query.append("        ,x.eqpnm                                  ");
        query.append("        ,x.loadtm             ");
        query.append("        ,x.eqplogicqty                ");
        query.append("        ,x.stdrun             ");
        query.append("    ) y       ");
        query.append("GROUP BY                      ");
        query.append("    y.plantcd                         ");
        query.append("    ,y.plantnm        ");
        query.append("ORDER BY y.plantnm           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findDeptList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                       seqNo                    ");
        query.append("    ,''                      isDelCheck               ");
        query.append("    ,y.plantcd           plantcd                      ");
        query.append("    ,y.plantnm          plantnm           ");
        query.append("    ,y.deptcd            deptcd                   ");
        query.append("    ,y.deptnm           deptnm            ");
        query.append("    ,ROUND(AVG(y.rateOfLoadOp),2) rateOfLoadOp     ");
        query.append("    ,ROUND(AVG(y.AVAILABILITY),2) AVAILABILITY     ");
        query.append("    ,ROUND(AVG(y.productivity),2) productivity     ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT                            ");
        query.append("        x.plantcd           plantcd                   ");
        query.append("        ,x.plantnm          plantnm           ");
        query.append("        ,x.deptcd            deptcd                   ");
        query.append("        ,x.deptnm           deptnm            ");
        query.append("        ,x.partcd            partcd                   ");
        query.append("        ,x.partnm           partnm            ");
        query.append("        ,x.eqpcd             eqpcd                    ");
        query.append("        ,x.eqpnm            eqpnm                     ");
        query.append("        ,ROUND(SUM(CASE WHEN x.workse LIKE '%R' THEN x.sumworktime END)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime))*100,2) rateOfLoadOp      ");
        query.append("        ,ROUND(SUM(x.sumworktime)/DECODE((COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60),0,NULL,(COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60))*100,2) AVAILABILITY          ");
        query.append("        ,ROUND((SUM(x.resultqty)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime)))/(x.eqplogicqty/DECODE(x.stdrun,0,NULL,x.stdrun))*100,2)       productivity                 ");
        query.append("    FROM              ");
        query.append("        (                     ");
        query.append("        SELECT                        ");
        query.append("            TO_CHAR(a.workentm,'YYYY-MM-DD')      DAY                     ");
        query.append("            ,a.workse                           workse                ");
        query.append("            ,(a.workentm-a.worksttm)*24*60                  sumworktime               ");
        query.append("            ,a.workentm                       workentm                ");
        query.append("            ,a.resultqty                         resultqty            ");
        query.append("            ,a.plantcd                           plantcd                      ");
        query.append("            ,a.plantnm                          plantnm               ");
        query.append("            ,a.deptcd                           deptcd                    ");
        query.append("            ,a.deptnm                          deptnm             ");
        query.append("            ,a.partcd                           partcd                    ");
        query.append("            ,a.partnm                          partnm             ");
        query.append("            ,a.eqpcd                           eqpcd                      ");
        query.append("            ,a.eqpnm                          eqpnm               ");
        query.append("            ,b.loadtm                            loadtm               ");
        query.append("            ,b.eqplogicqty                     eqplogicqty                ");
        query.append("            ,b.stdrun                            stdrun               ");
        query.append("        FROM TXDWHP_POPEQACT a INNER JOIN TXDWHP_POPEQ b              ");
        query.append("        ON a.eqpid = b.eqpid              ");
        query.append("        WHERE 1=1                     ");
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
        query.append("        ) x                       ");
        query.append("    GROUP BY                      ");
        query.append("        x.plantcd                         ");
        query.append("        ,x.plantnm        ");
        query.append("        ,x.deptcd                                             ");
        query.append("        ,x.deptnm                                 ");
        query.append("        ,x.partcd                                 ");
        query.append("        ,x.partnm                                 ");
        query.append("        ,x.eqpcd                                      ");
        query.append("        ,x.eqpnm                                  ");
        query.append("        ,x.loadtm             ");
        query.append("        ,x.eqplogicqty                ");
        query.append("        ,x.stdrun             ");
        query.append("    ) y       ");
        query.append("GROUP BY                      ");
        query.append("    y.plantcd                         ");
        query.append("    ,y.plantnm        ");
        query.append("    ,y.deptcd                                             ");
        query.append("    ,y.deptnm                                 ");
        query.append("ORDER BY y.plantnm, y.deptnm           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findPartList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                       seqNo                    ");
        query.append("    ,''                      isDelCheck               ");
        query.append("    ,y.plantcd           plantcd                      ");
        query.append("    ,y.plantnm          plantnm           ");
        query.append("    ,y.deptcd            deptcd                   ");
        query.append("    ,y.deptnm           deptnm            ");
        query.append("    ,y.partcd            partcd                   ");
        query.append("    ,y.partnm           partnm            ");
        query.append("    ,ROUND(AVG(y.rateOfLoadOp),2) rateOfLoadOp     ");
        query.append("    ,ROUND(AVG(y.AVAILABILITY),2) AVAILABILITY     ");
        query.append("    ,ROUND(AVG(y.productivity),2) productivity     ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT                            ");
        query.append("        x.plantcd           plantcd                   ");
        query.append("        ,x.plantnm          plantnm           ");
        query.append("        ,x.deptcd            deptcd                   ");
        query.append("        ,x.deptnm           deptnm            ");
        query.append("        ,x.partcd            partcd                   ");
        query.append("        ,x.partnm           partnm            ");
        query.append("        ,x.eqpcd             eqpcd                    ");
        query.append("        ,x.eqpnm            eqpnm                     ");
        query.append("        ,ROUND(SUM(CASE WHEN x.workse LIKE '%R' THEN x.sumworktime END)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime))*100,2) rateOfLoadOp      ");
        query.append("        ,ROUND(SUM(x.sumworktime)/DECODE((COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60),0,NULL,(COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60))*100,2) AVAILABILITY          ");
        query.append("        ,ROUND((SUM(x.resultqty)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime)))/(x.eqplogicqty/DECODE(x.stdrun,0,NULL,x.stdrun))*100,2)       productivity                 ");
        query.append("    FROM              ");
        query.append("        (                     ");
        query.append("        SELECT                        ");
        query.append("            TO_CHAR(a.workentm,'YYYY-MM-DD')      DAY                     ");
        query.append("            ,a.workse                           workse                ");
        query.append("            ,(a.workentm-a.worksttm)*24*60                  sumworktime               ");
        query.append("            ,a.workentm                       workentm                ");
        query.append("            ,a.resultqty                         resultqty            ");
        query.append("            ,a.plantcd                           plantcd                      ");
        query.append("            ,a.plantnm                          plantnm               ");
        query.append("            ,a.deptcd                           deptcd                    ");
        query.append("            ,a.deptnm                          deptnm             ");
        query.append("            ,a.partcd                           partcd                    ");
        query.append("            ,a.partnm                          partnm             ");
        query.append("            ,a.eqpcd                           eqpcd                      ");
        query.append("            ,a.eqpnm                          eqpnm               ");
        query.append("            ,b.loadtm                            loadtm               ");
        query.append("            ,b.eqplogicqty                     eqplogicqty                ");
        query.append("            ,b.stdrun                            stdrun               ");
        query.append("        FROM TXDWHP_POPEQACT a INNER JOIN TXDWHP_POPEQ b              ");
        query.append("        ON a.eqpid = b.eqpid              ");
        query.append("        WHERE 1=1                     ");
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
        query.append("        ) x                       ");
        query.append("    GROUP BY                      ");
        query.append("        x.plantcd                         ");
        query.append("        ,x.plantnm        ");
        query.append("        ,x.deptcd                                             ");
        query.append("        ,x.deptnm                                 ");
        query.append("        ,x.partcd                                 ");
        query.append("        ,x.partnm                                 ");
        query.append("        ,x.eqpcd                                      ");
        query.append("        ,x.eqpnm                                  ");
        query.append("        ,x.loadtm             ");
        query.append("        ,x.eqplogicqty                ");
        query.append("        ,x.stdrun             ");
        query.append("    ) y       ");
        query.append("GROUP BY                      ");
        query.append("    y.plantcd                         ");
        query.append("    ,y.plantnm        ");
        query.append("    ,y.deptcd                                             ");
        query.append("    ,y.deptnm                                 ");
        query.append("    ,y.partcd                                 ");
        query.append("    ,y.partnm                                 ");
        query.append("ORDER BY y.plantnm, y.deptnm, y.partnm           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findEqpList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                       seqNo                    ");
        query.append("    ,''                      isDelCheck               ");
        query.append("    ,y.plantcd           plantcd                      ");
        query.append("    ,y.plantnm          plantnm           ");
        query.append("    ,y.deptcd            deptcd                   ");
        query.append("    ,y.deptnm           deptnm            ");
        query.append("    ,y.partcd            partcd                   ");
        query.append("    ,y.partnm           partnm            ");
        query.append("    ,y.eqpcd             eqpcd                    ");
        query.append("    ,y.eqpnm            eqpnm                 ");
        query.append("    ,ROUND(AVG(y.rateOfLoadOp),2) rateOfLoadOp     ");
        query.append("    ,ROUND(AVG(y.AVAILABILITY),2) AVAILABILITY     ");
        query.append("    ,ROUND(AVG(y.productivity),2) productivity     ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT                            ");
        query.append("        x.plantcd           plantcd                   ");
        query.append("        ,x.plantnm          plantnm           ");
        query.append("        ,x.deptcd            deptcd                   ");
        query.append("        ,x.deptnm           deptnm            ");
        query.append("        ,x.partcd            partcd                   ");
        query.append("        ,x.partnm           partnm            ");
        query.append("        ,x.eqpcd             eqpcd                    ");
        query.append("        ,x.eqpnm            eqpnm                     ");
        query.append("        ,ROUND(SUM(CASE WHEN x.workse LIKE '%R' THEN x.sumworktime END)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime))*100,2) rateOfLoadOp      ");
        query.append("        ,ROUND(SUM(x.sumworktime)/DECODE((COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60),0,NULL,(COUNT(TO_CHAR(x.workentm,'YYYY-MM-DD'))*x.loadtm*60))*100,2) AVAILABILITY          ");
        query.append("        ,ROUND((SUM(x.resultqty)/DECODE(SUM(x.sumworktime),0,NULL,SUM(x.sumworktime)))/(x.eqplogicqty/DECODE(x.stdrun,0,NULL,x.stdrun))*100,2)       productivity                 ");
        query.append("    FROM              ");
        query.append("        (                     ");
        query.append("        SELECT                        ");
        query.append("            TO_CHAR(a.workentm,'YYYY-MM-DD')      DAY                     ");
        query.append("            ,a.workse                           workse                ");
        query.append("            ,(a.workentm-a.worksttm)*24*60                  sumworktime               ");
        query.append("            ,a.workentm                       workentm                ");
        query.append("            ,a.resultqty                         resultqty            ");
        query.append("            ,a.plantcd                           plantcd                      ");
        query.append("            ,a.plantnm                          plantnm               ");
        query.append("            ,a.deptcd                           deptcd                    ");
        query.append("            ,a.deptnm                          deptnm             ");
        query.append("            ,a.partcd                           partcd                    ");
        query.append("            ,a.partnm                          partnm             ");
        query.append("            ,a.eqpcd                           eqpcd                      ");
        query.append("            ,a.eqpnm                          eqpnm               ");
        query.append("            ,b.loadtm                            loadtm               ");
        query.append("            ,b.eqplogicqty                     eqplogicqty                ");
        query.append("            ,b.stdrun                            stdrun               ");
        query.append("        FROM TXDWHP_POPEQACT a INNER JOIN TXDWHP_POPEQ b              ");
        query.append("        ON a.eqpid = b.eqpid              ");
        query.append("        WHERE 1=1                     ");
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
        query.append("        ) x                       ");
        query.append("    GROUP BY                      ");
        query.append("        x.plantcd                         ");
        query.append("        ,x.plantnm        ");
        query.append("        ,x.deptcd                                             ");
        query.append("        ,x.deptnm                                 ");
        query.append("        ,x.partcd                                 ");
        query.append("        ,x.partnm                                 ");
        query.append("        ,x.eqpcd                                      ");
        query.append("        ,x.eqpnm                                  ");
        query.append("        ,x.loadtm             ");
        query.append("        ,x.eqplogicqty                ");
        query.append("        ,x.stdrun             ");
        query.append("    ) y       ");
        query.append("GROUP BY                      ");
        query.append("    y.plantcd                         ");
        query.append("    ,y.plantnm        ");
        query.append("    ,y.deptcd                                             ");
        query.append("    ,y.deptnm                                 ");
        query.append("    ,y.partcd                                 ");
        query.append("    ,y.partnm                                 ");
        query.append("    ,y.eqpcd                                      ");
        query.append("    ,y.eqpnm                  ");
        query.append("ORDER BY y.plantnm, y.deptnm, y.partnm, y.eqpnm           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    public String getWhere(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm,User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        DaewoongKpiOeeDailyCommonDTO daewoongKpiOeeDailyCommonDTO = daewoongKpiOeeDailyListForm.getDaewoongKpiOeeDailyCommonDTO();
        
        query.append("AND a.workentm IS NOT NULL      ");
        
        String fromDate = CommonUtil.dateToData(daewoongKpiOeeDailyCommonDTO.getFilterStartDate());
        String toDate   = CommonUtil.dateToData(daewoongKpiOeeDailyCommonDTO.getFilterEndDate());
        
        if (fromDate != null && !"".equals(fromDate) && !"null".equals(fromDate))
        {
            query.append("AND a.workentm >= TO_DATE('"+fromDate+" 00:00:00','YYYYMMDD HH24:MI:SS')     ");
        }
        
        if (toDate != null && !"".equals(toDate) && !"null".equals(toDate))
        {
            query.append("AND a.workentm <= TO_DATE('"+toDate+" 23:59:59','YYYYMMDD HH24:MI:SS')        ");
        }        
        return query.toString();
    }
    
}