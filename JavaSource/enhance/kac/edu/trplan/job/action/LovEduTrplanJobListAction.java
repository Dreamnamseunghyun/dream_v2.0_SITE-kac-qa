package enhance.kac.edu.trplan.job.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.trplan.job.dto.LovEduTrplanJobListDTO;
import enhance.kac.edu.trplan.job.form.LovEduTrplanJobListForm;
import enhance.kac.edu.trplan.job.service.LovEduTrplanJobListService;

/**
 * LOV 초기교육완료목록 Action
 * @author  hyosung
 * @version $Id: LovEduTrplanJobListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduTrplanJobList" name="lovEduTrplanJobListForm"
 *                input="/enhance/kac/edu/trplan/job/lovEduTrplanJobList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduTrplanJobListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduTrplanJobListForm lovEduTrplanJobListForm = (LovEduTrplanJobListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduTrplanJobListForm.getStrutsAction())
        {
            case LovEduTrplanJobListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduTrplanJobListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduTrplanJobListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduTrplanJobListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduTrplanJobListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduTrplanJobListForm lovEduTrplanJobListForm) throws IOException
    {
        super.setHeader(request, response, lovEduTrplanJobListForm.getListId(),lovEduTrplanJobListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduTrplanJobListForm lovEduTrplanJobListForm,HttpServletResponse response) throws IOException
    {
        LovEduTrplanJobListService lovEduTrplanJobListService = (LovEduTrplanJobListService)getBean("lovEduTrplanJobListService");
        LovEduTrplanJobListDTO lovEduTrplanJobListDTO = lovEduTrplanJobListForm.getLovEduTrplanJobListDTO();
        
        List resultList = lovEduTrplanJobListService.findList(lovEduTrplanJobListDTO,getUser(request),lovEduTrplanJobListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduTrplanJobListForm.getListId());
    }
}
