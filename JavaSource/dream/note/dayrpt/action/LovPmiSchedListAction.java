package dream.note.dayrpt.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.note.dayrpt.dto.LovPmiSchedListDTO;
import dream.note.dayrpt.form.LovPmiSchedListForm;
import dream.note.dayrpt.service.LovPmiSchedListService;

/**
 * 점검계획 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovPmiSchedList" name="lovPmiSchedListForm"
 *                input="/dream/note/dayrpt/lovPmiSchedList.jsp" scope="request"
 *                validate="false"
 */
public class LovPmiSchedListAction extends SuperAuthAction
{
    public static final int LOV_PMI_SCHED_AC_FIND     = 1003;
    
    /** Insert All List to Rst */
    public static final int LOV_PMI_SCHED_ALL_MERGE     = 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovPmiSchedListForm lovPmiSchedListForm = (LovPmiSchedListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovPmiSchedListForm.getStrutsAction())
        {
            case LovPmiSchedListAction.LOV_PMI_SCHED_AC_FIND :
                findStdCheckPointAcList(request, lovPmiSchedListForm,response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovPmiSchedListAction.LOV_PMI_SCHED_ALL_MERGE :
                mergePmList(request, lovPmiSchedListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovPmiSchedListAction.BASE_SET_HEADER:
                setHeader(request, response, lovPmiSchedListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
    
	private void mergePmList(HttpServletRequest request, LovPmiSchedListForm lovPmiSchedListForm,HttpServletResponse response)
	{
		LovPmiSchedListService lovPmiSchedListService = (LovPmiSchedListService)getBean("lovPmiSchedListService");
        
        LovPmiSchedListDTO lovPmiSchedListDTO = lovPmiSchedListForm.getLovPmiSchedListDTO();
        
        lovPmiSchedListService.mergePmList(lovPmiSchedListDTO,getUser(request), lovPmiSchedListForm);
        
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovPmiSchedListForm lovPmiSchedListForm) throws IOException
    {
        super.setHeader(request, response, lovPmiSchedListForm.getListId(),lovPmiSchedListForm.getCurrentPageId()); 
    }
	
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovPmiSchedListForm
     */
    private void findStdCheckPointAcList(HttpServletRequest request, LovPmiSchedListForm lovPmiSchedListForm,
            HttpServletResponse response, boolean excelExport) throws IOException {
        
        LovPmiSchedListService lovPmiSchedListService = (LovPmiSchedListService)getBean("lovPmiSchedListService");
        
        LovPmiSchedListDTO lovPmiSchedListDTO = lovPmiSchedListForm.getLovPmiSchedListDTO();
        
        //Paging
        lovPmiSchedListDTO.setIsLoadMaxCount("Y".equals(lovPmiSchedListForm.getIsLoadMaxCount())?true:false);
        lovPmiSchedListDTO.setFirstRow(lovPmiSchedListForm.getFirstRow());
        lovPmiSchedListDTO.setOrderBy(lovPmiSchedListForm.getOrderBy());
        lovPmiSchedListDTO.setDirection(lovPmiSchedListForm.getDirection());
    	
        List resultList = lovPmiSchedListService.findStdCheckPointAcList(lovPmiSchedListDTO,getUser(request), lovPmiSchedListForm);
        
        String totalCount = "";
        if(Integer.parseInt(lovPmiSchedListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovPmiSchedListService.findTotalCount(lovPmiSchedListDTO,getUser(request),lovPmiSchedListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovPmiSchedListForm.getListId(),lovPmiSchedListForm.getCurrentPageId(), lovPmiSchedListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }


}