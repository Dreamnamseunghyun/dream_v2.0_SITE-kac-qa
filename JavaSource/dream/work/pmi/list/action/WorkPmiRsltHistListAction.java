package dream.work.pmi.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiRsltHistListDTO;
import dream.work.pmi.list.form.WorkPmiRsltHistListForm;
import dream.work.pmi.list.service.WorkPmiRsltHistListService;

/**
 * 점검결과이력 목록
 * @author  kim21017
 * @version $Id: WorkPmiRsltHistListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workPmiRsltHistList" name="workPmiRsltHistListForm"
 *                input="/dream/work/pmi/list/workPmiRsltHistList.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmiRsltHistListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WORK_PMI_RSLT_HIST_LIST_FIND 		= 1001;
    public static final int WORK_PMI_RSLT_HIST_LIST_INIT 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiRsltHistListForm workPmiRsltHistListForm = (WorkPmiRsltHistListForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") workPmiRsltHistListForm.setStrutsAction(Integer.parseInt(strutsAction));
        
        switch (workPmiRsltHistListForm.getStrutsAction())
        {
            case WorkPmiRsltHistListAction.WORK_PMI_RSLT_HIST_LIST_FIND:
                findPointList(request,response, workPmiRsltHistListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmiRsltHistListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, workPmiRsltHistListForm.getListId(), workPmiRsltHistListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmiRsltHistListAction.BASE_GRID_EXPORT:
            	findPointList(request,response, workPmiRsltHistListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkPmiRsltHistListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workPmiRsltHistListForm
     * @throws Exception
     */
    private void findPointList(HttpServletRequest request,HttpServletResponse response, WorkPmiRsltHistListForm workPmiRsltHistListForm, boolean excelExport) throws Exception
    {
        WorkPmiRsltHistListService workPmiRsltHistListService = (WorkPmiRsltHistListService) getBean("workPmiRsltHistListService");
        WorkPmiCommonDTO workPmiCommonDTO = workPmiRsltHistListForm.getWorkPmiCommonDTO();
        WorkPmiRsltHistListDTO workPmiRsltHistListDTO = workPmiRsltHistListForm.getWorkPmiRsltHistListDTO();

        //Paging
        workPmiRsltHistListDTO.setIsLoadMaxCount("Y".equals(workPmiRsltHistListForm.getIsLoadMaxCount())?true:false);
        workPmiRsltHistListDTO.setFirstRow(workPmiRsltHistListForm.getFirstRow());
        workPmiRsltHistListDTO.setOrderBy(workPmiRsltHistListForm.getOrderBy());
        workPmiRsltHistListDTO.setDirection(workPmiRsltHistListForm.getDirection());
        workPmiRsltHistListDTO.setCompNo(getUser(request).getCompNo());
        List resultList = workPmiRsltHistListService.findPointList(workPmiCommonDTO,workPmiRsltHistListDTO, getUser(request));
                
        String totalCount = "";
        if(Integer.parseInt(workPmiRsltHistListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workPmiRsltHistListService.findTotalCount(workPmiCommonDTO,workPmiRsltHistListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response, workPmiRsltHistListForm.getListId(), workPmiRsltHistListForm.getCurrentPageId(), workPmiRsltHistListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
}