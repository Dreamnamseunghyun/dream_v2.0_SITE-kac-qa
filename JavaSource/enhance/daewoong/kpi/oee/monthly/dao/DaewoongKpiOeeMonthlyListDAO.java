package enhance.daewoong.kpi.oee.monthly.dao;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyListForm;

/**
 * 설비효율(월별) 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeMonthlyListDAO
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
    public List findPlantList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser);
    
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
    public List findDeptList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser);
    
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
    public List findPartList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser);
    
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
    public List findEqpList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser);
    
}