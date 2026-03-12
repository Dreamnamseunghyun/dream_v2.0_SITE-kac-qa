package enhance.kac.mgr.excel.download.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import enhance.kac.mgr.excel.download.dto.KacMgrExcelDownloadDTO;
import enhance.kac.mgr.excel.download.form.KacMgrExcelDownloadForm;
import enhance.kac.mgr.excel.download.service.KacMgrExcelDownloadService;

/**
 * 관리과학화자료다운로드  Action
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacMgrExcelDownloadList" name="kacMgrExcelDownloadForm"
 *                input="/enhance/kac/mgr/excel/download/kacMgrExcelDownloadList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacMgrExcelDownloadList" path="/enhance/kac/mgr/excel/download/kacMgrExcelDownloadList.jsp"
 *                        redirect="false"
 */
public class KacMgrExcelDownloadAction extends AuthAction
{
    /** 조회 */
    public static final int DOWNLOAD_LIST 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacMgrExcelDownloadForm kacMgrExcelDownloadForm = (KacMgrExcelDownloadForm) form;
        
        switch (kacMgrExcelDownloadForm.getStrutsAction())
        {
            case KacMgrExcelDownloadAction.DOWNLOAD_LIST:
            	downloadList(request, kacMgrExcelDownloadForm, response);
                returnActionForward = mapping.findForward("/gridExport");
                break;
            case KacMgrExcelDownloadAction.BASE_SET_HEADER:
                setHeader(request, response, kacMgrExcelDownloadForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacMgrExcelDownloadAction.BASE_GRID_EXPORT:
                downloadList(request, kacMgrExcelDownloadForm, response);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacMgrExcelDownloadForm kacMgrExcelDownloadForm) throws IOException
    {
        super.setHeader(request, response, kacMgrExcelDownloadForm.getListId(),kacMgrExcelDownloadForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param request
     * @param kacMgrExcelDownloadForm
     * @param response
     * @throws Exception
     */
    private void downloadList(HttpServletRequest request, KacMgrExcelDownloadForm kacMgrExcelDownloadForm, HttpServletResponse response) throws Exception
    {
    	KacMgrExcelDownloadService kacMgrExcelDownloadService = (KacMgrExcelDownloadService) getBean("kacMgrExcelDownloadService");        

    	KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO = kacMgrExcelDownloadForm.getKacMgrExcelDownloadDTO();

        //Paging
    	kacMgrExcelDownloadForm.setIsLoadMaxCount("N");
        kacMgrExcelDownloadDTO.setIsLoadMaxCount(false);
        kacMgrExcelDownloadDTO.setFirstRow("1");
        kacMgrExcelDownloadDTO.setOrderBy(kacMgrExcelDownloadForm.getOrderBy());
        kacMgrExcelDownloadDTO.setDirection(kacMgrExcelDownloadForm.getDirection());

        User user = getUser(request);

        List resultList = null;
        String totalCount = "";
        String gridId = "";
    
        switch(kacMgrExcelDownloadDTO.getFilterDownloadTypeId()) 
        {
            case "BDEQ" : //시설리스트
                gridId = "bdeq_gridbox";
                resultList = kacMgrExcelDownloadService.findBdeqList(kacMgrExcelDownloadDTO, user);
                if(Integer.parseInt(kacMgrExcelDownloadForm.getIsTotalCount()) == 0)
                    totalCount = kacMgrExcelDownloadService.findBdeqTotalCount(kacMgrExcelDownloadDTO,user);
                break;
            case "PMIM" : //성능확인점검
                gridId = "pmim_gridbox";
                resultList = kacMgrExcelDownloadService.findPmimList(kacMgrExcelDownloadDTO, user);
                if(Integer.parseInt(kacMgrExcelDownloadForm.getIsTotalCount()) == 0)
                    totalCount = kacMgrExcelDownloadService.findPmimTotalCount(kacMgrExcelDownloadDTO,user);
                break;
            case "PMIR" : //성능확인점검계획및결과_Header
                gridId = "pmir_gridbox";
                resultList = kacMgrExcelDownloadService.findPmirList(kacMgrExcelDownloadDTO, user);
                if(Integer.parseInt(kacMgrExcelDownloadForm.getIsTotalCount()) == 0)
                    totalCount = kacMgrExcelDownloadService.findPmirTotalCount(kacMgrExcelDownloadDTO,user);
                break;
            case "PMIL" : //성능확인점검계획및결과_List
                gridId = "pmil_gridbox";
                resultList = kacMgrExcelDownloadService.findPmilList(kacMgrExcelDownloadDTO, user);
                if(Integer.parseInt(kacMgrExcelDownloadForm.getIsTotalCount()) == 0)
                    totalCount = kacMgrExcelDownloadService.findPmilTotalCount(kacMgrExcelDownloadDTO,user);
                break;
            case "PMIO" : //성능확인점검 결과
                gridId = "pmio_gridbox";
                resultList = kacMgrExcelDownloadService.findPmioList(kacMgrExcelDownloadDTO, user);
                if(Integer.parseInt(kacMgrExcelDownloadForm.getIsTotalCount()) == 0)
                    totalCount = kacMgrExcelDownloadService.findPmioTotalCount(kacMgrExcelDownloadDTO,user);
                break;
            default : 
                gridId = "bdeq_gridbox";
                resultList = kacMgrExcelDownloadService.findBdeqList(kacMgrExcelDownloadDTO, user);
                if(Integer.parseInt(kacMgrExcelDownloadForm.getIsTotalCount()) == 0)
                    totalCount = kacMgrExcelDownloadService.findBdeqTotalCount(kacMgrExcelDownloadDTO,user);
                break;
        }
        
        super.makeGridExport(resultList, request, response,gridId,kacMgrExcelDownloadForm.getCurrentPageId(), kacMgrExcelDownloadForm.getFileName());
	}
}
