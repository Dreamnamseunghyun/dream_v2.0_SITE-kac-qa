package enhance.kac.edu.mng.tch.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.mng.tch.dto.LovEduMngTchListDTO;
import enhance.kac.edu.mng.tch.form.LovEduMngTchListForm;
import enhance.kac.edu.mng.tch.service.LovEduMngTchListService;

/**
 * 교관관리 팝업
 * @author  hyosung
 * @version $Id: LovEduMngTchListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduMngTchList" name="lovEduMngTchListForm"
 *                input="/enhance/kac/edu/mng/tch/lovEduMngTchList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduMngTchListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduMngTchListForm lovEduMngTchListForm = (LovEduMngTchListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduMngTchListForm.getStrutsAction())
        {
            case LovEduMngTchListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduMngTchListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduMngTchListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduMngTchListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduMngTchListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduMngTchListForm lovEduMngTchListForm) throws IOException
    {
        super.setHeader(request, response, lovEduMngTchListForm.getListId(),lovEduMngTchListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduMngTchListForm lovEduMngTchListForm,HttpServletResponse response) throws IOException
    {
        LovEduMngTchListService lovEduMngTchListService = (LovEduMngTchListService)getBean("lovEduMngTchListService");
        LovEduMngTchListDTO lovEduMngTchListDTO = lovEduMngTchListForm.getLovEduMngTchListDTO();
        
        List resultList = lovEduMngTchListService.findList(lovEduMngTchListDTO,getUser(request),lovEduMngTchListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduMngTchListForm.getListId());
    }
}
