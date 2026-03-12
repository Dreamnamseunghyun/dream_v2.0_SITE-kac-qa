package enhance.daewoong.kpi.oee.daily.service.spring;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.daily.dao.DaewoongKpiOeeDailyListDAO;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyListForm;
import enhance.daewoong.kpi.oee.daily.service.DaewoongKpiOeeDailyListService;

/**
 * 설비효율(일별) 목록
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="daewoongKpiOeeDailyListServiceTarget"
 * @spring.txbn id="daewoongKpiOeeDailyListService"
 * @spring.property name="daewoongKpiOeeDailyListDAO" ref="daewoongKpiOeeDailyListDAO"
 */
public class DaewoongKpiOeeDailyListServiceImpl implements DaewoongKpiOeeDailyListService
{
    private DaewoongKpiOeeDailyListDAO daewoongKpiOeeDailyListDAO = null;
    
	public DaewoongKpiOeeDailyListDAO getDaewoongKpiOeeDailyListDAO()
    {
        return daewoongKpiOeeDailyListDAO;
    }
	
    public void setDaewoongKpiOeeDailyListDAO(
            DaewoongKpiOeeDailyListDAO daewoongKpiOeeDailyListDAO)
    {
        this.daewoongKpiOeeDailyListDAO = daewoongKpiOeeDailyListDAO;
    }
    
    public List findList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser)
    {
        List result = null;
        
        switch (daewoongKpiOeeDailyListForm.getDaewoongKpiOeeDailyCommonDTO().getFilterSeparation()) {
            case "L1":
                result = daewoongKpiOeeDailyListDAO.findPlantList(daewoongKpiOeeDailyListForm, loginUser);
                break;
            case "L2":
                result = daewoongKpiOeeDailyListDAO.findDeptList(daewoongKpiOeeDailyListForm, loginUser);
                break;
            case "L3":
                result = daewoongKpiOeeDailyListDAO.findPartList(daewoongKpiOeeDailyListForm, loginUser);
                break;
            case "L4":
                result = daewoongKpiOeeDailyListDAO.findEqpList(daewoongKpiOeeDailyListForm, loginUser);
                break;
            default:
                result = daewoongKpiOeeDailyListDAO.findPlantList(daewoongKpiOeeDailyListForm, loginUser);
                break;
        }
        
        return result;      
        
    }
	
}

