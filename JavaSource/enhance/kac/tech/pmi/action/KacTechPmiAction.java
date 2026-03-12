package enhance.kac.tech.pmi.action;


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
import enhance.kac.tech.pmi.dto.KacTechPmiDTO;
import enhance.kac.tech.pmi.form.KacTechPmiForm;
import enhance.kac.tech.pmi.service.KacTechPmiService;


/**
 * 성능점검일지 - action
 * @author nhkim8548
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacTechPmiList" name="kacTechPmiForm"
 *                input="/enhance/kac/tech/pmi/kacTechPmiList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacTechPmiList" path="/enhance/kac/tech/pmi/kacTechPmiList.jsp"
 *                        redirect="false"
 */
public class KacTechPmiAction extends AuthAction
{
	 /** 조회 */
    public static final int EQUIP_LIST_FIND 	= 8001;
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQUIP_DETAIL_INIT 	= 9001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacTechPmiForm kacTechPmiForm = (KacTechPmiForm) form;

        super.updateAudit(kacTechPmiForm.getKacTechPmiDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacTechPmiForm.getStrutsAction())
        {
        	case KacTechPmiAction.EQUIP_LIST_FIND:
        		 findList(request, kacTechPmiForm, response, false);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
            case KacTechPmiAction.BASE_SET_HEADER:
                setHeader(request, response, kacTechPmiForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacTechPmiAction.BASE_GRID_EXPORT:
            	findList(request, kacTechPmiForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacTechPmiAction.EQUIP_DETAIL_INIT:
                findDetail(request, response, kacTechPmiForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacTechPmiForm kacTechPmiForm) throws Exception 
    { 	
    	KacTechPmiService kacTechPmiService = (KacTechPmiService)getBean("kacTechPmiService");
    	KacTechPmiDTO kacTechPmiDTO = kacTechPmiForm.getKacTechPmiDTO();
    	
    	User user = getUser(request);
    	kacTechPmiDTO = kacTechPmiService.findDetail(kacTechPmiDTO, user);

    	kacTechPmiForm.setKacTechPmiDTO(kacTechPmiDTO);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacTechPmiForm kacTechPmiForm) throws IOException 
    {
        super.setHeader(request, response, kacTechPmiForm.getListId(),kacTechPmiForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacTechPmiForm kacTechPmiForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacTechPmiService kacTechPmiService = (KacTechPmiService) getBean("kacTechPmiService");        

    	KacTechPmiDTO kacTechPmiDTO = kacTechPmiForm.getKacTechPmiDTO();
    	
    	//Paging
    	kacTechPmiDTO.setIsLoadMaxCount("Y".equals(kacTechPmiForm.getIsLoadMaxCount())?true:false);
    	kacTechPmiDTO.setFirstRow(kacTechPmiForm.getFirstRow());
    	kacTechPmiDTO.setOrderBy(kacTechPmiForm.getOrderBy());
    	kacTechPmiDTO.setDirection(kacTechPmiForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacTechPmiService.findList(kacTechPmiDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(kacTechPmiForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacTechPmiService.findTotalCount(kacTechPmiDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacTechPmiForm.getListId(),kacTechPmiForm.getCurrentPageId(), kacTechPmiForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
