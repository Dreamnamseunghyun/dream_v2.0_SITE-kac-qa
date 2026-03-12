package enhance.kac.rpt.rins.edit.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.rpt.rins.edit.dto.LovKacRptRinsEditListDTO;
import enhance.kac.rpt.rins.edit.form.LovKacRptRinsEditListForm;
import enhance.kac.rpt.rins.edit.service.LovKacRptRinsEditListService;

/**
 * 점검결과수정 팝업
 * @author  imjeongjun
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovKacRptRinsEditList" name="lovKacRptRinsEditListForm"
 *                input="/enhance/kac/rpt/rins/edit/lovKacRptRinsEditList.jsp" scope="request"
 *                validate="false"
 */
public class LovKacRptRinsEditListAction extends SuperAuthAction
{   
    public static final int LOV_STD_CHECK_RESULT_AC_FIND     = 1003;    
    
    public static final int LOV_STD_CHECK_RESULT_INSERT      = 1004;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovKacRptRinsEditListForm lovKacRptRinsEditListForm = (LovKacRptRinsEditListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovKacRptRinsEditListForm.getStrutsAction())
        {
            case LovKacRptRinsEditListAction.LOV_STD_CHECK_RESULT_AC_FIND :
                findRptRinsEditAcList(request, lovKacRptRinsEditListForm,response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovKacRptRinsEditListAction.LOV_STD_CHECK_RESULT_INSERT :
                insertPminsList(request, lovKacRptRinsEditListForm, response);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case LovKacRptRinsEditListAction.BASE_SET_HEADER:
                setHeader(request, response, lovKacRptRinsEditListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovKacRptRinsEditListForm lovKacRptRinsEditListForm) throws IOException
    {
        super.setHeader(request, response, lovKacRptRinsEditListForm.getListId(),lovKacRptRinsEditListForm.getCurrentPageId()); 
    }
	
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovKacRptRinsEditListForm
     */
    private void findRptRinsEditAcList(HttpServletRequest request, LovKacRptRinsEditListForm lovKacRptRinsEditListForm,
            HttpServletResponse response, boolean excelExport) throws IOException {
        
        LovKacRptRinsEditListService lovKacRptRinsEditListService = (LovKacRptRinsEditListService)getBean("lovKacRptRinsEditListService");
        
        LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO = lovKacRptRinsEditListForm.getLovKacRptRinsEditListDTO();
        
        //Paging
        lovKacRptRinsEditListDTO.setIsLoadMaxCount("Y".equals(lovKacRptRinsEditListForm.getIsLoadMaxCount())?true:false);
        lovKacRptRinsEditListDTO.setFirstRow(lovKacRptRinsEditListForm.getFirstRow());
        lovKacRptRinsEditListDTO.setOrderBy(lovKacRptRinsEditListForm.getOrderBy());
        lovKacRptRinsEditListDTO.setDirection(lovKacRptRinsEditListForm.getDirection());
    	
        
        List resultList = lovKacRptRinsEditListService.findRptRinsEditAcList(lovKacRptRinsEditListDTO,getUser(request), lovKacRptRinsEditListForm);
        
        String totalCount = "";
        if(Integer.parseInt(lovKacRptRinsEditListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovKacRptRinsEditListService.findTotalCount(lovKacRptRinsEditListDTO,getUser(request),lovKacRptRinsEditListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovKacRptRinsEditListForm.getListId(),lovKacRptRinsEditListForm.getCurrentPageId(), lovKacRptRinsEditListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    private void insertPminsList(HttpServletRequest request, LovKacRptRinsEditListForm lovKacRptRinsEditListForm,HttpServletResponse response) 
	{
    	LovKacRptRinsEditListService lovKacRptRinsEditListService = (LovKacRptRinsEditListService)getBean("lovKacRptRinsEditListService");

        LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO = lovKacRptRinsEditListForm.getLovKacRptRinsEditListDTO();
        
        lovKacRptRinsEditListService.insertPminsList(lovKacRptRinsEditListDTO,getUser(request), lovKacRptRinsEditListForm);
        
        setAjaxStatus(request);
	}

}