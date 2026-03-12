package enhance.daewoong.kpi.oee.monthly.form;

import common.struts.BaseForm;
import enhance.daewoong.kpi.oee.monthly.dto.DaewoongKpiOeeMonthlyCommonDTO;
import enhance.daewoong.kpi.oee.monthly.dto.DaewoongKpiOeeMonthlyDetailListDTO;

/**
 * 설비효율(월별) 상세
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="daewoongKpiOeeMonthlyDetailListForm"
 */
public class DaewoongKpiOeeMonthlyDetailListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private DaewoongKpiOeeMonthlyCommonDTO daewoongKpiOeeMonthlyCommonDTO = new DaewoongKpiOeeMonthlyCommonDTO();
    
    private DaewoongKpiOeeMonthlyDetailListDTO daewoongKpiOeeMonthlyDetailListDTO = new DaewoongKpiOeeMonthlyDetailListDTO();
    
    public DaewoongKpiOeeMonthlyCommonDTO getDaewoongKpiOeeMonthlyCommonDTO()
    {
        return daewoongKpiOeeMonthlyCommonDTO;
    }

    public void setDaewoongKpiOeeMonthlyCommonDTO(
            DaewoongKpiOeeMonthlyCommonDTO daewoongKpiOeeMonthlyCommonDTO)
    {
        this.daewoongKpiOeeMonthlyCommonDTO = daewoongKpiOeeMonthlyCommonDTO;
    }
    
    public DaewoongKpiOeeMonthlyDetailListDTO getDaewoongKpiOeeMonthlyDetailListDTO()
    {
        return daewoongKpiOeeMonthlyDetailListDTO;
    }

    public void setDaewoongKpiOeeMonthlyDetailListDTO(
            DaewoongKpiOeeMonthlyDetailListDTO daewoongKpiOeeMonthlyDetailListDTO)
    {
        this.daewoongKpiOeeMonthlyDetailListDTO = daewoongKpiOeeMonthlyDetailListDTO;
    }
	
}
