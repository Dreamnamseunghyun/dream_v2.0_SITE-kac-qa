package enhance.kac.kpi.equip.action;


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
import enhance.kac.kpi.equip.dto.KacKpiEquipDTO;
import enhance.kac.kpi.equip.form.KacKpiEquipForm;
import enhance.kac.kpi.equip.service.KacKpiEquipService;


/**
 * 시설목록 action
 * @author euna0207
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacKpiEquipList" name="kacKpiEquipForm"
 *                input="/enhance/kac/kpi/equip/kacKpiEquipList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacKpiEquipList" path="/enhance/kac/kpi/equip/kacKpiEquipList.jsp"
 *                        redirect="false"
 * @struts:action path="/kacKpiEquipDetail" name="kacKpiEquipForm"
 *                input="/enhance/kac/kpi/equip/kacKpiEquipDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacKpiEquipDetail" path="/enhance/kac/kpi/equip/kacKpiEquipDetail.jsp"
 *                        redirect="false"
 */
public class KacKpiEquipAction extends AuthAction
{
	 /** 조회 */
    public static final int KPIEQUIP_LIST_FIND 		= 1001;
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int KPIEQUIP_DETAIL_INIT 	= 9001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacKpiEquipForm kacKpiEquipForm = (KacKpiEquipForm) form;

        super.updateAudit(kacKpiEquipForm.getKacKpiEquipDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacKpiEquipForm.getStrutsAction())
        {
        	case KacKpiEquipAction.KPIEQUIP_LIST_FIND:
        		 findList(request, kacKpiEquipForm, response, false);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
            case KacKpiEquipAction.BASE_SET_HEADER:
                setHeader(request, response, kacKpiEquipForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacKpiEquipAction.BASE_GRID_EXPORT:
            	findList(request, kacKpiEquipForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacKpiEquipAction.KPIEQUIP_DETAIL_INIT:
                findDetail(request, response, kacKpiEquipForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacKpiEquipForm kacKpiEquipForm) throws Exception 
    { 	
    	KacKpiEquipService kacKpiEquipService = (KacKpiEquipService)getBean("kacKpiEquipService");
    	KacKpiEquipDTO kacKpiEquipDTO = kacKpiEquipForm.getKacKpiEquipDTO();
    	
    	User user = getUser(request);
    	kacKpiEquipDTO = kacKpiEquipService.findDetail(kacKpiEquipDTO, user);

    	kacKpiEquipForm.setKacKpiEquipDTO(kacKpiEquipDTO);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacKpiEquipForm kacKpiEquipForm) throws IOException 
    {
        super.setHeader(request, response, kacKpiEquipForm.getListId(),kacKpiEquipForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacKpiEquipForm kacKpiEquipForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacKpiEquipService kacKpiEquipService = (KacKpiEquipService) getBean("kacKpiEquipService");        

    	KacKpiEquipDTO kacKpiEquipDTO = kacKpiEquipForm.getKacKpiEquipDTO();
    	
    	//Paging
    	kacKpiEquipDTO.setIsLoadMaxCount("Y".equals(kacKpiEquipForm.getIsLoadMaxCount())?true:false);
    	kacKpiEquipDTO.setFirstRow(kacKpiEquipForm.getFirstRow());
    	kacKpiEquipDTO.setOrderBy(kacKpiEquipForm.getOrderBy());
    	kacKpiEquipDTO.setDirection(kacKpiEquipForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacKpiEquipService.findList(kacKpiEquipDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(kacKpiEquipForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacKpiEquipService.findTotalCount(kacKpiEquipDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacKpiEquipForm.getListId(),kacKpiEquipForm.getCurrentPageId(), kacKpiEquipForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
