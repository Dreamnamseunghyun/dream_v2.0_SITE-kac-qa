package enhance.ottogi.mawo.manst.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.form.MaNstGoalListForm;
import enhance.ottogi.mawo.manst.service.MaNstGoalListService;

/**
 * 무정지목표율 - 목록 
 * @author  kim21017
 * @version $Id: MaNstGoalListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maNstGoalList" name="maNstGoalListForm"
 *                input="/dream/mawo/manst/maNstGoalList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maNstGoalList" path="/dream/mawo/manst/maNstGoalList.jsp"
 *                        redirect="false"
 */
public class MaNstGoalListAction extends AuthAction
{
    /** 조회 */
    public static final int NST_GOAL_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int NST_GOAL_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaNstGoalListForm maNstGoalListForm = (MaNstGoalListForm) form;
        
        switch (maNstGoalListForm.getStrutsAction())
        {
            case MaNstGoalListAction.NST_GOAL_LIST_FIND:
                findNstGoalList(request, maNstGoalListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaNstGoalListAction.BASE_SET_HEADER:
                setHeader(request, response, maNstGoalListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaNstGoalListAction.NST_GOAL_LIST_DELETE:
            	deleteNstGoal(request, maNstGoalListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaNstGoalListAction.BASE_GRID_EXPORT:
            	findNstGoalList(request, maNstGoalListForm, response);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maNstGoalList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaNstGoalListForm maNstGoalListForm) throws IOException
    {
        super.setHeader(request, response, maNstGoalListForm.getListId(),maNstGoalListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaNstGoalListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maNstGoalListForm
     * @param response
     * @throws Exception
     */
    private void findNstGoalList(HttpServletRequest request, MaNstGoalListForm maNstGoalListForm, HttpServletResponse response) throws IOException
    {
    	MaNstGoalListService maNstGoalListService = (MaNstGoalListService) getBean("maNstGoalListService");        

    	MaNstGoalCommonDTO maNstGoalCommonDTO = maNstGoalListForm.getMaNstGoalCommonDTO();
    	maNstGoalCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maNstGoalListService.findNstGoalList(maNstGoalCommonDTO);

        super.makeJsonResult(resultList, request, response, maNstGoalListForm.getListId());
	}
    /**
     * delete
     * @author  kim21017
     * @version $Id: MaNstGoalListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maNstGoalListForm
     */
    private void deleteNstGoal(HttpServletRequest request, MaNstGoalListForm maNstGoalListForm) throws Exception
    {
    	MaNstGoalListService maNstGoalListService = (MaNstGoalListService) getBean("maNstGoalListService");        

    	String[] deleteRows = maNstGoalListForm.getDeleteRows();
    	MaNstGoalCommonDTO maNstGoalCommonDTO = maNstGoalListForm.getMaNstGoalCommonDTO();
    	maNstGoalCommonDTO.setCompNo(getUser(request).getCompNo());
    	maNstGoalListService.deleteNstGoal(deleteRows,maNstGoalCommonDTO);
        
        setAjaxStatus(request);
    }
}
