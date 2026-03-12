package enhance.dymos.mamt.magoal.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.form.MaMtGoalListForm;
import enhance.dymos.mamt.magoal.service.MaMtGoalListService;

/**
 * 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maMtGoalList" name="maMtGoalListForm"
 *                input="/enhance/dymos/mamt/magoal/maMtGoalList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMtGoalList" path="/enhance/dymos/mamt/magoal/maMtGoalList.jsp"
 *                        redirect="false"
 */
public class MaMtGoalListAction extends AuthAction
{
    /** 조회 */
    public static final int MTGOAL_LIST_FIND = 1001;
    /** 삭제 */
    public static final int MTGOAL_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaMtGoalListForm maMtGoalListForm = (MaMtGoalListForm) form;
        
        switch (maMtGoalListForm.getStrutsAction())
        {
            case MaMtGoalListAction.BASE_SET_HEADER:
                setHeader(request, response, maMtGoalListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaMtGoalListAction.MTGOAL_LIST_FIND:
                findList(request, response, maMtGoalListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaMtGoalListAction.MTGOAL_LIST_DELETE:
            	deleteList(request, maMtGoalListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            default:
                returnActionForward = mapping.findForward("maMtGoalList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaMtGoalListForm maMtGoalListForm) throws IOException
    {
        super.setHeader(request, response, maMtGoalListForm.getListId(), maMtGoalListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maMtGoalListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaMtGoalListForm maMtGoalListForm) throws IOException
    {
    	MaMtGoalListService maMtGoalListService = (MaMtGoalListService) getBean("maMtGoalListService");        

    	MaMtGoalCommonDTO maMtGoalCommonDTO = maMtGoalListForm.getMaMtGoalCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
//    	maMtGoalCommonDTO.setFilterCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = maMtGoalListService.findList(maMtGoalCommonDTO, getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maMtGoalListForm.getListId());
    }
    
    /**
     * delete
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaMtGoalListForm maMtGoalListForm) throws Exception
    {
    	MaMtGoalListService maMtGoalListService = (MaMtGoalListService) getBean("maMtGoalListService");        

        String[] deleteRows = maMtGoalListForm.getDeleteRows();    // sheet 내역
        
        maMtGoalListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
