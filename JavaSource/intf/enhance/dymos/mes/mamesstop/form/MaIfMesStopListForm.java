package intf.enhance.dymos.mes.mamesstop.form;

import common.struts.BaseForm;
import intf.enhance.dymos.mes.mamesstop.dto.MaIfMesStopCommonDTO;

/**
 * MES정지시간 Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfMesStopListForm"
 */
public class MaIfMesStopListForm extends BaseForm
{    
    //===============================================================
    private MaIfMesStopCommonDTO maIfMesStopCommonDTO = new MaIfMesStopCommonDTO();;

	public MaIfMesStopCommonDTO getMaIfMesStopCommonDTO() 
	{
		return maIfMesStopCommonDTO;
	}

	public void setMaIfMesStopCommonDTO(MaIfMesStopCommonDTO maIfMesStopCommonDTO) 
	{
		this.maIfMesStopCommonDTO = maIfMesStopCommonDTO;
	}

}
