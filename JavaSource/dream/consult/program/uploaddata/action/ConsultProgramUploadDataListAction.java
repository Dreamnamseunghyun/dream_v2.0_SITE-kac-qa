package dream.consult.program.uploaddata.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.ConsultAuthAction;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.form.ConsultProgramUploadDataListForm;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataListService;

/**
 * 업로드데이타 - 목록 action
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/consultProgramUploadDataList" name="consultProgramUploadDataListForm"
 *                input="/dream/consult/program/uploaddata/consultProgramUploadDataList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="consultProgramUploadDataList" path="/dream/consult/program/uploaddata/consultProgramUploadDataList.jsp"
 *                        redirect="false"
 */
public class ConsultProgramUploadDataListAction extends ConsultAuthAction
{
    /** 조회 */
    public static final int LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        ConsultProgramUploadDataListForm consultProgramUploadDataListForm = (ConsultProgramUploadDataListForm) form;
        
        switch (consultProgramUploadDataListForm.getStrutsAction())
        {
            case ConsultProgramUploadDataListAction.LIST_FIND:
            	findList(request, consultProgramUploadDataListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case ConsultProgramUploadDataListAction.BASE_SET_HEADER:
                setHeader(request, response, consultProgramUploadDataListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case ConsultProgramUploadDataListAction.LIST_DELETE:
            	delete(request, consultProgramUploadDataListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case ConsultProgramUploadDataListAction.BASE_GRID_EXPORT:
            	findList(request, consultProgramUploadDataListForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, ConsultProgramUploadDataListForm consultProgramUploadDataListForm) throws IOException
    {
        super.setHeader(request, response, consultProgramUploadDataListForm.getListId(), consultProgramUploadDataListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param consultProgramUploadDataListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, ConsultProgramUploadDataListForm consultProgramUploadDataListForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	ConsultProgramUploadDataListService consultProgramUploadDataListService = (ConsultProgramUploadDataListService) getBean("consultProgramUploadDataListService");        

    	ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = consultProgramUploadDataListForm.getConsultProgramUploadDataCommonDTO();
    	
        //Paging
        consultProgramUploadDataCommonDTO.setIsLoadMaxCount("Y".equals(consultProgramUploadDataListForm.getIsLoadMaxCount())?true:false);
        consultProgramUploadDataCommonDTO.setFirstRow(consultProgramUploadDataListForm.getFirstRow());
        consultProgramUploadDataCommonDTO.setOrderBy(consultProgramUploadDataListForm.getOrderBy());
        consultProgramUploadDataCommonDTO.setDirection(consultProgramUploadDataListForm.getDirection());
        
        List resultList = consultProgramUploadDataListService.findList(consultProgramUploadDataCommonDTO,getUser(request));
        
        //Paging
        String totalCount = "";
        if(Integer.parseInt(consultProgramUploadDataListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = consultProgramUploadDataListService.findTotalCount(consultProgramUploadDataCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,consultProgramUploadDataListForm.getListId(),consultProgramUploadDataListForm.getCurrentPageId(), consultProgramUploadDataListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataListForm
     * @param request
     */
    private void delete(HttpServletRequest request, ConsultProgramUploadDataListForm consultProgramUploadDataListForm) throws Exception
    {
    	ConsultProgramUploadDataListService consultProgramUploadDataListService = (ConsultProgramUploadDataListService) getBean("consultProgramUploadDataListService");
        
    	String[] deleteRows = consultProgramUploadDataListForm.getDeleteRows();    // sheet 내역
        
        consultProgramUploadDataListService.delete(deleteRows);
        
        setAjaxStatus(request);
    }
}
