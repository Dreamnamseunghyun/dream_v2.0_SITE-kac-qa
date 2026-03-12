package dream.note.dayrpt.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.note.dayrpt.dto.LovPmiRstListDTO;
import dream.note.dayrpt.form.LovPmiRstListForm;
import dream.note.dayrpt.service.LovPmiRstListService;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovPmiRstList" name="lovPmiRstListForm"
 *                input="/dream/note/dayrpt/lovPmiRstList.jsp" scope="request"
 *                validate="false"
 */
public class LovPmiRstListAction extends SuperAuthAction
{
    public static final int LOV_STD_CHECK_POINT_AC_FIND     = 1003;
    
    /** Insert All List to Rst */
    public static final int LOV_CHECK_POINT_ALL_MERGE     = 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovPmiRstListForm lovPmiRstListForm = (LovPmiRstListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovPmiRstListForm.getStrutsAction())
        {
            case LovPmiRstListAction.LOV_STD_CHECK_POINT_AC_FIND :
                findStdCheckPointAcList(request, lovPmiRstListForm,response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovPmiRstListAction.LOV_CHECK_POINT_ALL_MERGE :
                mergePmList(request, lovPmiRstListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case LovPmiRstListAction.BASE_SET_HEADER:
                setHeader(request, response, lovPmiRstListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
    
	private void mergePmList(HttpServletRequest request, LovPmiRstListForm lovPmiRstListForm,HttpServletResponse response) 
	{
		LovPmiRstListService lovPmiRstListService = (LovPmiRstListService)getBean("lovPmiRstListService");
        
        LovPmiRstListDTO lovPmiRstListDTO = lovPmiRstListForm.getLovPmiRstListDTO();
        
        lovPmiRstListService.mergePmList(lovPmiRstListDTO,getUser(request), lovPmiRstListForm);

	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovPmiRstListForm lovPmiRstListForm) throws IOException
    {
        super.setHeader(request, response, lovPmiRstListForm.getListId(),lovPmiRstListForm.getCurrentPageId()); 
    }
	
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovPmiRstListForm
     */
    private void findStdCheckPointAcList(HttpServletRequest request, LovPmiRstListForm lovPmiRstListForm,
            HttpServletResponse response, boolean excelExport) throws IOException {
        
        LovPmiRstListService lovPmiRstListService = (LovPmiRstListService)getBean("lovPmiRstListService");
        
        LovPmiRstListDTO lovPmiRstListDTO = lovPmiRstListForm.getLovPmiRstListDTO();
        
        //Paging
        lovPmiRstListDTO.setIsLoadMaxCount("Y".equals(lovPmiRstListForm.getIsLoadMaxCount())?true:false);
        lovPmiRstListDTO.setFirstRow(lovPmiRstListForm.getFirstRow());
        lovPmiRstListDTO.setOrderBy(lovPmiRstListForm.getOrderBy());
        lovPmiRstListDTO.setDirection(lovPmiRstListForm.getDirection());
    	
        
        List resultList = lovPmiRstListService.findStdCheckPointAcList(lovPmiRstListDTO,getUser(request), lovPmiRstListForm);
        
        String totalCount = "";
        if(Integer.parseInt(lovPmiRstListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovPmiRstListService.findTotalCount(lovPmiRstListDTO,getUser(request),lovPmiRstListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovPmiRstListForm.getListId(),lovPmiRstListForm.getCurrentPageId(), lovPmiRstListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }


}