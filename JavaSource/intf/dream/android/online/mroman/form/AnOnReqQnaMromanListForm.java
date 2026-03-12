package intf.dream.android.online.mroman.form;

import common.struts.BaseForm;
import intf.dream.android.online.mroman.dto.AnOnReqQnaMromanCommonDTO;

/**
 * form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="anOnReqQnaMromanListForm"
 */
public class AnOnReqQnaMromanListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AnOnReqQnaMromanCommonDTO anOnReqQnaMromanCommonDTO = new AnOnReqQnaMromanCommonDTO();

	public AnOnReqQnaMromanCommonDTO getAnOnReqQnaMromanCommonDTO() {
		return anOnReqQnaMromanCommonDTO;
	}

	public void setAnOnReqQnaMromanCommonDTO(AnOnReqQnaMromanCommonDTO anOnReqQnaMromanCommonDTO) {
		this.anOnReqQnaMromanCommonDTO = anOnReqQnaMromanCommonDTO;
	}
    
}
