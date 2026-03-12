package enhance.kac.kpi.locinfo.action;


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
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;
import enhance.kac.kpi.locinfo.form.KacLocInfoForm;
import enhance.kac.kpi.locinfo.service.KacLocInfoService;


/**
 * 현장개요 action
 * @author euna0207
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacLocInfoList" name="kacLocInfoForm"
 *                input="/enhance/kac/kpi/locinfo/kacLocInfoList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacLocInfoList" path="/enhance/kac/kpi/locinfo/kacLocInfoList.jsp"
 *                        redirect="false"
 * @struts:action path="/kacLocInfoDetail" name="kacLocInfoForm"
 *                input="/enhance/kac/kpi/locinfo/kacLocInfoDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/dashboard" name="kacLocInfoForm"
 *                input="/enhance/kac/kpi/equip/dashboard.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacLocInfoDetail" path="/enhance/kac/kpi/locinfo/kacLocInfoDetail.jsp"
 *                        redirect="false"
 */
public class KacLocInfoAction extends AuthAction
{
	 /** 조회 */
    public static final int KPIEQUIP_LIST_FIND 		= 1001;
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int KPIEQUIP_DETAIL_INIT 	= 9001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacLocInfoForm kacLocInfoForm = (KacLocInfoForm) form;

        super.updateAudit(kacLocInfoForm.getKacLocInfoDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacLocInfoForm.getStrutsAction())
        {
        	case KacLocInfoAction.KPIEQUIP_LIST_FIND:
        		 findList(request, kacLocInfoForm, response, false);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
            case KacLocInfoAction.BASE_SET_HEADER:
                setHeader(request, response, kacLocInfoForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacLocInfoAction.BASE_GRID_EXPORT:
            	findList(request, kacLocInfoForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacLocInfoAction.KPIEQUIP_DETAIL_INIT:
                findDetail(request, response, kacLocInfoForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacLocInfoForm kacLocInfoForm) throws Exception 
    { 	
    	KacLocInfoService kacLocInfoService = (KacLocInfoService)getBean("kacLocInfoService");
    	KacLocInfoDTO kacLocInfoDTO = kacLocInfoForm.getKacLocInfoDTO();
    	
    	User user = getUser(request);
    	kacLocInfoDTO = kacLocInfoService.findDetail(kacLocInfoDTO, user);
    	
    	kacLocInfoForm.setKacLocInfoDTO(kacLocInfoDTO);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacLocInfoForm kacLocInfoForm) throws IOException 
    {
        super.setHeader(request, response, kacLocInfoForm.getListId(),kacLocInfoForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacLocInfoForm kacLocInfoForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacLocInfoService kacLocInfoService = (KacLocInfoService) getBean("kacLocInfoService");        

    	KacLocInfoDTO kacLocInfoDTO = kacLocInfoForm.getKacLocInfoDTO();
    	
    	//Paging
    	kacLocInfoDTO.setIsLoadMaxCount("Y".equals(kacLocInfoForm.getIsLoadMaxCount())?true:false);
    	kacLocInfoDTO.setFirstRow(kacLocInfoForm.getFirstRow());
    	kacLocInfoDTO.setOrderBy(kacLocInfoForm.getOrderBy());
    	kacLocInfoDTO.setDirection(kacLocInfoForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacLocInfoService.findList(kacLocInfoDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(kacLocInfoForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacLocInfoService.findTotalCount(kacLocInfoDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacLocInfoForm.getListId(),kacLocInfoForm.getCurrentPageId(), kacLocInfoForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
