package dream.asset.loc.run.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;
import dream.asset.loc.run.form.MaLineRunPlanListForm;
import dream.asset.loc.run.service.MaLineRunPlanListService;

/**
 * 라인가동계획 - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maLineRunPlanList" name="maLineRunPlanListForm"
 *                input="/dream/asset/loc/run/maLineRunPlanList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maLineRunPlanList" path="/dream/asset/loc/run/maLineRunPlanList.jsp"
 *                        redirect="false"
 */
public class MaLineRunPlanListAction extends AuthAction
{
    /** 조회 */
    public static final int LINE_RUN_PLAN_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int LINE_RUN_PLAN_LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaLineRunPlanListForm maLineRunPlanListForm = (MaLineRunPlanListForm) form;
        
        switch (maLineRunPlanListForm.getStrutsAction())
        {
            case MaLineRunPlanListAction.BASE_SET_HEADER:
                setHeader(request, response, maLineRunPlanListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaLineRunPlanListAction.LINE_RUN_PLAN_LIST_FIND:
                findList(request, response, maLineRunPlanListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaLineRunPlanListAction.LINE_RUN_PLAN_LIST_DELETE:
            	deleteList(request, maLineRunPlanListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case MaLineRunPlanListAction.BASE_GRID_EXPORT:
            	findList(request, response, maLineRunPlanListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maLineRunPlanList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaLineRunPlanListForm maLineRunPlanListForm) throws IOException
    {
        super.setHeader(request, response, maLineRunPlanListForm.getListId(), maLineRunPlanListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maLineRunPlanListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaLineRunPlanListForm maLineRunPlanListForm) throws IOException
    {
    	MaLineRunPlanListService maLineRunPlanListService = (MaLineRunPlanListService) getBean("maLineRunPlanListService");        

    	MaLineRunPlanCommonDTO maLineRunPlanCommonDTO = maLineRunPlanListForm.getMaLineRunPlanCommonDTO();

    	//comp_no 를 셋팅한다.
    	maLineRunPlanCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = maLineRunPlanListService.findList(maLineRunPlanCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maLineRunPlanListForm.getListId());
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaLineRunPlanListForm maLineRunPlanListForm) throws Exception
    {
    	MaLineRunPlanListService maLineRunPlanListService = (MaLineRunPlanListService) getBean("maLineRunPlanListService");        

        String[] deleteRows = maLineRunPlanListForm.getDeleteRows();    // sheet 내역
        
        maLineRunPlanListService.deleteList((getUser(request).getCompNo()), deleteRows);
        
        setAjaxStatus(request);
    }
}
