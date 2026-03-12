package enhance.daewoong.kpi.oee.daily.form;

import common.struts.BaseForm;
import enhance.daewoong.kpi.oee.daily.dto.DaewoongKpiOeeDailyCommonDTO;
import enhance.daewoong.kpi.oee.daily.dto.DaewoongKpiOeeDailyDetailListDTO;

/**
 * 설비효율(일별) 상세
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="daewoongKpiOeeDailyDetailListForm"
 */
public class DaewoongKpiOeeDailyDetailListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private DaewoongKpiOeeDailyCommonDTO daewoongKpiOeeDailyCommonDTO = new DaewoongKpiOeeDailyCommonDTO();
    
    private DaewoongKpiOeeDailyDetailListDTO daewoongKpiOeeDailyDetailListDTO = new DaewoongKpiOeeDailyDetailListDTO();
    
    public DaewoongKpiOeeDailyCommonDTO getDaewoongKpiOeeDailyCommonDTO()
    {
        return daewoongKpiOeeDailyCommonDTO;
    }

    public void setDaewoongKpiOeeDailyCommonDTO(
            DaewoongKpiOeeDailyCommonDTO daewoongKpiOeeDailyCommonDTO)
    {
        this.daewoongKpiOeeDailyCommonDTO = daewoongKpiOeeDailyCommonDTO;
    }
    
    public DaewoongKpiOeeDailyDetailListDTO getDaewoongKpiOeeDailyDetailListDTO()
    {
        return daewoongKpiOeeDailyDetailListDTO;
    }

    public void setDaewoongKpiOeeDailyDetailListDTO(
            DaewoongKpiOeeDailyDetailListDTO daewoongKpiOeeDailyDetailListDTO)
    {
        this.daewoongKpiOeeDailyDetailListDTO = daewoongKpiOeeDailyDetailListDTO;
    }
	
}
