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
import enhance.kac.edu.yearplan.form.EduYearPlanHdrListForm;
import enhance.kac.edu.yearplan.service.EduYearPlanHdrListService;

/**
 * 교육훈련계획 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduYearPlanHdrList" name="eduYearPlanHdrListForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanHdrList.jsp" scope="request"
 *                validate="false"
 */
public class EduYearPlanHdrListAction extends AuthAction
{
    /** 조회 */
    public static final int STD_HDR_LIST_FIND      = 1001;
    /** 삭제 */
    public static final int STD_HDR_LIST_DELETE    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanHdrListForm eduYearPlanHdrListForm = (EduYearPlanHdrListForm) form;
        
        switch (eduYearPlanHdrListForm.getStrutsAction())
        {
            case EduYearPlanHdrListAction.BASE_SET_HEADER:
                setHeader(request, response, eduYearPlanHdrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduYearPlanHdrListAction.STD_HDR_LIST_FIND:
                findList(request, response, eduYearPlanHdrListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;               
            case EduYearPlanHdrListAction.STD_HDR_LIST_DELETE:
                deleteList(request, eduYearPlanHdrListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduYearPlanHdrListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduYearPlanHdrListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduYearPlanHdrListForm eduYearPlanHdrListForm) throws IOException
    {
        super.setHeader(request, response, eduYearPlanHdrListForm.getListId(), eduYearPlanHdrListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduYearPlanHdrListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduYearPlanHdrListForm eduYearPlanHdrListForm, boolean excelExport)  throws IOException
    {
    	EduYearPlanHdrListService eduYearPlanHdrListService = (EduYearPlanHdrListService) getBean("eduYearPlanHdrListService");        

    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanHdrListForm.getEduYearPlanCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	eduYearPlanCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = eduYearPlanHdrListService.findStdPointHdrList(eduYearPlanCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduYearPlanHdrListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduYearPlanHdrListService.findTotalCount(eduYearPlanCommonDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduYearPlanHdrListForm.getListId(),eduYearPlanHdrListForm.getCurrentPageId(), eduYearPlanHdrListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
        
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, EduYearPlanHdrListForm eduYearPlanHdrListForm) throws Exception
    {
        EduYearPlanHdrListService eduYearPlanHdrListService = (EduYearPlanHdrListService) getBean("eduYearPlanHdrListService");        

        String[] deleteRows = eduYearPlanHdrListForm.getDeleteRows();    // sheet 내역
        
        eduYearPlanHdrListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
