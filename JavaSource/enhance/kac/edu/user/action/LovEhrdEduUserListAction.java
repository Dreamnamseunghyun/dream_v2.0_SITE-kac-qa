package enhance.kac.edu.user.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.user.dto.LovEhrdEduUserListDTO;
import enhance.kac.edu.user.form.LovEhrdEduUserListForm;
import enhance.kac.edu.user.service.LovEhrdEduUserListService;

/**
 * LOV EHRD Edu User Action
 * @author  hyosung
 * @version $Id: LovEhrdEduUserListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEhrdEduUserList" name="lovEhrdEduUserListForm"
 *                input="/enhance/kac/edu/user/lovEhrdEduUserList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEhrdEduUserListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEhrdEduUserListForm lovEhrdEduUserListForm = (LovEhrdEduUserListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEhrdEduUserListForm.getStrutsAction())
        {
            case LovEhrdEduUserListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEhrdEduUserListAction.LOV_EDU_AC_FIND :
                findList(request, lovEhrdEduUserListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEhrdEduUserListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEhrdEduUserListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEhrdEduUserListForm lovEhrdEduUserListForm) throws IOException
    {
        super.setHeader(request, response, lovEhrdEduUserListForm.getListId(),lovEhrdEduUserListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEhrdEduUserListForm lovEhrdEduUserListForm,HttpServletResponse response) throws IOException
    {
        LovEhrdEduUserListService lovEhrdEduUserListService = (LovEhrdEduUserListService)getBean("lovEhrdEduUserListService");
        LovEhrdEduUserListDTO lovEhrdEduUserListDTO = lovEhrdEduUserListForm.getLovEhrdEduUserListDTO();
        
        List resultList = lovEhrdEduUserListService.findList(lovEhrdEduUserListDTO,getUser(request),lovEhrdEduUserListForm);
        
        super.makeJsonResult(resultList, request, response, lovEhrdEduUserListForm.getListId());
    }
}
