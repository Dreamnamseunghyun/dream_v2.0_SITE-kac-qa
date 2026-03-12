package dream.mgr.ptt.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttDetailDTO;

/**
 * 파티션관리- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="mgrPttDetailForm"
 */
public class MgrPttDetailForm extends BaseForm
{
    //========================================================================
    /** System분석 공통 */ 
    private MgrPttCommonDTO mgrPttCommonDTO = new MgrPttCommonDTO();
    //========================================================================
    /** System분석 상세 */
    private MgrPttDetailDTO mgrPttDetailDTO = new MgrPttDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public MgrPttCommonDTO getMgrPttCommonDTO() 
	{
		return mgrPttCommonDTO;
	}

	public void setMgrPttCommonDTO(MgrPttCommonDTO mgrPttCommonDTO) 
	{
		this.mgrPttCommonDTO = mgrPttCommonDTO;
	}

	public MgrPttDetailDTO getMgrPttDetailDTO() 
	{
		return mgrPttDetailDTO;
	}

	public void setMgrPttDetailDTO(MgrPttDetailDTO mgrPttDetailDTO) 
	{
		this.mgrPttDetailDTO = mgrPttDetailDTO;
	}

}
