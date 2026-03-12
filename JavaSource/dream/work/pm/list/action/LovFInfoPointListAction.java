package dream.work.pm.list.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.pm.list.dto.LovFInfoPointListDTO;
import dream.work.pm.list.form.LovFInfoPointListForm;
import dream.work.pm.list.service.LovFInfoPointListService;

/**
 * 기술성능기록부 점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovFInfoPointList" name="lovFInfoPointListForm"
 *                input="/dream/work/pm/list/lovFInfoPointList.jsp" scope="request"
 *                validate="false"
 */
public class LovFInfoPointListAction extends SuperAuthAction
{
    public static final int LOV_STD_CHECK_POINT_AC_FIND     = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovFInfoPointListForm lovFInfoPointListForm = (LovFInfoPointListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovFInfoPointListForm.getStrutsAction())
        {
            case LovFInfoPointListAction.LOV_STD_CHECK_POINT_AC_FIND :
                findStdCheckPointAcList(request, lovFInfoPointListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovFInfoPointListAction.BASE_SET_HEADER:
                setHeader(request, response, lovFInfoPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
    
	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovFInfoPointListForm lovFInfoPointListForm) throws IOException
    {
        super.setHeader(request, response, lovFInfoPointListForm.getListId(),lovFInfoPointListForm.getCurrentPageId()); 
    }
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovFInfoPointListForm
     */
    private void findStdCheckPointAcList(HttpServletRequest request, LovFInfoPointListForm lovFInfoPointListForm, HttpServletResponse response) throws IOException 
    {
        LovFInfoPointListService lovFInfoPointListService = (LovFInfoPointListService)getBean("lovFInfoPointListService");
        
        LovFInfoPointListDTO lovFInfoPointListDTO = lovFInfoPointListForm.getLovFInfoPointListDTO();
        
        List resultList = lovFInfoPointListService.findStdCheckPointAcList(lovFInfoPointListDTO,getUser(request), lovFInfoPointListForm);
        
        super.makeJsonResult(resultList, request, response, lovFInfoPointListForm.getListId());
    }
}