package enhance.dymos.makpi.mabmactlist.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mabmactlist.dto.MaBmActListDTO;

/**
 * 고장조치작업
 * @author  kim21017
 * @version $Id: MaBmActListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBmActListForm"
 */
public class MaBmActListForm extends BaseForm
{    
    //===============================================================
    /** 설비별고장분석 */
    private MaBmActListDTO maBmActListDTO = new MaBmActListDTO();

	public MaBmActListDTO getMaBmActListDTO() {
		return maBmActListDTO;
	}

	public void setMaBmActListDTO(MaBmActListDTO maBmActListDTO) {
		this.maBmActListDTO = maBmActListDTO;
	}

}
