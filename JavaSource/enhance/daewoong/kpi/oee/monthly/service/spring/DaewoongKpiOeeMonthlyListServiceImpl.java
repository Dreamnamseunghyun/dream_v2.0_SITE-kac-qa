package enhance.daewoong.kpi.oee.monthly.service.spring;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.monthly.dao.DaewoongKpiOeeMonthlyListDAO;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyListForm;
import enhance.daewoong.kpi.oee.monthly.service.DaewoongKpiOeeMonthlyListService;

/**
 * 설비효율(월별) 목록
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="daewoongKpiOeeMonthlyListServiceTarget"
 * @spring.txbn id="daewoongKpiOeeMonthlyListService"
 * @spring.property name="daewoongKpiOeeMonthlyListDAO" ref="daewoongKpiOeeMonthlyListDAO"
 */
public class DaewoongKpiOeeMonthlyListServiceImpl implements DaewoongKpiOeeMonthlyListService
{
    private DaewoongKpiOeeMonthlyListDAO daewoongKpiOeeMonthlyListDAO = null;
    
	public DaewoongKpiOeeMonthlyListDAO getDaewoongKpiOeeMonthlyListDAO()
    {
        return daewoongKpiOeeMonthlyListDAO;
    }
	
    public void setDaewoongKpiOeeMonthlyListDAO(
            DaewoongKpiOeeMonthlyListDAO daewoongKpiOeeMonthlyListDAO)
    {
        this.daewoongKpiOeeMonthlyListDAO = daewoongKpiOeeMonthlyListDAO;
    }
    
    public List findList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser)
    {
        List result = null;
        
        switch (daewoongKpiOeeMonthlyListForm.getDaewoongKpiOeeMonthlyCommonDTO().getFilterSeparation()) {
            case "L1":
                result = daewoongKpiOeeMonthlyListDAO.findPlantList(daewoongKpiOeeMonthlyListForm, loginUser);
                break;
            case "L2":
                result = daewoongKpiOeeMonthlyListDAO.findDeptList(daewoongKpiOeeMonthlyListForm, loginUser);
                break;
            case "L3":
                result = daewoongKpiOeeMonthlyListDAO.findPartList(daewoongKpiOeeMonthlyListForm, loginUser);
                break;
            case "L4":
                result = daewoongKpiOeeMonthlyListDAO.findEqpList(daewoongKpiOeeMonthlyListForm, loginUser);
                break;
            default:
                result = daewoongKpiOeeMonthlyListDAO.findPlantList(daewoongKpiOeeMonthlyListForm, loginUser);
                break;
        }
        
        return result;      
        
    }
	
}

