package dream.mgr.ptt.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.form.MgrPttListForm;
import dream.mgr.ptt.service.MgrPttListService;

/**
 * 파티션관리 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/mgrPttList" name="mgrPttListForm"
 *                input="/dream/mgr/ptt/mgrPttList.jsp" scope="request"
 *                validate="false"
 */
public class MgrPttListAction extends AuthAction
{
    /** 조회 */
    public static final int MGR_PTT_LIST_FIND   = 1001;
    /** 삭제 */
    public static final int MGR_PTT_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MgrPttListForm mgrPttListForm = (MgrPttListForm) form;
        
        switch (mgrPttListForm.getStrutsAction())
        {
            case MgrPttListAction.BASE_SET_HEADER:
                setHeader(request, response, mgrPttListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrPttListAction.MGR_PTT_LIST_FIND:
                findList(request, response, mgrPttListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case MgrPttListAction.BASE_GRID_EXPORT:
            	findList(request, response, mgrPttListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MgrPttListForm mgrPttListForm) throws IOException
    {
        super.setHeader(request, response, mgrPttListForm.getListId(), mgrPttListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param mgrPttListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MgrPttListForm mgrPttListForm)  throws IOException
    {
    	MgrPttListService mgrPttListService = (MgrPttListService) getBean("mgrPttListService");        

    	MgrPttCommonDTO mgrPttCommonDTO = mgrPttListForm.getMgrPttCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	mgrPttCommonDTO.setCompNo((getUser(request).getCompNo()));

        //리스트를 조회한다.
        List resultList = mgrPttListService.findList(mgrPttCommonDTO, getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, mgrPttListForm.getListId());
    }
}
