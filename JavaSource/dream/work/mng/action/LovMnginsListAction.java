package dream.work.mng.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.mng.dto.LovMnginsListDTO;
import dream.work.mng.form.LovMnginsListForm;
import dream.work.mng.service.LovMnginsListService;


/**
 * 관리검사 대상자 LOV
 * @author  hyosung
 * @version $Id: LovMnginsListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovMnginsList" name="lovMnginsListForm"
 *                input="/dream/work/mng/lovMnginsList.jsp" scope="request"
 *                validate="false"
 */
public class LovMnginsListAction extends SuperAuthAction
{
    public static final int LOV_TASK_DEFAULT    = 1001;
    
    public static final int LOV_TASK_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovMnginsListForm lovMnginsListForm = (LovMnginsListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovMnginsListForm.getStrutsAction())
        {
            case LovMnginsListAction.LOV_TASK_DEFAULT :
                returnActionForward = mapping.findForward("lovMnginsList");
                break;
            case LovMnginsListAction.LOV_TASK_AC_FIND :
                findWrkgrpList(request, lovMnginsListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovMnginsListAction.BASE_SET_HEADER:
                setHeader(request, response, lovMnginsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovMnginsListForm lovMnginsListForm) throws IOException
    {
        super.setHeader(request, response, lovMnginsListForm.getListId(),lovMnginsListForm.getCurrentPageId()); 
    }

    /**
     * 관리검사 대상자 검색한다.
     * @author  hyosung
     * @version $Id: LovMnginsListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovMnginsListForm
     */
    private void findWrkgrpList(HttpServletRequest request,
            LovMnginsListForm lovMnginsListForm,HttpServletResponse response) throws IOException
    {
        LovMnginsListService lovMnginsListService = (LovMnginsListService)getBean("lovMnginsListService");
        
        LovMnginsListDTO lovMnginsListDTO = lovMnginsListForm.getLovMnginsListDTO();
        lovMnginsListDTO.setCompNo(getUser(request).getCompNo());
        
        List resultList = lovMnginsListService.findWrkgrpList(lovMnginsListDTO,getUser(request),lovMnginsListForm);
        
        super.makeJsonResult(resultList, request, response, lovMnginsListForm.getListId());
        
    }
   

}
