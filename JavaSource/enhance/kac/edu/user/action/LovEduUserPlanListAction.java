package enhance.kac.edu.user.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.user.dto.LovEduUserPlanListDTO;
import enhance.kac.edu.user.form.LovEduUserPlanListForm;
import enhance.kac.edu.user.service.LovEduUserPlanListService;

/**
 * LOV 초기교육완료목록 Action
 * @author  hyosung
 * @version $Id: LovEduUserPlanListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduUserPlanList" name="lovEduUserPlanListForm"
 *                input="/enhance/kac/edu/user/lovEduUserPlanList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduUserPlanListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduUserPlanListForm lovEduUserPlanListForm = (LovEduUserPlanListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduUserPlanListForm.getStrutsAction())
        {
            case LovEduUserPlanListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduUserPlanListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduUserPlanListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduUserPlanListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduUserPlanListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduUserPlanListForm lovEduUserPlanListForm) throws IOException
    {
        super.setHeader(request, response, lovEduUserPlanListForm.getListId(),lovEduUserPlanListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduUserPlanListForm lovEduUserPlanListForm,HttpServletResponse response) throws IOException
    {
        LovEduUserPlanListService lovEduUserPlanListService = (LovEduUserPlanListService)getBean("lovEduUserPlanListService");
        LovEduUserPlanListDTO lovEduUserPlanListDTO = lovEduUserPlanListForm.getLovEduUserPlanListDTO();
        
        List resultList = lovEduUserPlanListService.findList(lovEduUserPlanListDTO,getUser(request),lovEduUserPlanListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduUserPlanListForm.getListId());
    }
}
