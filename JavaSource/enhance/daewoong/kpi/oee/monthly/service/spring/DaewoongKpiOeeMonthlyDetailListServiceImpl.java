package enhance.daewoong.kpi.oee.monthly.service.spring;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.monthly.dao.DaewoongKpiOeeMonthlyDetailListDAO;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyDetailListForm;
import enhance.daewoong.kpi.oee.monthly.service.DaewoongKpiOeeMonthlyDetailListService;

/**
 * 설비효율(월별) 상세 목록
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="daewoongKpiOeeMonthlyDetailListServiceTarget"
 * @spring.txbn id="daewoongKpiOeeMonthlyDetailListService"
 * @spring.property name="daewoongKpiOeeMonthlyDetailListDAO" ref="daewoongKpiOeeMonthlyDetailListDAO"
 */
public class DaewoongKpiOeeMonthlyDetailListServiceImpl implements DaewoongKpiOeeMonthlyDetailListService
{
    private DaewoongKpiOeeMonthlyDetailListDAO daewoongKpiOeeMonthlyDetailListDAO = null;
    
    public DaewoongKpiOeeMonthlyDetailListDAO getDaewoongKpiOeeMonthlyDetailListDAO()
    {
        return daewoongKpiOeeMonthlyDetailListDAO;
    }
    
    public void setDaewoongKpiOeeMonthlyDetailListDAO(
            DaewoongKpiOeeMonthlyDetailListDAO daewoongKpiOeeMonthlyDetailListDAO)
    {
        this.daewoongKpiOeeMonthlyDetailListDAO = daewoongKpiOeeMonthlyDetailListDAO;
    }
    
    public List findDetailList(DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm, User loginUser)
    {
        return daewoongKpiOeeMonthlyDetailListDAO.findDetailList(daewoongKpiOeeMonthlyDetailListForm, loginUser);
        
    }
	
}

