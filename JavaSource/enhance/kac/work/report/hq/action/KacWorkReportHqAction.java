package enhance.kac.work.report.hq.action;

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
import enhance.kac.work.report.hq.dto.KacWorkReportHqDTO;
import enhance.kac.work.report.hq.form.KacWorkReportHqForm;
import enhance.kac.work.report.hq.service.KacWorkReportHqService;

/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacWorkReportHqList" name="kacWorkReportHqForm"
 *                input="/enhance/kac/work/report/hq/kacWorkReportHqList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacWorkReportHqDetail" name="kacWorkReportHqForm"
 *                input="/enhance/kac/work/report/hq/kacWorkReportHqDetail.jsp" scope="request"
 *                validate="false"
 */
public class KacWorkReportHqAction extends AuthAction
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
        KacWorkReportHqForm kacWorkReportHqForm = (KacWorkReportHqForm) form;
        
        switch (kacWorkReportHqForm.getStrutsAction())
        {
            case KacWorkReportHqAction.BASE_SET_HEADER:
                setHeader(request, response, kacWorkReportHqForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacWorkReportHqAction.LIST_FIND:
            	findList(request, kacWorkReportHqForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacWorkReportHqAction.BASE_GRID_EXPORT:
            	findList(request, kacWorkReportHqForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacWorkReportHqAction.LIST_DELETE:
                deleteList(request, response, kacWorkReportHqForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case KacWorkReportHqAction.DETAIL_INIT:
                findDetail(request, response, kacWorkReportHqForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacWorkReportHqAction.DETAIL_INPUT:
                insertDetail(request, response, kacWorkReportHqForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacWorkReportHqAction.DETAIL_UPDATE:
                updateDetail(request, response, kacWorkReportHqForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacWorkReportHqAction.VALID_CHECK:
                validCheck(request, response, kacWorkReportHqForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacWorkReportHqForm kacWorkReportHqForm) throws IOException
    {
        super.setHeader(request, response, kacWorkReportHqForm.getListId(),kacWorkReportHqForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacWorkReportHqForm kacWorkReportHqForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacWorkReportHqService kacWorkReportHqService = (KacWorkReportHqService) getBean("kacWorkReportHqService");        

    	KacWorkReportHqDTO kacWorkReportHqDTO = kacWorkReportHqForm.getKacWorkReportHqDTO();
    	
    	//Paging
        kacWorkReportHqDTO.setIsLoadMaxCount("Y".equals(kacWorkReportHqForm.getIsLoadMaxCount())?true:false);
        kacWorkReportHqDTO.setFirstRow(kacWorkReportHqForm.getFirstRow());
        kacWorkReportHqDTO.setOrderBy(kacWorkReportHqForm.getOrderBy());
        kacWorkReportHqDTO.setDirection(kacWorkReportHqForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacWorkReportHqService.findList(kacWorkReportHqDTO, user);

        String totalCount = "";
        
        if(Integer.parseInt(kacWorkReportHqForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacWorkReportHqService.findTotalCount(kacWorkReportHqDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacWorkReportHqForm.getListId(),kacWorkReportHqForm.getCurrentPageId(), kacWorkReportHqForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}

    private void deleteList(HttpServletRequest request, HttpServletResponse response, KacWorkReportHqForm kacWorkReportHqForm) throws Exception
    {
        KacWorkReportHqService kacWorkReportHqService = (KacWorkReportHqService) getBean("kacWorkReportHqService",request);
        String[] deleteRows = kacWorkReportHqForm.getDeleteRows();
        
        User user = getUser(request);
        kacWorkReportHqService.deleteList(deleteRows, user);
        
        setAjaxStatus(request);
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacWorkReportHqForm kacWorkReportHqForm)throws Exception 
    {   
        // Service 객체 생성
        KacWorkReportHqService kacWorkReportHqService = (KacWorkReportHqService)getBean("kacWorkReportHqService", request);

        // 조회된 상세 부분
        KacWorkReportHqDTO kacWorkReportHqDTO = (KacWorkReportHqDTO) CommonUtil.makeDetailFromList(kacWorkReportHqService.findList(kacWorkReportHqForm.getKacWorkReportHqDTO(), getUser(request)), kacWorkReportHqForm.getKacWorkReportHqDTO());

        // 조회된 상세  셋팅한다.
        kacWorkReportHqForm.setKacWorkReportHqDTO(kacWorkReportHqDTO);
    }
    
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, KacWorkReportHqForm kacWorkReportHqForm) throws Exception
    {
        KacWorkReportHqService kacWorkReportHqService = (KacWorkReportHqService) getBean("kacWorkReportHqService", request);
        KacWorkReportHqDTO kacWorkReportHqDTO = kacWorkReportHqForm.getKacWorkReportHqDTO();
        
        kacWorkReportHqService.insert(kacWorkReportHqDTO, getUser(request));

    	setAjaxStatus(request);
    }
    
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, KacWorkReportHqForm kacWorkReportHqForm) throws Exception
    {
        KacWorkReportHqService kacWorkReportHqService = (KacWorkReportHqService) getBean("kacWorkReportHqService", request);
        KacWorkReportHqDTO kacWorkReportHqDTO = kacWorkReportHqForm.getKacWorkReportHqDTO();
        
        kacWorkReportHqService.update(kacWorkReportHqDTO, getUser(request));

    	setAjaxStatus(request);
    }
    
    private void validCheck(HttpServletRequest request, HttpServletResponse response, KacWorkReportHqForm kacWorkReportHqForm) throws Exception
    {
        KacWorkReportHqService kacWorkReportHqService = (KacWorkReportHqService) getBean("kacWorkReportHqService", request);
        
        KacWorkReportHqDTO kacWorkReportHqDTO = kacWorkReportHqForm.getKacWorkReportHqDTO();
        
        String isValid = kacWorkReportHqService.validCheck(kacWorkReportHqDTO, getUser(request));
        
        setAjaxDesc(request, isValid);
    }
}
