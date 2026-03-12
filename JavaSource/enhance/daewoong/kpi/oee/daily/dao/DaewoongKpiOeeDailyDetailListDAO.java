package enhance.daewoong.kpi.oee.daily.dao;

import java.util.List;

import common.bean.User;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyDetailListForm;

/**
 * 설비효율(일별) 상세 목록 dao
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface DaewoongKpiOeeDailyDetailListDAO
{
    /**
     * grid find
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param daewoongKpiOeeDailyDetailListForm
     * @param loginUser
     * @return List
     */
    public List findDetailList(DaewoongKpiOeeDailyDetailListForm daewoongKpiOeeDailyDetailListForm, User loginUser);
    
}