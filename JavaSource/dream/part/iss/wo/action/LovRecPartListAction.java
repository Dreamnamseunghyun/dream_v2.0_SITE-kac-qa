package dream.part.iss.wo.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.part.iss.wo.dto.LovRecPartListDTO;
import dream.part.iss.wo.form.LovRecPartListForm;
import dream.part.iss.wo.service.LovRecPartListService;


/**
 * 순환자재 팝업
 * @author  hyosung
 * @version $Id: LovRecPartListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovRecPartList" name="lovRecPartListForm"
 *                input="/dream/part/iss/wo/lovRecPartList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovRecPartListAction extends SuperAuthAction
{
    public static final int LOV_TASK_DEFAULT    = 1001;
    
    public static final int LOV_TASK_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovRecPartListForm lovRecPartListForm = (LovRecPartListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovRecPartListForm.getStrutsAction())
        {
            case LovRecPartListAction.LOV_TASK_DEFAULT :
                returnActionForward = mapping.findForward("lovRecPartList");
                break;
            case LovRecPartListAction.LOV_TASK_AC_FIND :
                findRecPartList(request, lovRecPartListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovRecPartListAction.BASE_SET_HEADER:
                setHeader(request, response, lovRecPartListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovRecPartListForm lovRecPartListForm) throws IOException
    {
        super.setHeader(request, response, lovRecPartListForm.getListId(),lovRecPartListForm.getCurrentPageId()); 
    }

    /**
     * 질의 검색한다.
     * @author  hyosung
     * @version $Id: LovRecPartListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovRecPartListForm
     */
    private void findRecPartList(HttpServletRequest request,
            LovRecPartListForm lovRecPartListForm,HttpServletResponse response) throws IOException
    {
        LovRecPartListService lovRecPartListService = (LovRecPartListService)getBean("lovRecPartListService");
        
        LovRecPartListDTO lovRecPartListDTO = lovRecPartListForm.getLovRecPartListDTO();
        
        List resultList = lovRecPartListService.findRecPartList(lovRecPartListDTO,getUser(request),lovRecPartListForm);
        
        
        
        super.makeJsonResult(resultList, request, response, lovRecPartListForm.getListId());
        
    }
   

}
