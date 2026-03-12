package enhance.daewoong.kpi.oee.daily.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;
import enhance.daewoong.kpi.oee.daily.dao.DaewoongKpiOeeDailyDetailListDAO;
import enhance.daewoong.kpi.oee.daily.dto.DaewoongKpiOeeDailyCommonDTO;
import enhance.daewoong.kpi.oee.daily.dto.DaewoongKpiOeeDailyDetailListDTO;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyDetailListForm;

/**
 * 설비효율(일별) 상세 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="daewoongKpiOeeDailyDetailListDAOTarget"
 * @spring.txbn id="daewoongKpiOeeDailyDetailListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DaewoongKpiOeeDailyDetailListDAOSqlImpl extends BaseJdbcDaoSupportSql implements DaewoongKpiOeeDailyDetailListDAO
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
    public List findDetailList(DaewoongKpiOeeDailyDetailListForm daewoongKpiOeeDailyDetailListForm, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("    a.day                     day                ");
        query.append("    ,AVG(a.resultqty)     rateOfLoadOp            ");
        query.append("    ,AVG(a.resultqty)     AVAILABILITY            ");
        query.append("    ,AVG(a.resultqty)     productivity        ");
        query.append("FROM      ");
        query.append("    (     ");
        query.append("    SELECT        ");
        query.append("        TO_CHAR(workentm,'YYYY-MM-DD')      day     ");
        query.append("        ,resultqty                                      resultqty     ");
        query.append("    FROM TXDWHP_POPEQACT      ");
        query.append("    WHERE 1=1     ");
        query.append(this.getWhere(daewoongKpiOeeDailyDetailListForm,loginUser));
        query.append("    ) a       ");
        query.append("GROUP BY a.day       ");
        query.append("ORDER BY a.day       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String getWhere(DaewoongKpiOeeDailyDetailListForm daewoongKpiOeeDailyDetailListForm,User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        DaewoongKpiOeeDailyCommonDTO daewoongKpiOeeDailyCommonDTO = daewoongKpiOeeDailyDetailListForm.getDaewoongKpiOeeDailyCommonDTO();
        DaewoongKpiOeeDailyDetailListDTO daewoongKpiOeeDailyDetailListDTO = daewoongKpiOeeDailyDetailListForm.getDaewoongKpiOeeDailyDetailListDTO();
        
        query.getAndQuery("plantcd", daewoongKpiOeeDailyDetailListDTO.getPlantcd());
        query.getAndQuery("deptcd", daewoongKpiOeeDailyDetailListDTO.getDeptcd());
        query.getAndQuery("partcd", daewoongKpiOeeDailyDetailListDTO.getPartcd());
        query.getAndQuery("eqpcd", daewoongKpiOeeDailyDetailListDTO.getEqpcd());
        
        query.append("AND workentm IS NOT NULL      ");
        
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