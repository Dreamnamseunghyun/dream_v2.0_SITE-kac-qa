package enhance.daewoong.kpi.oee.monthly.service;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyDetailListForm;

/**
 * 설비효율(월별) 상세 목록
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeMonthlyDetailListService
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
    public List findDetailList(DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm, User loginUser);
    
}
