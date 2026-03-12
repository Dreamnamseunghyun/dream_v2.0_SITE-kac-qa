package enhance.kac.work.rpt.rinseditrpt.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import common.util.CommonUtil;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;
import enhance.kac.work.rpt.rinseditrpt.form.KacRptRinsEditRptForm;
import enhance.kac.work.rpt.rinseditrpt.service.KacRptRinsEditRptService;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacRptRinsEditRptList" name="kacRptRinsEditRptForm"
 *                input="/enhance/kac/work/rpt/rinseditrpt/kacRptRinsEditRptList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacRptRinsEditRptDetail" name="kacRptRinsEditRptForm"
 *                input="/enhance/kac/work/rpt/rinseditrpt/kacRptRinsEditRptDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacRptRinsEditRptList" path="/enhance/kac/work/rpt/rinseditrpt/kacRptRinsEditRptList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacRptRinsEditRptDetail" path="/enhance/kac/work/rpt/rinseditrpt/kacRptRinsEditRptDetail.jsp"
 *                        redirect="false"
 */
public class KacRptRinsEditRptAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 		    = 1001;
    /** 삭제 */
    public static final int LIST_DELETE         = 7001;
    /** 상세조회 */
    public static final int DETAIL_INIT         = 8001;
    /** 저장 */
    public static final int DETAIL_INPUT        = 5001;
    /** 수정 */
    public static final int DETAIL_UPDATE       = 6001;
    /** 중복체크 */
    public static final int VALID_CHECK		    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacRptRinsEditRptForm kacRptRinsEditRptForm = (KacRptRinsEditRptForm) form;
        
        switch (kacRptRinsEditRptForm.getStrutsAction())
        {
            case KacRptRinsEditRptAction.BASE_SET_HEADER:
                setHeader(request, response, kacRptRinsEditRptForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditRptAction.LIST_FIND:
            	findList(request, kacRptRinsEditRptForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditRptAction.BASE_GRID_EXPORT:
            	findList(request, kacRptRinsEditRptForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacRptRinsEditRptAction.LIST_DELETE:
                deleteList(request, response, kacRptRinsEditRptForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case KacRptRinsEditRptAction.DETAIL_INIT:
                findDetail(request, response, kacRptRinsEditRptForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacRptRinsEditRptAction.DETAIL_INPUT:
                insertDetail(request, response, kacRptRinsEditRptForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacRptRinsEditRptAction.DETAIL_UPDATE:
                updateDetail(request, response, kacRptRinsEditRptForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacRptRinsEditRptAction.VALID_CHECK:
                validCheck(request, response, kacRptRinsEditRptForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptForm kacRptRinsEditRptForm) throws IOException
    {
        super.setHeader(request, response, kacRptRinsEditRptForm.getListId(),kacRptRinsEditRptForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacRptRinsEditRptForm kacRptRinsEditRptForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacRptRinsEditRptService kacRptRinsEditRptService = (KacRptRinsEditRptService) getBean("kacRptRinsEditRptService");

    	KacRptRinsEditRptDTO kacRptRinsEditRpDTO = kacRptRinsEditRptForm.getKacRptRinsEditRptDTO();
    	
    	//Paging
        kacRptRinsEditRpDTO.setIsLoadMaxCount("Y".equals(kacRptRinsEditRptForm.getIsLoadMaxCount())?true:false);
        kacRptRinsEditRpDTO.setFirstRow(kacRptRinsEditRptForm.getFirstRow());
        kacRptRinsEditRpDTO.setOrderBy(kacRptRinsEditRptForm.getOrderBy());
        kacRptRinsEditRpDTO.setDirection(kacRptRinsEditRptForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacRptRinsEditRptService.findList(kacRptRinsEditRpDTO, user);

        String totalCount = "";
        
        if(Integer.parseInt(kacRptRinsEditRptForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacRptRinsEditRptService.findTotalCount(kacRptRinsEditRpDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacRptRinsEditRptForm.getListId(),kacRptRinsEditRptForm.getCurrentPageId(), kacRptRinsEditRptForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}

    private void deleteList(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptForm kacRptRinsEditRptForm) throws Exception
    {
        KacRptRinsEditRptService kacRptRinsEditRptService = (KacRptRinsEditRptService) getBean("kacRptRinsEditRptService",request);
        String[] deleteRows = kacRptRinsEditRptForm.getDeleteRows();
        
        User user = getUser(request);
        kacRptRinsEditRptService.deleteList(deleteRows, user);
        
        setAjaxStatus(request);
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptForm kacRptRinsEditRptForm)throws Exception 
    {   
        // Service 객체 생성
        KacRptRinsEditRptService kacRptRinsEditRptService = (KacRptRinsEditRptService)getBean("kacRptRinsEditRptService", request);

        // 조회된 상세 부분
        KacRptRinsEditRptDTO kacRptRinsEditRpDTO = (KacRptRinsEditRptDTO) CommonUtil.makeDetailFromList(kacRptRinsEditRptService.findList(kacRptRinsEditRptForm.getKacRptRinsEditRptDTO(), getUser(request)), kacRptRinsEditRptForm.getKacRptRinsEditRptDTO());

        // 조회된 상세  셋팅한다.
        kacRptRinsEditRptForm.setKacRptRinsEditRptDTO(kacRptRinsEditRpDTO);
    }
    
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptForm kacRptRinsEditRptForm) throws Exception
    {
        KacRptRinsEditRptService kacRptRinsEditRptService = (KacRptRinsEditRptService) getBean("kacRptRinsEditRptService", request);
        KacRptRinsEditRptDTO kacRptRinsEditRpDTO = kacRptRinsEditRptForm.getKacRptRinsEditRptDTO();
        
        kacRptRinsEditRptService.insert(kacRptRinsEditRpDTO, getUser(request));

    	setAjaxStatus(request);
    }
    
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptForm kacRptRinsEditRptForm) throws Exception
    {
        KacRptRinsEditRptService kacRptRinsEditRptService = (KacRptRinsEditRptService) getBean("kacRptRinsEditRptService", request);
        KacRptRinsEditRptDTO kacRptRinsEditRpDTO = kacRptRinsEditRptForm.getKacRptRinsEditRptDTO();
        
        kacRptRinsEditRptService.update(kacRptRinsEditRpDTO, getUser(request));

    	setAjaxStatus(request);
    }
    
    private void validCheck(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptForm kacRptRinsEditRptForm) throws Exception
    {
        KacRptRinsEditRptService kacRptRinsEditRptService = (KacRptRinsEditRptService) getBean("kacRptRinsEditRptService", request);
        
        KacRptRinsEditRptDTO kacRptRinsEditRpDTO = kacRptRinsEditRptForm.getKacRptRinsEditRptDTO();
        
        String isValid = kacRptRinsEditRptService.validCheck(kacRptRinsEditRpDTO, getUser(request));
        
        setAjaxDesc(request, isValid);
    }
}
