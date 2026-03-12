package enhance.kac.edu.mng.dept.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.dept.dto.LovEduDeptListDTO;
import enhance.kac.edu.mng.dept.form.LovEduDeptListForm;
import enhance.kac.edu.mng.dept.service.LovEduDeptListService;


/**
 * 교수목록 팝업
 * @author  hyosung
 * @version $Id: LovEduDeptListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduDeptList" name="lovEduDeptListForm"
 *                input="/enhance/kac/edu/mng/dept/lovEduDeptList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduDeptListAction extends AuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduDeptListForm lovEduDeptListForm = (LovEduDeptListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduDeptListForm.getStrutsAction())
        {
            case LovEduDeptListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.findForward("lovEduDeptList");
                break;
            case LovEduDeptListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduDeptListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduDeptListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduDeptListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduDeptListForm lovEduDeptListForm) throws IOException
    {
        super.setHeader(request, response, lovEduDeptListForm.getListId(),lovEduDeptListForm.getCurrentPageId()); 
    }

    /**
     * 교육훈련과정
     * @author  hyosung
     * @version $Id: LovEduDeptListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovEduDeptListForm
     */
    private void findList(HttpServletRequest request,
            LovEduDeptListForm lovEduDeptListForm,HttpServletResponse response) throws IOException
    {
        LovEduDeptListService lovEduDeptListService = (LovEduDeptListService)getBean("lovEduDeptListService");
        LovEduDeptListDTO lovEduDeptListDTO = lovEduDeptListForm.getLovEduDeptListDTO();
        
       List resultList = lovEduDeptListService.findList(lovEduDeptListDTO,getUser(request),lovEduDeptListForm);

        
       super.makeTreeJsonResult(resultList, request, response, lovEduDeptListForm.getListId());
        
    }
   

}
