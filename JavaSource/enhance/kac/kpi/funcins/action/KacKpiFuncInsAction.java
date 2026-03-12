package enhance.kac.kpi.funcins.action;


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
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;
import enhance.kac.kpi.funcins.form.KacKpiFuncInsForm;
import enhance.kac.kpi.funcins.service.KacKpiFuncInsService;


/**
 * 성능확인점검실적 action
 * @author ghlee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacKpiFuncInsList" name="kacKpiFuncInsForm"
 *                input="/enhance/kac/kpi/funcins/kacKpiFuncInsList.jsp" scope="request"
 *                validate="false"
 */
public class KacKpiFuncInsAction extends AuthAction
{
	 /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacKpiFuncInsForm kacKpiFuncInsForm = (KacKpiFuncInsForm) form;

        super.updateAudit(kacKpiFuncInsForm.getKacKpiFuncInsDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacKpiFuncInsForm.getStrutsAction())
        {
        	case KacKpiFuncInsAction.LIST_FIND:
        		 findList(request, kacKpiFuncInsForm, response, false);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
            case KacKpiFuncInsAction.BASE_SET_HEADER:
                setHeader(request, response, kacKpiFuncInsForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacKpiFuncInsAction.BASE_GRID_EXPORT:
            	findList(request, kacKpiFuncInsForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacKpiFuncInsForm kacKpiFuncInsForm) throws IOException 
    {
        super.setHeader(request, response, kacKpiFuncInsForm.getListId(),kacKpiFuncInsForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacKpiFuncInsForm kacKpiFuncInsForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacKpiFuncInsService kacKpiFuncInsService = (KacKpiFuncInsService) getBean("kacKpiFuncInsService");        

    	KacKpiFuncInsDTO kacKpiFuncInsDTO = kacKpiFuncInsForm.getKacKpiFuncInsDTO();
    	
    	//Paging
//    	kacKpiFuncInsDTO.setIsLoadMaxCount("Y".equals(kacKpiFuncInsForm.getIsLoadMaxCount())?true:false);
//    	kacKpiFuncInsDTO.setFirstRow(kacKpiFuncInsForm.getFirstRow());
//    	kacKpiFuncInsDTO.setOrderBy(kacKpiFuncInsForm.getOrderBy());
//    	kacKpiFuncInsDTO.setDirection(kacKpiFuncInsForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacKpiFuncInsService.findList(kacKpiFuncInsDTO, user);

        //Paging
        String totalCount = "";
        
//        if(Integer.parseInt(kacKpiFuncInsForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacKpiFuncInsService.findTotalCount(kacKpiFuncInsDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacKpiFuncInsForm.getListId(),kacKpiFuncInsForm.getCurrentPageId(), kacKpiFuncInsForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
