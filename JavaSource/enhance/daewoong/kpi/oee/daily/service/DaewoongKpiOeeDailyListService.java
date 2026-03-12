package enhance.daewoong.kpi.oee.daily.service;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyListForm;

/**
 * 설비효율(일별) 목록
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeDailyListService
{     
    /**
     *  grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeDailyListForm
     * @param loginUser
     * @throws Exception
     */
    public List findList(DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm, User loginUser);
    
}
