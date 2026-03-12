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
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanTargetListForm;
import enhance.kac.edu.yearplan.service.EduYearPlanTargetListService;

/**
 * 교육훈련계획 리스트 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduYearPlanTargetList" name="eduYearPlanTargetListForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanTargetList.jsp" scope="request"
 *                validate="false"
 */
public class EduYearPlanTargetListAction extends AuthAction
{
    /** 조회 */
    public static final int TARGET_LIST_FIND      = 1001;
    /** 삭제 */
    public static final int TARGET_LIST_DELETE    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanTargetListForm eduYearPlanTargetListForm = (EduYearPlanTargetListForm) form;
        
        switch (eduYearPlanTargetListForm.getStrutsAction())
        {
            case EduYearPlanTargetListAction.BASE_SET_HEADER:
                setHeader(request, response, eduYearPlanTargetListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduYearPlanTargetListAction.TARGET_LIST_FIND:
                findList(request, response, eduYearPlanTargetListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;               
            case EduYearPlanTargetListAction.TARGET_LIST_DELETE:
                deleteList(request, eduYearPlanTargetListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduYearPlanTargetListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduYearPlanTargetListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduYearPlanTargetListForm eduYearPlanTargetListForm) throws IOException
    {
        super.setHeader(request, response, eduYearPlanTargetListForm.getListId(), eduYearPlanTargetListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduYearPlanTargetListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduYearPlanTargetListForm eduYearPlanTargetListForm, boolean excelExport)  throws IOException
    {
    	EduYearPlanTargetListService eduYearPlanTargetListService = (EduYearPlanTargetListService) getBean("eduYearPlanTargetListService");        

    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanTargetListForm.getEduYearPlanCommonDTO();
    	EduYearPlanTargetListDTO eduYearPlanTargetListDTO = eduYearPlanTargetListForm.getEduYearPlanTargetListDTO();
    	// 로긴 comp_no 를 셋팅한다.
    	eduYearPlanCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = eduYearPlanTargetListService.findStdPointList(eduYearPlanCommonDTO,eduYearPlanTargetListDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduYearPlanTargetListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduYearPlanTargetListService.findTotalCount(eduYearPlanCommonDTO,eduYearPlanTargetListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduYearPlanTargetListForm.getListId(),eduYearPlanTargetListForm.getCurrentPageId(), eduYearPlanTargetListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanTargetListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, EduYearPlanTargetListForm eduYearPlanTargetListForm) throws Exception
    {
        EduYearPlanTargetListService eduYearPlanTargetListService = (EduYearPlanTargetListService) getBean("eduYearPlanTargetListService");        

        String[] deleteRows = eduYearPlanTargetListForm.getDeleteRows();    // sheet 내역
        
        eduYearPlanTargetListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
