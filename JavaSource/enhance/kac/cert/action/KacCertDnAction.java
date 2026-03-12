package enhance.kac.cert.action;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import enhance.kac.cert.dto.KacCertDnDTO;
import enhance.kac.cert.form.KacCertDnForm;
import enhance.kac.cert.service.KacCertDnService;


/**
 * 자격인증훈련고시 action
 * @author youngjoo38
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacCertDnList" name="kacCertDnForm"
 *                input="/enhance/kac/cert/kacCertDnList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacCertDnDetail" name="kacCertDnForm"
 *                input="/enhance/kac/cert/kacCertDnDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacCertDnList" path="/enhance/kac/cert/kacCertDnList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacCertDnDetail" path="/enhance/kac/cert/kacCertDnDetail.jsp"
 *                        redirect="false"
 */
public class KacCertDnAction extends AuthAction
{
	 /** 조회 */
    public static final int LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int LIST_DELETE     = 7002;
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 	= 8001;
    /** 저장 */
    public static final int DETAIL_INPUT    = 5002;
    /** 수정 */
    public static final int DETAIL_UPDATE   = 6003;
    /** validation */
    public static final int DETAIL_CHECK    = 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacCertDnForm kacCertDnForm = (KacCertDnForm) form;

        super.updateAudit(kacCertDnForm.getKacCertDnDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacCertDnForm.getStrutsAction())
        {
        	case KacCertDnAction.LIST_FIND:
        		 findList(request, kacCertDnForm, response, false);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
            case KacCertDnAction.LIST_DELETE:
                deleteList(request, kacCertDnForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case KacCertDnAction.BASE_SET_HEADER:
                setHeader(request, response, kacCertDnForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacCertDnAction.BASE_GRID_EXPORT:
            	findList(request, kacCertDnForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacCertDnAction.DETAIL_INIT:
                findDetail(request, response, kacCertDnForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacCertDnAction.DETAIL_INPUT:
                insertDetail(request, response, kacCertDnForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacCertDnAction.DETAIL_UPDATE:
                updateDetail(request, response, kacCertDnForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacCertDnAction.DETAIL_CHECK:
                valCheck(request, response, kacCertDnForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacCertDnForm kacCertDnForm) throws Exception 
    { 	
    	KacCertDnService kacCertDnService = (KacCertDnService)getBean("kacCertDnService");
    	KacCertDnDTO kacCertDnDTO = kacCertDnForm.getKacCertDnDTO();
    	
    	User user = getUser(request);
    	kacCertDnDTO = kacCertDnService.findDetail(kacCertDnDTO, user);
    	
    	kacCertDnForm.setKacCertDnDTO(kacCertDnDTO);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacCertDnForm kacCertDnForm) throws IOException 
    {
        super.setHeader(request, response, kacCertDnForm.getListId(),kacCertDnForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacCertDnForm kacCertDnForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacCertDnService kacCertDnService = (KacCertDnService) getBean("kacCertDnService");        

    	KacCertDnDTO kacCertDnDTO = kacCertDnForm.getKacCertDnDTO();
    	
    	//Paging
    	kacCertDnDTO.setIsLoadMaxCount("Y".equals(kacCertDnForm.getIsLoadMaxCount())?true:false);
    	kacCertDnDTO.setFirstRow(kacCertDnForm.getFirstRow());
    	kacCertDnDTO.setOrderBy(kacCertDnForm.getOrderBy());
    	kacCertDnDTO.setDirection(kacCertDnForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacCertDnService.findList(kacCertDnDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(kacCertDnForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacCertDnService.findTotalCount(kacCertDnDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacCertDnForm.getListId(),kacCertDnForm.getCurrentPageId(), kacCertDnForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
    
    /**
     * DELETE LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param assAssetListForm
     */
    private void deleteList(HttpServletRequest request, KacCertDnForm kacCertDnForm) throws Exception
    {
        KacCertDnService kacCertDnService = (KacCertDnService) getBean("kacCertDnService");
        String[] deleteRows = kacCertDnForm.getDeleteRows();
        
        User user = getUser(request);
        kacCertDnService.deleteList(deleteRows, user);
        setAjaxStatus(request);
    }

    /**
     * INSERT DETAIL
     * @param request
     * @param response
     * @param kacCertDnForm
     * @throws Exception
     */
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, KacCertDnForm kacCertDnForm) throws Exception
    {
        KacCertDnService kacCertDnService = (KacCertDnService)getBean("kacCertDnService", request);
        KacCertDnDTO  kacCertDnDTO = kacCertDnForm.getKacCertDnDTO(); 
        
        User user = getUser(request);
        kacCertDnService.insertDetail(kacCertDnDTO, user);
        setAjaxStatus(request);
    }

    /**
     * UPDATE DETAIL
     * @param request
     * @param response
     * @param kacCertDnForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, KacCertDnForm kacCertDnForm) throws Exception
    {
        KacCertDnService kacCertDnService = (KacCertDnService)getBean("kacCertDnService", request);
        KacCertDnDTO  kacCertDnDTO = kacCertDnForm.getKacCertDnDTO();
        
        User user = getUser(request);
        kacCertDnService.updateDetail(kacCertDnDTO, user);
        setAjaxStatus(request);
    }
    
    private void valCheck(HttpServletRequest request, HttpServletResponse response, KacCertDnForm kacCertDnForm) throws Exception
    {
        KacCertDnService kacCertDnService = (KacCertDnService)getBean("kacCertDnService", request);
        KacCertDnDTO  kacCertDnDTO = kacCertDnForm.getKacCertDnDTO();
        
        User user = getUser(request);
        
        String rtnMsg = kacCertDnService.valCheck(kacCertDnDTO, user);
        
        setAjaxDesc(request, rtnMsg);
    }
}
