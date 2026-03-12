package enhance.daewoong.kpi.oee.monthly.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.daewoong.kpi.oee.monthly.dao.DaewoongKpiOeeMonthlyListDAO;
import enhance.daewoong.kpi.oee.monthly.dto.DaewoongKpiOeeMonthlyCommonDTO;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyListForm;

/**
 * 설비효율(월별) 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="daewoongKpiOeeMonthlyListDAOTarget"
 * @spring.txbn id="daewoongKpiOeeMonthlyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DaewoongKpiOeeMonthlyListDAOSqlImpl extends BaseJdbcDaoSupportSql implements DaewoongKpiOeeMonthlyListDAO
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
    public List findPlantList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                    seqNo        ");
        query.append("    ,''                   isDelCheck  ");
        query.append("    ,plantcd           plantcd      ");
        query.append("    ,plantnm          plantnm      ");
        query.append("    ,AVG(resultqty) rateOfLoadOp      ");
        query.append("    ,AVG(resultqty) AVAILABILITY      ");
        query.append("    ,AVG(resultqty) productivity      ");
        query.append("FROM TXDWHP_POPEQACT      ");
        query.append("WHERE 1=1     ");
        query.append(this.getWhere(daewoongKpiOeeMonthlyListForm,loginUser));
        query.append("GROUP BY      ");
        query.append("    plantcd      ");
        query.append("    ,plantnm      ");
        query.append("ORDER BY plantnm		");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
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
    public List findDeptList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                    seqNo        ");
        query.append("    ,''                   isDelCheck  ");
        query.append("    ,plantcd           plantcd      ");
        query.append("    ,plantnm          plantnm      ");
        query.append("    ,deptcd           deptcd       ");
        query.append("    ,deptnm          deptnm       ");
        query.append("    ,AVG(resultqty) rateOfLoadOp      ");
        query.append("    ,AVG(resultqty) AVAILABILITY      ");
        query.append("    ,AVG(resultqty) productivity      ");
        query.append("FROM TXDWHP_POPEQACT      ");
        query.append("WHERE 1=1     ");
        query.append(this.getWhere(daewoongKpiOeeMonthlyListForm,loginUser));
        query.append("GROUP BY      ");
        query.append("    plantcd      ");
        query.append("    ,plantnm      ");
        query.append("    ,deptcd       ");
        query.append("    ,deptnm       ");
        query.append("ORDER BY plantnm, deptnm       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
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
    public List findPartList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                    seqNo        ");
        query.append("    ,''                   isDelCheck  ");
        query.append("    ,plantcd           plantcd      ");
        query.append("    ,plantnm          plantnm      ");
        query.append("    ,deptcd           deptcd       ");
        query.append("    ,deptnm          deptnm       ");
        query.append("    ,partcd           partcd        ");
        query.append("    ,partnm           partnm       ");
        query.append("    ,AVG(resultqty) rateOfLoadOp      ");
        query.append("    ,AVG(resultqty) AVAILABILITY      ");
        query.append("    ,AVG(resultqty) productivity      ");
        query.append("FROM TXDWHP_POPEQACT      ");
        query.append("WHERE 1=1     ");
        query.append(this.getWhere(daewoongKpiOeeMonthlyListForm,loginUser));
        query.append("GROUP BY      ");
        query.append("    plantcd      ");
        query.append("    ,plantnm      ");
        query.append("    ,deptcd       ");
        query.append("    ,deptnm       ");
        query.append("    ,partcd       ");
        query.append("    ,partnm       ");
        query.append("ORDER BY plantnm, deptnm, partnm       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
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
    public List findEqpList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("    ''                    seqNo        ");
        query.append("    ,''                   isDelCheck  ");
        query.append("    ,plantcd           plantcd      ");
        query.append("    ,plantnm          plantnm      ");
        query.append("    ,deptcd           deptcd       ");
        query.append("    ,deptnm          deptnm       ");
        query.append("    ,partcd           partcd        ");
        query.append("    ,partnm           partnm       ");
        query.append("    ,eqpcd            eqpcd        ");
        query.append("    ,eqpnm           eqpnm        ");
        query.append("    ,AVG(resultqty) rateOfLoadOp      ");
        query.append("    ,AVG(resultqty) AVAILABILITY      ");
        query.append("    ,AVG(resultqty) productivity      ");
        query.append("FROM TXDWHP_POPEQACT      ");
        query.append("WHERE 1=1     ");
        query.append(this.getWhere(daewoongKpiOeeMonthlyListForm,loginUser));
        query.append("GROUP BY      ");
        query.append("    plantcd      ");
        query.append("    ,plantnm      ");
        query.append("    ,deptcd       ");
        query.append("    ,deptnm       ");
        query.append("    ,partcd       ");
        query.append("    ,partnm       ");
        query.append("    ,eqpcd        ");
        query.append("    ,eqpnm        ");
        query.append("ORDER BY plantnm, deptnm, partnm, eqpnm       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    public String getWhere(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm,User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        DaewoongKpiOeeMonthlyCommonDTO daewoongKpiOeeMonthlyCommonDTO = daewoongKpiOeeMonthlyListForm.getDaewoongKpiOeeMonthlyCommonDTO();
        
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