package enhance.kac.edu.mng.dept.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.form.EduMngDeptListForm;
import enhance.kac.edu.mng.dept.service.EduMngDeptListService;

/**
 * 교육조직관리 - 목록 action
 * @author  hyosung
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduMngDeptList" name="eduMngDeptListForm"
 *                input="/enhance/kac/edu/mng/dept/eduMngDeptList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduMngDeptList" path="/enhance/kac/edu/mng/dept/eduMngDeptList.jsp"
 *                        redirect="false"
 */
public class EduMngDeptListAction extends AuthAction
{
    /** 조회 */
    public static final int DEPT_LIST_FIND = 1001;
    /** 삭제 */
    public static final int DEPT_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngDeptListForm eduMngDeptListForm = (EduMngDeptListForm) form;
        
        switch (eduMngDeptListForm.getStrutsAction())
        {
            case EduMngDeptListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngDeptListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngDeptListAction.DEPT_LIST_FIND:
                findList(request, response, eduMngDeptListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case EduMngDeptListAction.DEPT_LIST_DELETE:
            	deleteList(request, eduMngDeptListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case EduMngDeptListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduMngDeptListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("eduMngDeptList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngDeptListForm eduMngDeptListForm) throws IOException
    {
        super.setHeader(request, response, eduMngDeptListForm.getListId(), eduMngDeptListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduMngDeptListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduMngDeptListForm eduMngDeptListForm) throws IOException
    {
    	EduMngDeptListService eduMngDeptListService = (EduMngDeptListService) getBean("eduMngDeptListService");        
    	EduMngDeptCommonDTO eduMngDeptCommonDTO = eduMngDeptListForm.getEduMngDeptCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	eduMngDeptCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = eduMngDeptListService.findList(eduMngDeptCommonDTO, getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        super.makeTreeJsonResult(resultList, request, response, eduMngDeptListForm.getListId());
    }
    
    /**
     * delete
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, EduMngDeptListForm eduMngDeptListForm) throws Exception
    {
    	EduMngDeptListService eduMngDeptListService = (EduMngDeptListService) getBean("eduMngDeptListService");        

        String[] deleteRows = eduMngDeptListForm.getDeleteRows();    // sheet 내역
        
        eduMngDeptListService.deleteList((getUser(request).getCompNo()), deleteRows);
        
        setAjaxStatus(request);
    }
}
