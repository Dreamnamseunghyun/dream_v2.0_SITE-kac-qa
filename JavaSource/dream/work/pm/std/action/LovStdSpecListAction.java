package dream.work.pm.std.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.pm.std.dto.LovStdSpecListDTO;
import dream.work.pm.std.form.LovStdSpecListForm;
import dream.work.pm.std.service.LovStdSpecListService;

/**
 * 표준점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovStdSpecList" name="lovStdSpecListForm"
 *                input="/dream/work/pm/std/lovStdSpecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="lovStdSpecList" path="/dream/work/pm/std/lovStdSpecList.jsp"
 *                        redirect="false"
 */
public class LovStdSpecListAction extends SuperAuthAction
{
    public static final int LOV_STD_CHECK_POINT_AC_FIND     = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovStdSpecListForm lovStdSpecListForm = (LovStdSpecListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovStdSpecListForm.getStrutsAction())
        {
            case LovStdSpecListAction.LOV_STD_CHECK_POINT_AC_FIND :
                findStdCheckPointAcList(request, lovStdSpecListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovStdSpecListAction.BASE_SET_HEADER:
                setHeader(request, response, lovStdSpecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
    
	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovStdSpecListForm lovStdSpecListForm) throws IOException
    {
        super.setHeader(request, response, lovStdSpecListForm.getListId(),lovStdSpecListForm.getCurrentPageId()); 
    }
	
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovStdSpecListForm
     */
    private void findStdCheckPointAcList(HttpServletRequest request, LovStdSpecListForm lovStdSpecListForm,
            HttpServletResponse response) throws IOException {
        
        LovStdSpecListService lovStdSpecListService = (LovStdSpecListService)getBean("lovStdSpecListService");
        
        LovStdSpecListDTO lovStdSpecListDTO = lovStdSpecListForm.getLovStdSpecListDTO();
        
        List resultList = lovStdSpecListService.findStdSpecAcList(lovStdSpecListDTO,getUser(request), lovStdSpecListForm);
        
        super.makeJsonResult(resultList, request, response, lovStdSpecListForm.getListId());
    }


}