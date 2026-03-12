package enhance.kac.rpt.rins.edit.rpt.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.rpt.rins.edit.rpt.dto.LovKacRptRinsEditRptListDTO;
import enhance.kac.rpt.rins.edit.rpt.form.LovKacRptRinsEditRptListForm;
import enhance.kac.rpt.rins.edit.rpt.service.LovKacRptRinsEditRptListService;

/**
 * 점검결과수정 팝업
 * @author  imjeongjun
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovKacRptRinsEditRptList" name="lovKacRptRinsEditRptListForm"
 *                input="/enhance/kac/rpt/rins/edit/rpt/lovKacRptRinsEditRptList.jsp" scope="request"
 *                validate="false"
 */
public class LovKacRptRinsEditRptListAction extends SuperAuthAction
{   
    public static final int LOV_STD_CHECK_RESULT_RPT_AC_FIND     = 1003;    
    
    public static final int LOV_STD_CHECK_RESULT_RPT_INSERT     = 1004;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm = (LovKacRptRinsEditRptListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovKacRptRinsEditRptListForm.getStrutsAction())
        {
            case LovKacRptRinsEditRptListAction.LOV_STD_CHECK_RESULT_RPT_AC_FIND :
                findRptRinsEditAcList(request, lovKacRptRinsEditRptListForm,response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovKacRptRinsEditRptListAction.LOV_STD_CHECK_RESULT_RPT_INSERT :
            	mergePminsList(request, lovKacRptRinsEditRptListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovKacRptRinsEditRptListAction.BASE_SET_HEADER:
                setHeader(request, response, lovKacRptRinsEditRptListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm) throws IOException
    {
        super.setHeader(request, response, lovKacRptRinsEditRptListForm.getListId(),lovKacRptRinsEditRptListForm.getCurrentPageId()); 
    }
	
	
	/**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param lovKacRptRinsEditRptListForm
     */
    private void findRptRinsEditAcList(HttpServletRequest request, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm,
            HttpServletResponse response, boolean excelExport) throws IOException {
        
        LovKacRptRinsEditRptListService lovKacRptRinsEditRptListService = (LovKacRptRinsEditRptListService)getBean("lovKacRptRinsEditRptListService");
        
        LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO = lovKacRptRinsEditRptListForm.getLovKacRptRinsEditRptListDTO();
        
        //Paging
        lovKacRptRinsEditRptListDTO.setIsLoadMaxCount("Y".equals(lovKacRptRinsEditRptListForm.getIsLoadMaxCount())?true:false);
        lovKacRptRinsEditRptListDTO.setFirstRow(lovKacRptRinsEditRptListForm.getFirstRow());
        lovKacRptRinsEditRptListDTO.setOrderBy(lovKacRptRinsEditRptListForm.getOrderBy());
        lovKacRptRinsEditRptListDTO.setDirection(lovKacRptRinsEditRptListForm.getDirection());
    	
        
        List resultList = lovKacRptRinsEditRptListService.findRptRinsEditAcList(lovKacRptRinsEditRptListDTO,getUser(request), lovKacRptRinsEditRptListForm);
        
        String totalCount = "";
        if(Integer.parseInt(lovKacRptRinsEditRptListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovKacRptRinsEditRptListService.findTotalCount(lovKacRptRinsEditRptListDTO,getUser(request),lovKacRptRinsEditRptListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovKacRptRinsEditRptListForm.getListId(),lovKacRptRinsEditRptListForm.getCurrentPageId(), lovKacRptRinsEditRptListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    private void mergePminsList(HttpServletRequest request, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm,HttpServletResponse response) 
	{
    	LovKacRptRinsEditRptListService lovKacRptRinsEditRptListService = (LovKacRptRinsEditRptListService)getBean("lovKacRptRinsEditRptListService");
        
        LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO = lovKacRptRinsEditRptListForm.getLovKacRptRinsEditRptListDTO();
        
        lovKacRptRinsEditRptListService.mergeZpminsList(lovKacRptRinsEditRptListDTO,getUser(request), lovKacRptRinsEditRptListForm);

	}

}