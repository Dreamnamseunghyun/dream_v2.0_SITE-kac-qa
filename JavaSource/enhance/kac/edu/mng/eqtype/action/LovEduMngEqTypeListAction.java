package enhance.kac.edu.mng.eqtype.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.mng.eqtype.dto.LovEduMngEqTypeListDTO;
import enhance.kac.edu.mng.eqtype.form.LovEduMngEqTypeListForm;
import enhance.kac.edu.mng.eqtype.service.LovEduMngEqTypeListService;

/**
 * @author  hyosung
 * @version $Id: LovEduMngEqTypeListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduMngEqTypeList" name="lovEduMngEqTypeListForm"
 *                input="/enhance/kac/edu/mng/eqtype/lovEduMngEqTypeList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduMngEqTypeListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduMngEqTypeListForm lovEduMngEqTypeListForm = (LovEduMngEqTypeListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduMngEqTypeListForm.getStrutsAction())
        {
            case LovEduMngEqTypeListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduMngEqTypeListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduMngEqTypeListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduMngEqTypeListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduMngEqTypeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduMngEqTypeListForm lovEduMngEqTypeListForm) throws IOException
    {
        super.setHeader(request, response, lovEduMngEqTypeListForm.getListId(),lovEduMngEqTypeListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduMngEqTypeListForm lovEduMngEqTypeListForm,HttpServletResponse response) throws IOException
    {
        LovEduMngEqTypeListService lovEduMngEqTypeListService = (LovEduMngEqTypeListService)getBean("lovEduMngEqTypeListService");
        LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO = lovEduMngEqTypeListForm.getLovEduMngEqTypeListDTO();
        
        List resultList = lovEduMngEqTypeListService.findList(lovEduMngEqTypeListDTO,getUser(request),lovEduMngEqTypeListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduMngEqTypeListForm.getListId());
    }
}
