package enhance.kac.edu.yearplan.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetSpListDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanTargetSpListForm;
import enhance.kac.edu.yearplan.service.EduYearPlanTargetSpListService;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduYearPlanTargetSpList" name="eduYearPlanTargetSpListForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanTargetSpList.jsp" scope="request"
 *                validate="false"
 */
public class EduYearPlanTargetSpListAction extends AuthAction
{
    public static final int TARGET_SP_LIST_FIND   = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanTargetSpListForm EduYearPlanTargetSpListForm = (EduYearPlanTargetSpListForm) form;
        
        switch (EduYearPlanTargetSpListForm.getStrutsAction())
        {
            case EduYearPlanTargetSpListAction.BASE_SET_HEADER:
                setHeader(request, response, EduYearPlanTargetSpListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduYearPlanTargetSpListAction.TARGET_SP_LIST_FIND:
                findList(request, response, EduYearPlanTargetSpListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case EduYearPlanTargetSpListAction.BASE_GRID_EXPORT:
            	findList(request, response, EduYearPlanTargetSpListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduYearPlanTargetSpListForm eduYearPlanTargetSpListForm) throws IOException
    {
        super.setHeader(request, response, eduYearPlanTargetSpListForm.getListId(), eduYearPlanTargetSpListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, EduYearPlanTargetSpListForm eduYearPlanTargetSpListForm, boolean excelExport)  throws IOException
    {
    	EduYearPlanTargetSpListService eduYearPlanTargetSpListService = (EduYearPlanTargetSpListService) getBean("eduYearPlanTargetSpListService");        
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanTargetSpListForm.getEduYearPlanCommonDTO();
    	eduYearPlanCommonDTO.setCompNo((getUser(request).getCompNo()));

    	EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO = eduYearPlanTargetSpListForm.getEduYearPlanTargetSpListDTO();
    	
        List resultList = eduYearPlanTargetSpListService.findList(eduYearPlanCommonDTO, eduYearPlanTargetSpListDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduYearPlanTargetSpListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduYearPlanTargetSpListService.findTotalCount(eduYearPlanCommonDTO, eduYearPlanTargetSpListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduYearPlanTargetSpListForm.getListId(),eduYearPlanTargetSpListForm.getCurrentPageId(), eduYearPlanTargetSpListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
