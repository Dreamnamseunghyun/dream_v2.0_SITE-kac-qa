package enhance.daewoong.kpi.oee.daily.service.spring;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.daily.dao.DaewoongKpiOeeDailyDetailListDAO;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyDetailListForm;
import enhance.daewoong.kpi.oee.daily.service.DaewoongKpiOeeDailyDetailListService;

/**
 * 설비효율(일별) 상세 목록
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="daewoongKpiOeeDailyDetailListServiceTarget"
 * @spring.txbn id="daewoongKpiOeeDailyDetailListService"
 * @spring.property name="daewoongKpiOeeDailyDetailListDAO" ref="daewoongKpiOeeDailyDetailListDAO"
 */
public class DaewoongKpiOeeDailyDetailListServiceImpl implements DaewoongKpiOeeDailyDetailListService
{
    private DaewoongKpiOeeDailyDetailListDAO daewoongKpiOeeDailyDetailListDAO = null;
    
    public DaewoongKpiOeeDailyDetailListDAO getDaewoongKpiOeeDailyDetailListDAO()
    {
        return daewoongKpiOeeDailyDetailListDAO;
    }
    
    public void setDaewoongKpiOeeDailyDetailListDAO(
            DaewoongKpiOeeDailyDetailListDAO daewoongKpiOeeDailyDetailListDAO)
    {
        this.daewoongKpiOeeDailyDetailListDAO = daewoongKpiOeeDailyDetailListDAO;
    }
    
    public List findDetailList(DaewoongKpiOeeDailyDetailListForm daewoongKpiOeeDailyDetailListForm, User loginUser)
    {
        return daewoongKpiOeeDailyDetailListDAO.findDetailList(daewoongKpiOeeDailyDetailListForm, loginUser);
        
    }
	
}

