package dream.work.pm.list.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.pm.list.dto.LovStdWrkPointListDTO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import dream.work.pm.list.form.LovStdWrkPointListForm;
import dream.work.pm.list.form.MaPmMstrDetailForm;
import dream.work.pm.list.service.LovStdWrkPointListService;
import dream.work.pm.list.service.MaPmMstrDetailService;

/**
 * 표준점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovStdWrkPointList" name="lovStdWrkPointListForm"
 *                input="/dream/work/pm/list/lovStdWrkPointList.jsp" scope="request"
 *                validate="false"
 */
public class LovStdWrkPointListAction extends SuperAuthAction
{
    public static final int LOV_STD_CHECK_POINT_AC_FIND     = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovStdWrkPointListForm lovStdWrkPointListForm = (LovStdWrkPointListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovStdWrkPointListForm.getStrutsAction())
        {
            case LovStdWrkPointListAction.LOV_STD_CHECK_POINT_AC_FIND :
                findStdCheckPointAcList(request, lovStdWrkPointListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovStdWrkPointListAction.BASE_SET_HEADER:
                setHeader(request, response, lovStdWrkPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
    
	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovStdWrkPointListForm lovStdWrkPointListForm) throws IOException
    {
        super.setHeader(request, response, lovStdWrkPointListForm.getListId(),lovStdWrkPointListForm.getCurrentPageId()); 
    }
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovStdWrkPointListForm
     */
    private void findStdCheckPointAcList(HttpServletRequest request, LovStdWrkPointListForm lovStdWrkPointListForm, HttpServletResponse response) throws IOException 
    {
        LovStdWrkPointListService lovStdWrkPointListService = (LovStdWrkPointListService)getBean("lovStdWrkPointListService");
        
        LovStdWrkPointListDTO lovStdWrkPointListDTO = lovStdWrkPointListForm.getLovStdWrkPointListDTO();
        
        List resultList = lovStdWrkPointListService.findStdCheckPointAcList(lovStdWrkPointListDTO,getUser(request), lovStdWrkPointListForm);
        
        super.makeJsonResult(resultList, request, response, lovStdWrkPointListForm.getListId());
    }
}