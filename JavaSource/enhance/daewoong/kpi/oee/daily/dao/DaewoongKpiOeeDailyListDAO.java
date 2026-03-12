package enhance.daewoong.kpi.oee.daily.dao;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyListForm;

/**
 * 설비효율(일별) 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeDailyListDAO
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
    public List findPlantList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser);
    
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
    public List findDeptList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser);
    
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
    public List findPartList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser);
    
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
    public List findEqpList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser);
    
}