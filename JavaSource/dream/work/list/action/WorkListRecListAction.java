package dream.work.list.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.list.dto.WorkListRecListDTO;
import dream.work.list.form.WorkListRecListForm;
import dream.work.list.service.WorkListRecListService;

/**
 * 유지보수-투입부품-재활용 - 목록 action
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/workListRecList" name="workListRecListForm"
 *                input="/dream/work/list/workListRecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workListRecList" path="/dream/work/list/workListRecList.jsp"
 *                        redirect="false"
 */
public class WorkListRecListAction extends AuthAction
{
    /** 조회 */
    public static final int WOREC_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int WOREC_LIST_DELETE = 1002;
    /** 입력 */
    public static final int WOREC_INSERT = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkListRecListForm workListRecListForm = (WorkListRecListForm) form;
        
        switch (workListRecListForm.getStrutsAction())
        {
            case WorkListRecListAction.WOREC_LIST_FIND:
            	findPtIssList(request, workListRecListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkListRecListAction.BASE_SET_HEADER:
                setHeader(request, response, workListRecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkListRecListAction.BASE_GRID_EXPORT:
            	findPtIssList(request, workListRecListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case WorkListRecListAction.WOREC_LIST_DELETE:
                deleteKey(request, workListRecListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkListRecListAction.WOREC_INSERT:
                insertList(request, workListRecListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("workListRecList");
                break;
        }

        return returnActionForward;
    }

    /**
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param workListRecListForm
     */
    private void insertList(HttpServletRequest request, WorkListRecListForm workListRecListForm) {
    	WorkListRecListService workListRecListService = (WorkListRecListService) getBean("workListRecListService");        

    	WorkListRecListDTO workListRecListDTO = workListRecListForm.getWorkListRecListDTO();
    	/**투입부품ID */
    	workListRecListDTO.setWopartId(workListRecListForm.getMaWoResultPartDetailDTO().getWoPartId());
    	
    	workListRecListService.insertList(workListRecListDTO);
    	
    	setAjaxStatus(request);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkListRecListForm workListRecListForm) throws IOException
    {
        super.setHeader(request, response, workListRecListForm.getListId(), workListRecListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param workListRecListAction
     * @throws ServiceException 
     * @throws Exception
     */
    private void findPtIssList(HttpServletRequest request, WorkListRecListForm workListRecListForm, HttpServletResponse response, boolean excelExport) throws IOException, ServiceException
    {
    	WorkListRecListService workListRecListService = (WorkListRecListService) getBean("workListRecListService");        

    	WorkListRecListDTO workListRecListDTO = workListRecListForm.getWorkListRecListDTO();
    	workListRecListDTO.setWopartId(workListRecListForm.getMaWoResultPartDetailDTO().getWoPartId());
    	workListRecListDTO.setCompNo(getUser(request).getCompNo());
    	
    	workListRecListDTO.setIsLoadMaxCount("Y".equals(workListRecListForm.getIsLoadMaxCount())?true:false);
        workListRecListDTO.setFirstRow(workListRecListForm.getFirstRow());
        workListRecListDTO.setOrderBy(workListRecListForm.getOrderBy());
        workListRecListDTO.setDirection(workListRecListForm.getDirection());
    	
    	//리스트를 조회한다.
        List resultList = workListRecListService.findPtIssList(workListRecListDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(workListRecListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workListRecListService.findTotalCount(workListRecListDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workListRecListForm.getListId(),workListRecListForm.getCurrentPageId(), workListRecListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, WorkListRecListForm workListRecListForm) throws Exception
    {
        WorkListRecListService workListRecListService = (WorkListRecListService) getBean("workListRecListService");        
        
        String[] deleteRows = workListRecListForm.getDeleteRows();
        
        
        workListRecListService.deleteKey(deleteRows,getUser(request));
        
        setAjaxStatus(request);
    }
}
