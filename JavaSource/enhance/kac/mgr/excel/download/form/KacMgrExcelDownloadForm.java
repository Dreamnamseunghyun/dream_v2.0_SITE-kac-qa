package enhance.kac.mgr.excel.download.form;

import common.struts.BaseForm;
import enhance.kac.mgr.excel.download.dto.KacMgrExcelDownloadDTO;

/**
 * 관리과학화자료다운로드
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacMgrExcelDownloadForm"
 */
public class KacMgrExcelDownloadForm extends BaseForm
{    
    //===============================================================
	/** 관리과학화자료다운로드 */
    private KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO = new KacMgrExcelDownloadDTO();

    public KacMgrExcelDownloadDTO getKacMgrExcelDownloadDTO()
    {
        return kacMgrExcelDownloadDTO;
    }

    public void setKacMgrExcelDownloadDTO(
            KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO)
    {
        this.kacMgrExcelDownloadDTO = kacMgrExcelDownloadDTO;
    }
}
