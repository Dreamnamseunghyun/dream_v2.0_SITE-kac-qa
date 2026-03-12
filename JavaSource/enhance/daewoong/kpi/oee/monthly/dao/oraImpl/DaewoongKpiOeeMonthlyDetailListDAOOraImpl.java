package enhance.daewoong.kpi.oee.monthly.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.daewoong.kpi.oee.monthly.dao.DaewoongKpiOeeMonthlyDetailListDAO;
import enhance.daewoong.kpi.oee.monthly.dto.DaewoongKpiOeeMonthlyCommonDTO;
import enhance.daewoong.kpi.oee.monthly.dto.DaewoongKpiOeeMonthlyDetailListDTO;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyDetailListForm;

/**
 * 설비효율(월별) 상세 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="daewoongKpiOeeMonthlyDetailListDAOTarget"
 * @spring.txbn id="daewoongKpiOeeMonthlyDetailListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DaewoongKpiOeeMonthlyDetailListDAOOraImpl extends BaseJdbcDaoSupportOra implements DaewoongKpiOeeMonthlyDetailListDAO
{
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeMonthlyListForm
     * @param loginUser
     * @return List
     */
    public List findDetailList(DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                       seqNo                    ");
        query.append("    ,''                      isDelCheck               ");
        query.append("    ,y.month               month                      ");
        query.append("    ,ROUND(AVG(y.rateOfLoadOp),2) rateOfLoadOp     ");
        query.append("    ,ROUND(AVG(y.AVAILABILITY),2) AVAILABILITY     ");
        query.append("    ,ROUND(AVG(y.productivity),2) productivity     ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT                            ");
        query.append("        x.month                   month           ");
        query.append("        ,x.plantcd           plantcd                   ");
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
        query.append("            TO_CHAR(a.workentm,'YYYY-MM')      month                     ");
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
        query.append(this.getWhere(daewoongKpiOeeMonthlyDetailListForm,loginUser));
        query.append("        ) x                       ");
        query.append("    GROUP BY                      ");
        query.append("        x.month                         ");
        query.append("        ,x.plantcd                         ");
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
        query.append("    y.month                         ");
        query.append("ORDER BY y.month        ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String getWhere(DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm,User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        DaewoongKpiOeeMonthlyCommonDTO daewoongKpiOeeMonthlyCommonDTO = daewoongKpiOeeMonthlyDetailListForm.getDaewoongKpiOeeMonthlyCommonDTO();
        DaewoongKpiOeeMonthlyDetailListDTO daewoongKpiOeeMonthlyDetailListDTO = daewoongKpiOeeMonthlyDetailListForm.getDaewoongKpiOeeMonthlyDetailListDTO();
        
        query.getAndQuery("a.plantcd", daewoongKpiOeeMonthlyDetailListDTO.getPlantcd());
        query.getAndQuery("a.deptcd", daewoongKpiOeeMonthlyDetailListDTO.getDeptcd());
        query.getAndQuery("a.partcd", daewoongKpiOeeMonthlyDetailListDTO.getPartcd());
        query.getAndQuery("a.eqpcd", daewoongKpiOeeMonthlyDetailListDTO.getEqpcd());
        
        query.append("AND a.workentm IS NOT NULL      ");
        
        String fromDate = daewoongKpiOeeMonthlyCommonDTO.getFilterStartDate();
        String toDate   = daewoongKpiOeeMonthlyCommonDTO.getFilterEndDate();
        
        if (fromDate != null && !"".equals(fromDate) && !"null".equals(fromDate))
        {
            query.append("AND a.workentm >= TO_DATE('"+fromDate+"','YYYY-MM')     ");
        }
        
        if (toDate != null && !"".equals(toDate) && !"null".equals(toDate))
        {
            query.append("AND a.workentm < ADD_MONTHS(TO_DATE('"+toDate+"','YYYY-MM'),1)        ");
        }        
        
        return query.toString();
    }
    
}