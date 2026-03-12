package enhance.kac.work.rpt.rinseditrptsub.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.form.KacRptRinsEditListForm;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.service.KacRptRinsEditListService;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;
import enhance.kac.work.rpt.rinseditrptsub.form.KacRptRinsEditRptSubForm;
import enhance.kac.work.rpt.rinseditrptsub.service.KacRptRinsEditRptSubService;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacRptRinsEditRptSubList" name="kacRptRinsEditRptSubForm"
 *                input="/enhance/kac/work/rpt/rinseditrptsub/kacRptRinsEditRptSubList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacRptRinsEditRptSubList" path="/enhance/kac/work/rpt/rinseditrptsub/kacRptRinsEditRptSubList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacRptRinsEditRptSubDetail" path="/enhance/kac/work/rpt/rinseditrptsub/kacRptRinsEditRptSubDetail.jsp"
 *                        redirect="false"
 */
public class KacRptRinsEditRptSubAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 		    = 1001;
    /** 삭제 */
    public static final int LIST_DELETE         = 7001;
    /** 상세조회 */
    public static final int DETAIL_INIT         = 8001;
    /** 중복체크 */
    public static final int VALID_CHECK		    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacRptRinsEditRptSubForm kacRptRinsEditRptSubForm = (KacRptRinsEditRptSubForm) form;
        
        switch (kacRptRinsEditRptSubForm.getStrutsAction())
        {
            case KacRptRinsEditRptSubAction.BASE_SET_HEADER:
                setHeader(request, response, kacRptRinsEditRptSubForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditRptSubAction.LIST_FIND:
            	findList(request, kacRptRinsEditRptSubForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditRptSubAction.BASE_GRID_EXPORT:
            	findList(request, kacRptRinsEditRptSubForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacRptRinsEditRptSubAction.LIST_DELETE:
                deleteList(request, response, kacRptRinsEditRptSubForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case KacRptRinsEditRptSubAction.DETAIL_INIT:
                findDetail(request, response, kacRptRinsEditRptSubForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacRptRinsEditRptSubAction.VALID_CHECK:
                validCheck(request, response, kacRptRinsEditRptSubForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubForm kacRptRinsEditRptSubForm) throws IOException
    {
        super.setHeader(request, response, kacRptRinsEditRptSubForm.getListId(),kacRptRinsEditRptSubForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacRptRinsEditRptSubForm kacRptRinsEditRptSubForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacRptRinsEditRptSubService kacRptRinsEditRptSubService = (KacRptRinsEditRptSubService) getBean("kacRptRinsEditRptSubService");        

    	KacRptRinsEditRptSubDTO kacRptRinsEditRpDTO = kacRptRinsEditRptSubForm.getKacRptRinsEditRptSubDTO();
    	
    	//Paging
        kacRptRinsEditRpDTO.setIsLoadMaxCount("Y".equals(kacRptRinsEditRptSubForm.getIsLoadMaxCount())?true:false);
        kacRptRinsEditRpDTO.setFirstRow(kacRptRinsEditRptSubForm.getFirstRow());
        kacRptRinsEditRpDTO.setOrderBy(kacRptRinsEditRptSubForm.getOrderBy());
        kacRptRinsEditRpDTO.setDirection(kacRptRinsEditRptSubForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacRptRinsEditRptSubService.findList(kacRptRinsEditRpDTO, user);

        String totalCount = "";
        
        if(Integer.parseInt(kacRptRinsEditRptSubForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacRptRinsEditRptSubService.findTotalCount(kacRptRinsEditRpDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacRptRinsEditRptSubForm.getListId(),kacRptRinsEditRptSubForm.getCurrentPageId(), kacRptRinsEditRptSubForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}

    private void deleteList(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubForm kacRptRinsEditRptSubForm) throws Exception
    {
        KacRptRinsEditRptSubService kacRptRinsEditRptSubService = (KacRptRinsEditRptSubService) getBean("kacRptRinsEditRptSubService",request);
        String[] deleteRows = kacRptRinsEditRptSubForm.getDeleteRows();
        KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO = kacRptRinsEditRptSubForm.getKacRptRinsEditRptSubDTO();
        
        User user = getUser(request);
        kacRptRinsEditRptSubService.deleteList(deleteRows,kacRptRinsEditRptSubDTO, user);
        
        setAjaxStatus(request);
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubForm kacRptRinsEditRptSubForm)throws Exception 
    {   
        // Service 객체 생성
        KacRptRinsEditRptSubService kacRptRinsEditRptSubService = (KacRptRinsEditRptSubService)getBean("kacRptRinsEditRptSubService", request);

        KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService)getBean("kacRptRinsEditListService");
        
        RptRinsEditDTO rptRinsEditDTO = kacRptRinsEditRptSubForm.getRptRinsEditDTO(); 

        User user = getUser(request);
        RptRinsEditDTO findDetailDTO = kacRptRinsEditListService.findDetail(rptRinsEditDTO, user);
        
        KacRptRinsEditListForm kacRptRinsEditListForm = new KacRptRinsEditListForm();
        kacRptRinsEditListForm.setRptRinsEditDTO(findDetailDTO);
//        kacRptRinsEditRptSubForm.setRptRinsEditDTO(findDetailDTO);
        // 조회된 상세  셋팅한다.
//        kacRptRinsEditRptSubForm.setKacRptRinsEditRptSubDTO(kacRptRinsEditRpDTO);
    }
    
    private void validCheck(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubForm kacRptRinsEditRptSubForm) throws Exception
    {
        KacRptRinsEditRptSubService kacRptRinsEditRptSubService = (KacRptRinsEditRptSubService) getBean("kacRptRinsEditRptSubService", request);
        
        KacRptRinsEditRptSubDTO kacRptRinsEditRpDTO = kacRptRinsEditRptSubForm.getKacRptRinsEditRptSubDTO();
        
        String isValid = kacRptRinsEditRptSubService.validCheck(kacRptRinsEditRpDTO, getUser(request));
        
        setAjaxDesc(request, isValid);
    }
}
