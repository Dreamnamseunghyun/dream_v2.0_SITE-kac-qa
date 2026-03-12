package dream.work.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPartListDTO;
import dream.work.list.form.MaWoResultPartListForm;
import dream.work.list.service.MaWoResultPartListService;

/**
 * 작업결과-투입자재 목록
 * @author  kim21017
 * @version $Id: MaWoResultPartListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoResultPartList" name="maWoResultPartListForm"
 *                input="/dream/work/list/maWoResultPartList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultMonthPartList" name="maWoResultPartListForm"
 *                input="/dream/work/list/month/maWoResultMonthPartList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmRplPartList" name="maWoResultPartListForm"
 *                input="/dream/work/list/pmw/maWoResultPmRplPartList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmRplPartList" name="maWoResultPartListForm"
 *                input="/dream/work/list/bm/maWoResultBmRplPartList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmOilPartList" name="maWoResultPartListForm"
 *                input="/dream/work/list/bm/maWoResultBmOilPartList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultCmRplPartList" name="maWoResultPartListForm"
 *                input="/dream/work/list/cm/maWoResultCmRplPartList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoResultPartList" path="/dream/work/list/maWoResultPartList.jsp"
 *                        redirect="false"
 */
public class MaWoResultPartListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_RESULT_PART_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int WO_RESULT_PART_LIST_DELETE 			= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoResultPartListForm maWoResultPartListForm = (MaWoResultPartListForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") maWoResultPartListForm.setStrutsAction(Integer.parseInt(strutsAction));
        
        switch (maWoResultPartListForm.getStrutsAction())
        {
        
            case MaWoResultPartListAction.WO_RESULT_PART_LIST_FIND:
                findPartList(request,response, maWoResultPartListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoResultPartListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maWoResultPartListForm.getListId(), maWoResultPartListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoResultPartListAction.WO_RESULT_PART_LIST_DELETE:
            	deletePartList(request,maWoResultPartListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultPartListAction.BASE_GRID_EXPORT:
            	findPartList(request,response, maWoResultPartListForm);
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
     * @version $Id: MaWoResultPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoResultPartListForm
     * @throws Exception
     */
    private void findPartList(HttpServletRequest request,HttpServletResponse response, MaWoResultPartListForm maWoResultPartListForm) throws Exception
    {
        MaWoResultPartListService maWoResultPartListService = (MaWoResultPartListService) getBean("maWoResultPartListService");
        MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = maWoResultPartListForm.getMaWoResultMstrCommonDTO();
        MaWoResultPartListDTO maWoResultPartListDTO = maWoResultPartListForm.getMaWoResultPartListDTO();
        
        List resultList = maWoResultPartListService.findPartList(maWoResultMstrCommonDTO,maWoResultPartListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maWoResultPartListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaWoResultPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoResultPartListForm
     * @throws Exception
     */
    private void deletePartList(HttpServletRequest request, MaWoResultPartListForm maWoResultPartListForm) throws Exception
    {
    	MaWoResultPartListService maWoResultPartListService = (MaWoResultPartListService) getBean("maWoResultPartListService");
        
    	String[] deleteRows = maWoResultPartListForm.getDeleteRows();
    
    	maWoResultPartListService.deletePartList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}