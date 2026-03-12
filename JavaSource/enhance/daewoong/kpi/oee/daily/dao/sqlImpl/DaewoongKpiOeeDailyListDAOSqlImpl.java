package enhance.daewoong.kpi.oee.daily.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;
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
public class DaewoongKpiOeeDailyListDAOSqlImpl extends BaseJdbcDaoSupportSql implements DaewoongKpiOeeDailyListDAO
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
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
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
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findDeptList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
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
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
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
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findPartList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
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
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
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
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @return List
     */
    public List findEqpList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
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
        query.append(this.getWhere(daewoongKpiOeeDailyListForm,loginUser));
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

    public String getWhere(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm,User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        DaewoongKpiOeeDailyCommonDTO daewoongKpiOeeDailyCommonDTO = daewoongKpiOeeDailyListForm.getDaewoongKpiOeeDailyCommonDTO();
        
        String fromDate = CommonUtil.dateToData(daewoongKpiOeeDailyCommonDTO.getFilterStartDate());
        String toDate   = CommonUtil.dateToData(daewoongKpiOeeDailyCommonDTO.getFilterEndDate());
        
        if (fromDate != null && !"".equals(fromDate) && !"null".equals(fromDate))
        {
            query.append("AND workentm >= TO_DATE('"+fromDate+" 00:00:00','YYYYMMDD HH24:MI:SS')     ");
        }
        
        if (toDate != null && !"".equals(toDate) && !"null".equals(toDate))
        {
            query.append("AND workentm <= TO_DATE('"+toDate+" 23:59:59','YYYYMMDD HH24:MI:SS')        ");
        }        
        return query.toString();
    }
    
}