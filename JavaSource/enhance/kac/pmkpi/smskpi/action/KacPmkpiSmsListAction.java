package enhance.kac.pmkpi.smskpi.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.pmkpi.smskpi.dto.KacPmkpiSmsCommonDTO;
import enhance.kac.pmkpi.smskpi.form.KacPmkpiSmsListForm;
import enhance.kac.pmkpi.smskpi.service.KacPmkpiSmsListService;

/**
 * SMSKPI - 목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/kacPmkpiSmsList" name="kacPmkpiSmsListForm"
 *                input="/enhance/kac/pmkpi/smskpi/kacPmkpiSmsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacPmkpiSmsList" path="/enhance/kac/pmkpi/smskpi/kacPmkpiSmsList.jsp"
 *                        redirect="false"
 */
public class KacPmkpiSmsListAction extends AuthAction
{
    /** 조회 */
    public static final int BD_LIST_FIND         = 1001;
  
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacPmkpiSmsListForm kacPmkpiSmsListForm = (KacPmkpiSmsListForm) form;
        
        switch (kacPmkpiSmsListForm.getStrutsAction())
        {
            case KacPmkpiSmsListAction.BD_LIST_FIND:
            	findBdList(request, kacPmkpiSmsListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacPmkpiSmsListAction.BASE_SET_HEADER:
                setHeader(request, response, kacPmkpiSmsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacPmkpiSmsListAction.BASE_GRID_EXPORT:
            	findBdList(request, kacPmkpiSmsListForm,response);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("kacPmkpiSmsList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacPmkpiSmsListForm kacPmkpiSmsListForm) throws IOException
    {
        super.setHeader(request, response, kacPmkpiSmsListForm.getListId(), kacPmkpiSmsListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param kacPmkpiSmsListForm
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, KacPmkpiSmsListForm kacPmkpiSmsListForm, HttpServletResponse response) throws IOException
    {
    	KacPmkpiSmsListService kacPmkpiSmsListService = (KacPmkpiSmsListService) getBean("kacPmkpiSmsListService");        

    	KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO = kacPmkpiSmsListForm.getKacPmkpiSmsCommonDTO();
    	kacPmkpiSmsCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = kacPmkpiSmsListService.findList(kacPmkpiSmsCommonDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, kacPmkpiSmsListForm.getListId());
    }
   
}
