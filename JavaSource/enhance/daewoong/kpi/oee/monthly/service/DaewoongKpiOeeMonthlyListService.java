package enhance.daewoong.kpi.oee.monthly.service;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyListForm;

/**
 * 설비효율(월별) 목록
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeMonthlyListService
{     
    /**
     *  grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeMonthlyListForm
     * @param loginUser
     * @throws Exception
     */
    public List findList(DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm, User loginUser);
    
}
