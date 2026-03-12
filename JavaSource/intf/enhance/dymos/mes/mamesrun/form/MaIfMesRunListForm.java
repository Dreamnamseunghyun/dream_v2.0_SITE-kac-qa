package intf.enhance.dymos.mes.mamesrun.form;

import common.struts.BaseForm;
import intf.enhance.dymos.mes.mamesrun.dto.MaIfMesRunCommonDTO;

/**
 * MES가동시간 Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfMesRunListForm"
 */
public class MaIfMesRunListForm extends BaseForm
{    
    //===============================================================
    private MaIfMesRunCommonDTO maIfMesRunCommonDTO = new MaIfMesRunCommonDTO();;

	public MaIfMesRunCommonDTO getMaIfMesRunCommonDTO() 
	{
		return maIfMesRunCommonDTO;
	}

	public void setMaIfMesRunCommonDTO(MaIfMesRunCommonDTO maIfMesRunCommonDTO) 
	{
		this.maIfMesRunCommonDTO = maIfMesRunCommonDTO;
	}

}
