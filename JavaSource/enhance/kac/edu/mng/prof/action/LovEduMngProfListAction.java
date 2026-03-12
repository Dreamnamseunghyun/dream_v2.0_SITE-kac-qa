package enhance.kac.edu.mng.prof.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.mng.prof.dto.LovEduMngProfListDTO;
import enhance.kac.edu.mng.prof.form.LovEduMngProfListForm;
import enhance.kac.edu.mng.prof.service.LovEduMngProfListService;

/**
 * 교관관리 팝업
 * @author  hyosung
 * @version $Id: LovEduMngProfListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduMngProfList" name="lovEduMngProfListForm"
 *                input="/enhance/kac/edu/mng/prof/lovEduMngProfList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduMngProfListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduMngProfListForm lovEduMngProfListForm = (LovEduMngProfListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduMngProfListForm.getStrutsAction())
        {
            case LovEduMngProfListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduMngProfListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduMngProfListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduMngProfListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduMngProfListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduMngProfListForm lovEduMngProfListForm) throws IOException
    {
        super.setHeader(request, response, lovEduMngProfListForm.getListId(),lovEduMngProfListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduMngProfListForm lovEduMngProfListForm,HttpServletResponse response) throws IOException
    {
        LovEduMngProfListService lovEduMngProfListService = (LovEduMngProfListService)getBean("lovEduMngProfListService");
        LovEduMngProfListDTO lovEduMngProfListDTO = lovEduMngProfListForm.getLovEduMngProfListDTO();
        
        List resultList = lovEduMngProfListService.findList(lovEduMngProfListDTO,getUser(request),lovEduMngProfListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduMngProfListForm.getListId());
    }
}
