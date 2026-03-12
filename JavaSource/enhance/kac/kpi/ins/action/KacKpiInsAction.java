package enhance.kac.kpi.ins.action;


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
import enhance.kac.kpi.ins.dto.KacKpiInsDTO;
import enhance.kac.kpi.ins.form.KacKpiInsForm;
import enhance.kac.kpi.ins.service.KacKpiInsService;


/**
 * 성능점검실적 action
 * @author ghlee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacKpiInsList" name="kacKpiInsForm"
 *                input="/enhance/kac/kpi/ins/kacKpiInsList.jsp" scope="request"
 *                validate="false"
 */
public class KacKpiInsAction extends AuthAction
{
	 /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacKpiInsForm kacKpiInsForm = (KacKpiInsForm) form;

        super.updateAudit(kacKpiInsForm.getKacKpiInsDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacKpiInsForm.getStrutsAction())
        {
        	case KacKpiInsAction.LIST_FIND:
        		 findList(request, kacKpiInsForm, response, false);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
            case KacKpiInsAction.BASE_SET_HEADER:
                setHeader(request, response, kacKpiInsForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacKpiInsAction.BASE_GRID_EXPORT:
            	findList(request, kacKpiInsForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacKpiInsForm kacKpiInsForm) throws IOException 
    {
        super.setHeader(request, response, kacKpiInsForm.getListId(),kacKpiInsForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacKpiInsForm kacKpiInsForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacKpiInsService kacKpiInsService = (KacKpiInsService) getBean("kacKpiInsService");        

    	KacKpiInsDTO kacKpiInsDTO = kacKpiInsForm.getKacKpiInsDTO();
    	
    	//Paging
//    	kacKpiInsDTO.setIsLoadMaxCount("Y".equals(kacKpiInsForm.getIsLoadMaxCount())?true:false);
//    	kacKpiInsDTO.setFirstRow(kacKpiInsForm.getFirstRow());
//    	kacKpiInsDTO.setOrderBy(kacKpiInsForm.getOrderBy());
//    	kacKpiInsDTO.setDirection(kacKpiInsForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacKpiInsService.findList(kacKpiInsDTO, user);

        //Paging
        String totalCount = "";
        
//        if(Integer.parseInt(kacKpiInsForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacKpiInsService.findTotalCount(kacKpiInsDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacKpiInsForm.getListId(),kacKpiInsForm.getCurrentPageId(), kacKpiInsForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
