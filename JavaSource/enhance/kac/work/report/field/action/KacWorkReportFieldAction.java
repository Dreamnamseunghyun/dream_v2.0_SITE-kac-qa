package enhance.kac.work.report.field.action;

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
import enhance.kac.work.report.field.dto.KacWorkReportFieldDTO;
import enhance.kac.work.report.field.form.KacWorkReportFieldForm;
import enhance.kac.work.report.field.service.KacWorkReportFieldService;

/**
 * 근무보고(현장)  Action
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacWorkReportFieldList" name="kacWorkReportFieldForm"
 *                input="/enhance/kac/work/report/field/kacWorkReportFieldList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacWorkReportFieldDetail" name="kacWorkReportFieldForm"
 *                input="/enhance/kac/work/report/field/kacWorkReportFieldDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacWorkReportFieldList" path="/enhance/kac/work/report/field/kacWorkReportFieldList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacWorkReportFieldDetail" path="/enhance/kac/work/report/field/kacWorkReportFieldDetail.jsp"
 *                        redirect="false"
 */
public class KacWorkReportFieldAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 		    = 1001;
    /** 중복체크 */
    public static final int VALID_CHECK         = 1002;
    /** 삭제 */
    public static final int LIST_DELETE         = 7001;
    /** 상세조회 */
    public static final int DETAIL_INIT         = 8001;
    /** 저장 */
    public static final int DETAIL_INPUT        = 5001;
    /** 수정 */
    public static final int DETAIL_UPDATE       = 6001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacWorkReportFieldForm kacWorkReportFieldForm = (KacWorkReportFieldForm) form;
        
        switch (kacWorkReportFieldForm.getStrutsAction())
        {
            case KacWorkReportFieldAction.BASE_SET_HEADER:
                setHeader(request, response, kacWorkReportFieldForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacWorkReportFieldAction.LIST_FIND:
            	findList(request, kacWorkReportFieldForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacWorkReportFieldAction.BASE_GRID_EXPORT:
            	findList(request, kacWorkReportFieldForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacWorkReportFieldAction.LIST_DELETE:
                deleteList(request, kacWorkReportFieldForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case KacWorkReportFieldAction.DETAIL_INIT:
                findDetail(request, response, kacWorkReportFieldForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacWorkReportFieldAction.DETAIL_INPUT:
                insertDetail(request, response, kacWorkReportFieldForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacWorkReportFieldAction.DETAIL_UPDATE:
                updateDetail(request, response, kacWorkReportFieldForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacWorkReportFieldAction.VALID_CHECK:
                validCheck(request, response, kacWorkReportFieldForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacWorkReportFieldForm kacWorkReportFieldForm) throws IOException
    {
        super.setHeader(request, response, kacWorkReportFieldForm.getListId(),kacWorkReportFieldForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param request
     * @param kacWorkReportFieldForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, KacWorkReportFieldForm kacWorkReportFieldForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacWorkReportFieldService kacWorkReportFieldService = (KacWorkReportFieldService) getBean("kacWorkReportFieldService");        

    	KacWorkReportFieldDTO kacWorkReportFieldDTO = kacWorkReportFieldForm.getKacWorkReportFieldDTO();
    	
    	//Paging
        kacWorkReportFieldDTO.setIsLoadMaxCount("Y".equals(kacWorkReportFieldForm.getIsLoadMaxCount())?true:false);
        kacWorkReportFieldDTO.setFirstRow(kacWorkReportFieldForm.getFirstRow());
        kacWorkReportFieldDTO.setOrderBy(kacWorkReportFieldForm.getOrderBy());
        kacWorkReportFieldDTO.setDirection(kacWorkReportFieldForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacWorkReportFieldService.findList(kacWorkReportFieldDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(kacWorkReportFieldForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacWorkReportFieldService.findTotalCount(kacWorkReportFieldDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacWorkReportFieldForm.getListId(),kacWorkReportFieldForm.getCurrentPageId(), kacWorkReportFieldForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}

    /**
     * DELETE LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param kacWorkReportFieldForm
     */
    private void deleteList(HttpServletRequest request, KacWorkReportFieldForm kacWorkReportFieldForm) throws Exception
    {
        KacWorkReportFieldService kacWorkReportFieldService = (KacWorkReportFieldService) getBean("kacWorkReportFieldService",request);
        String[] deleteRows = kacWorkReportFieldForm.getDeleteRows();
        
        User user = getUser(request);
        kacWorkReportFieldService.deleteList(deleteRows, user);
        
        setAjaxStatus(request);
    }
    
    /**
     * 상세 조회
     * @author  js.lee
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param kacWorkReportFieldForm
     * @throws Exception
     */
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacWorkReportFieldForm kacWorkReportFieldForm)throws Exception 
    {   
        // Service 객체 생성
        KacWorkReportFieldService kacWorkReportFieldService = (KacWorkReportFieldService)getBean("kacWorkReportFieldService", request);

        // 조회된 상세 부분
        KacWorkReportFieldDTO kacWorkReportFieldDTO = (KacWorkReportFieldDTO) CommonUtil.makeDetailFromList(kacWorkReportFieldService.findList(kacWorkReportFieldForm.getKacWorkReportFieldDTO(), getUser(request)), kacWorkReportFieldForm.getKacWorkReportFieldDTO());

        // 조회된 상세  셋팅한다.
        kacWorkReportFieldForm.setKacWorkReportFieldDTO(kacWorkReportFieldDTO);
    }
    
    /**
     * 생성
     * @author  js.lee
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param kacWorkReportFieldForm
     * @throws Exception
     */
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, KacWorkReportFieldForm kacWorkReportFieldForm) throws Exception
    {
        KacWorkReportFieldService kacWorkReportFieldService = (KacWorkReportFieldService) getBean("kacWorkReportFieldService", request);
        KacWorkReportFieldDTO kacWorkReportFieldDTO = kacWorkReportFieldForm.getKacWorkReportFieldDTO();
        
        kacWorkReportFieldService.insertDetail(kacWorkReportFieldDTO, getUser(request));

        setAjaxStatus(request);
    }
    
    /**
     * 수정
     * @author  js.lee
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param kacWorkReportFieldForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, KacWorkReportFieldForm kacWorkReportFieldForm) throws Exception
    {
        KacWorkReportFieldService kacWorkReportFieldService = (KacWorkReportFieldService) getBean("kacWorkReportFieldService", request);
        KacWorkReportFieldDTO kacWorkReportFieldDTO = kacWorkReportFieldForm.getKacWorkReportFieldDTO();
        
        kacWorkReportFieldService.updateDetail(kacWorkReportFieldDTO, getUser(request));

        setAjaxStatus(request);
    }

    /**
     * 중복확인
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param kacWorkReportFieldForm
     * @throws Exception
     */
    private void validCheck(HttpServletRequest request, HttpServletResponse response, KacWorkReportFieldForm kacWorkReportFieldForm) throws Exception
    {
        KacWorkReportFieldService kacWorkReportFieldService = (KacWorkReportFieldService) getBean("kacWorkReportFieldService", request);
        
        KacWorkReportFieldDTO kacWorkReportFieldDTO = kacWorkReportFieldForm.getKacWorkReportFieldDTO();
        
        String isValid = kacWorkReportFieldService.validCheck(kacWorkReportFieldDTO, getUser(request));
        
        setAjaxDesc(request, isValid);
    }
}
