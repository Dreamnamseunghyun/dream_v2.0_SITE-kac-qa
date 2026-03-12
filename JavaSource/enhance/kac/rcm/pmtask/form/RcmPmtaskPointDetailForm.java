package enhance.kac.rcm.pmtask.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointDetailDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * 표준항목 리스트- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="rcmPmtaskPointDetailForm"
 */
public class RcmPmtaskPointDetailForm extends BaseForm
{
    //========================================================================
    /** 표준항목 공통 */ 
    private RcmPmtaskPointCommonDTO rcmPmtaskPointCommonDTO = new RcmPmtaskPointCommonDTO();
    //========================================================================
    /** 표준항목리슽 목록 */
    private RcmPmtaskPointListDTO rcmPmtaskPointListDTO = new RcmPmtaskPointListDTO();
    /** 표준항목리슽 상세 */
    private RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO = new RcmPmtaskPointDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    

	public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }

    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
	public RcmPmtaskPointCommonDTO getRcmPmtaskPointCommonDTO() 
	{
		return rcmPmtaskPointCommonDTO;
	}

	public void setRcmPmtaskPointCommonDTO(RcmPmtaskPointCommonDTO rcmPmtaskPointCommonDTO) 
	{
		this.rcmPmtaskPointCommonDTO = rcmPmtaskPointCommonDTO;
	}

	public RcmPmtaskPointDetailDTO getRcmPmtaskPointDetailDTO() 
	{
		return rcmPmtaskPointDetailDTO;
	}

	public void setRcmPmtaskPointDetailDTO(RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO) 
	{
		this.rcmPmtaskPointDetailDTO = rcmPmtaskPointDetailDTO;
	}

	public RcmPmtaskPointListDTO getRcmPmtaskPointListDTO() {
		return rcmPmtaskPointListDTO;
	}

	public void setRcmPmtaskPointListDTO(RcmPmtaskPointListDTO rcmPmtaskPointListDTO) {
		this.rcmPmtaskPointListDTO = rcmPmtaskPointListDTO;
	}

}
