package enhance.daewoong.kpi.oee.monthly.dao;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyDetailListForm;

/**
 * 설비효율(월별) 상세 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeMonthlyDetailListDAO
{
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeMonthlyDetailListForm
     * @param loginUser
     * @return List
     */
    public List findDetailList(DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm, User loginUser);
    
}