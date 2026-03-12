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
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanCrsListForm;
import enhance.kac.edu.yearplan.service.EduYearPlanCrsListService;

/**
 * 교육훈련계획 리스트 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduYearPlanCrsList" name="eduYearPlanCrsListForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanCrsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduYearPlanCrsList" path="/enhance/kac/edu/yearplan/eduYearPlanCrsList.jsp"
 *                        redirect="false"
 */
public class EduYearPlanCrsListAction extends AuthAction
{
    /** 조회 */
    public static final int STD_LIST_FIND      = 1001;
    /** 삭제 */
    public static final int STD_LIST_DELETE    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanCrsListForm eduYearPlanCrsListForm = (EduYearPlanCrsListForm) form;
        
        switch (eduYearPlanCrsListForm.getStrutsAction())
        {
            case EduYearPlanCrsListAction.BASE_SET_HEADER:
                setHeader(request, response, eduYearPlanCrsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduYearPlanCrsListAction.STD_LIST_FIND:
                findList(request, response, eduYearPlanCrsListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;               
            case EduYearPlanCrsListAction.STD_LIST_DELETE:
                deleteList(request, eduYearPlanCrsListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduYearPlanCrsListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduYearPlanCrsListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("eduYearPlanCrsList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduYearPlanCrsListForm eduYearPlanCrsListForm) throws IOException
    {
        super.setHeader(request, response, eduYearPlanCrsListForm.getListId(), eduYearPlanCrsListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduYearPlanCrsListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduYearPlanCrsListForm eduYearPlanCrsListForm, boolean excelExport)  throws IOException
    {
    	EduYearPlanCrsListService eduYearPlanCrsListService = (EduYearPlanCrsListService) getBean("eduYearPlanCrsListService");        

    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanCrsListForm.getEduYearPlanCommonDTO();
    	EduYearPlanCrsListDTO eduYearPlanCrsListDTO = eduYearPlanCrsListForm.getEduYearPlanCrsListDTO();
    	// 로긴 comp_no 를 셋팅한다.
    	eduYearPlanCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = eduYearPlanCrsListService.findStdPointList(eduYearPlanCommonDTO,eduYearPlanCrsListDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduYearPlanCrsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduYearPlanCrsListService.findTotalCount(eduYearPlanCommonDTO,eduYearPlanCrsListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduYearPlanCrsListForm.getListId(),eduYearPlanCrsListForm.getCurrentPageId(), eduYearPlanCrsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCrsListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, EduYearPlanCrsListForm eduYearPlanCrsListForm) throws Exception
    {
        EduYearPlanCrsListService eduYearPlanCrsListService = (EduYearPlanCrsListService) getBean("eduYearPlanCrsListService");        

        String[] deleteRows = eduYearPlanCrsListForm.getDeleteRows();    // sheet 내역
        
        eduYearPlanCrsListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
