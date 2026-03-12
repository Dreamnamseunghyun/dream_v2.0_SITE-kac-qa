package dream.work.rpt.ptcost.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.rpt.ptcost.dto.WorkRptPtcostListDTO;
import dream.work.rpt.ptcost.form.WorkRptPtcostListForm;
import dream.work.rpt.ptcost.service.WorkRptPtcostListService;

/**
 * 설비작업현황 Action
 * @author  kim21017
 * @version $Id: WorkRptPtcostListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workRptPtcostList" name="workRptPtcostListForm"
 *                input="/dream/work/rpt/ptcost/workRptPtcostList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workRptPtcostList" path="/dream/work/rpt/ptcost/workRptPtcostList.jsp"
 *                        redirect="false"
 */
public class WorkRptPtcostListAction extends AuthAction
{
    /** 전체작업현황 조회 */
    public static final int WO_LIST_FIND 		= 1001;
    /** 예방작업현황 조회 */
    public static final int PM_LIST_FIND 		= 1002;
    /** 부품입고 조회 */
    public static final int PT_LIST_FIND 		= 1003;
    /** 부품사용 조회 */
    public static final int USEPT_LIST_FIND 	= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkRptPtcostListForm workRptPtcostListForm = (WorkRptPtcostListForm) form;
        
        switch (workRptPtcostListForm.getStrutsAction())
        {
            case WorkRptPtcostListAction.WO_LIST_FIND:
                findWoList(request, workRptPtcostListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkRptPtcostListAction.PM_LIST_FIND:
                findPmList(request, workRptPtcostListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkRptPtcostListAction.PT_LIST_FIND:
                findPtList(request, workRptPtcostListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkRptPtcostListAction.USEPT_LIST_FIND:
                findUsePtList(request, workRptPtcostListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("workRptPtcostList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * wogrid find
     * @author  kim2107
     * @version $Id: WorkRptPtcostListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workRptPtcostListForm
     * @param response
     * @throws Exception
     */
    private void findWoList(HttpServletRequest request, WorkRptPtcostListForm workRptPtcostListForm, HttpServletResponse response) throws IOException
    {
    	WorkRptPtcostListService workRptPtcostListService = (WorkRptPtcostListService) getBean("workRptPtcostListService");        

    	WorkRptPtcostListDTO workRptPtcostListDTO = workRptPtcostListForm.getWorkRptPtcostListDTO();
    	workRptPtcostListDTO.setCompNo(getUser(request).getCompNo());
    	workRptPtcostListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = workRptPtcostListService.findWoList(workRptPtcostListDTO);

        super.makeJsonResult(resultList, request, response, workRptPtcostListForm.getListId());
	}
    
    /**
     * pmgrid find
     * @author  kim2107
     * @version $Id: WorkRptPtcostListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workRptPtcostListForm
     * @param response
     * @throws Exception
     */
    private void findPmList(HttpServletRequest request, WorkRptPtcostListForm workRptPtcostListForm, HttpServletResponse response) throws IOException
    {
    	WorkRptPtcostListService workRptPtcostListService = (WorkRptPtcostListService) getBean("workRptPtcostListService");        

    	WorkRptPtcostListDTO workRptPtcostListDTO = workRptPtcostListForm.getWorkRptPtcostListDTO();
    	workRptPtcostListDTO.setCompNo(getUser(request).getCompNo());
    	workRptPtcostListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = workRptPtcostListService.findPmList(workRptPtcostListDTO);

        super.makeJsonResult(resultList, request, response, workRptPtcostListForm.getListId());
	}
    /**
     * ptgrid find
     * @author  kim2107
     * @version $Id: WorkRptPtcostListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workRptPtcostListForm
     * @param response
     * @throws Exception
     */
    private void findPtList(HttpServletRequest request, WorkRptPtcostListForm workRptPtcostListForm, HttpServletResponse response) throws IOException
    {
    	WorkRptPtcostListService workRptPtcostListService = (WorkRptPtcostListService) getBean("workRptPtcostListService");        

    	WorkRptPtcostListDTO workRptPtcostListDTO = workRptPtcostListForm.getWorkRptPtcostListDTO();
    	workRptPtcostListDTO.setCompNo(getUser(request).getCompNo());
    	workRptPtcostListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = workRptPtcostListService.findPtList(workRptPtcostListDTO);

        super.makeJsonResult(resultList, request, response, workRptPtcostListForm.getListId());
	}
    /**
     * useptgrid find
     * @author  kim2107
     * @version $Id: WorkRptPtcostListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workRptPtcostListForm
     * @param response
     * @throws Exception
     */
    private void findUsePtList(HttpServletRequest request, WorkRptPtcostListForm workRptPtcostListForm, HttpServletResponse response) throws IOException
    {
    	WorkRptPtcostListService workRptPtcostListService = (WorkRptPtcostListService) getBean("workRptPtcostListService");        

    	WorkRptPtcostListDTO workRptPtcostListDTO = workRptPtcostListForm.getWorkRptPtcostListDTO();
    	workRptPtcostListDTO.setCompNo(getUser(request).getCompNo());
    	workRptPtcostListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = workRptPtcostListService.findUsePtList(workRptPtcostListDTO);

        super.makeJsonResult(resultList, request, response, workRptPtcostListForm.getListId());
	}
}
