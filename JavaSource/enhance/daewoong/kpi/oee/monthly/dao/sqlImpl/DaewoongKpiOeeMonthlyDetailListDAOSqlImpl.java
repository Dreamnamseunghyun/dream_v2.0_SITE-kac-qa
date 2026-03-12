package enhance.daewoong.kpi.oee.monthly.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class DaewoongKpiOeeMonthlyDetailListDAOSqlImpl extends BaseJdbcDaoSupportSql implements DaewoongKpiOeeMonthlyDetailListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("    a.month                     month                ");
        query.append("    ,AVG(a.resultqty)     rateOfLoadOp            ");
        query.append("    ,AVG(a.resultqty)     AVAILABILITY            ");
        query.append("    ,AVG(a.resultqty)     productivity        ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT        ");
        query.append("        TO_CHAR(workentm,'YYYY-MM')      month     ");
        query.append("        ,resultqty                                      resultqty     ");
        query.append("    FROM TXDWHP_POPEQACT      ");
        query.append("    WHERE 1=1     ");
        query.append(this.getWhere(daewoongKpiOeeMonthlyDetailListForm,loginUser));
        query.append("    ) a       ");
        query.append("GROUP BY a.month       ");
        query.append("ORDER BY a.month       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String getWhere(DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm,User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        DaewoongKpiOeeMonthlyCommonDTO daewoongKpiOeeMonthlyCommonDTO = daewoongKpiOeeMonthlyDetailListForm.getDaewoongKpiOeeMonthlyCommonDTO();
        DaewoongKpiOeeMonthlyDetailListDTO daewoongKpiOeeMonthlyDetailListDTO = daewoongKpiOeeMonthlyDetailListForm.getDaewoongKpiOeeMonthlyDetailListDTO();
        
        query.getAndQuery("plantcd", daewoongKpiOeeMonthlyDetailListDTO.getPlantcd());
        query.getAndQuery("deptcd", daewoongKpiOeeMonthlyDetailListDTO.getDeptcd());
        query.getAndQuery("partcd", daewoongKpiOeeMonthlyDetailListDTO.getPartcd());
        query.getAndQuery("eqpcd", daewoongKpiOeeMonthlyDetailListDTO.getEqpcd());
        
        query.append("AND workentm IS NOT NULL      ");
        
        String fromDate = daewoongKpiOeeMonthlyCommonDTO.getFilterStartDate();
        String toDate   = daewoongKpiOeeMonthlyCommonDTO.getFilterEndDate();
        
        if (fromDate != null && !"".equals(fromDate) && !"null".equals(fromDate))
        {
            query.append("AND workentm >= TO_DATE('"+fromDate+"','YYYY-MM')     ");
        }
        
        if (toDate != null && !"".equals(toDate) && !"null".equals(toDate))
        {
            query.append("AND workentm < ADD_MONTHS(TO_DATE('"+toDate+"','YYYY-MM'),1)        ");
        }        
        
        return query.toString();
    }
    
}