package enhance.kac.edu.hist.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.form.EduHistListForm;
import enhance.kac.edu.hist.service.EduHistListService;

/**
 * 교육훈련기록 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduHistList" name="eduHistListForm"
 *                input="/enhance/kac/edu/hist/eduHistList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistList" path="/enhance/kac/edu/hist/eduHistList.jsp"
 *                        redirect="false"
 */
public class EduHistListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_HIST_LIST_FIND   = 1001;
    /** 삭제 */
    public static final int EDU_HIST_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistListForm eduHistListForm = (EduHistListForm) form;
        
        switch (eduHistListForm.getStrutsAction())
        {
            case EduHistListAction.BASE_SET_HEADER:
                setHeader(request, response, eduHistListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistListAction.EDU_HIST_LIST_FIND:
                findList(request, response, eduHistListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case EduHistListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduHistListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("eduHistList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduHistListForm eduHistListForm) throws IOException
    {
        super.setHeader(request, response, eduHistListForm.getListId(), eduHistListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduHistListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduHistListForm eduHistListForm)  throws IOException
    {
    	EduHistListService eduHistListService = (EduHistListService) getBean("eduHistListService");        

    	EduHistCommonDTO eduHistCommonDTO = eduHistListForm.getEduHistCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	eduHistCommonDTO.setCompNo((getUser(request).getCompNo()));

        //리스트를 조회한다.
        List resultList = eduHistListService.findList(eduHistCommonDTO, getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, eduHistListForm.getListId());
    }
}
