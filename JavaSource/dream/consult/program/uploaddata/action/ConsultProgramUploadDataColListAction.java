package dream.consult.program.uploaddata.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.ConsultAuthAction;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.form.ConsultProgramUploadDataColListForm;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataColListService;

/**
 * 컬럼 - List Action
 * 
 * @author youngjoo38
 * @version $Id: ConsultProgramUploadDataColListAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/consultProgramUploadDataColList" name="consultProgramUploadDataColListForm"
 *                input="/dream/consult/program/uploaddata/consultProgramUploadDataColList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="consultProgramUploadDataColList" path="/dream/consult/program/uploaddata/consultProgramUploadDataColList.jsp"
 *                        redirect="false"
 */
public class ConsultProgramUploadDataColListAction extends ConsultAuthAction
{
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    /** 삭제 */
    public static final int LIST_DELETE     = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        ConsultProgramUploadDataColListForm consultProgramUploadDataColListForm = (ConsultProgramUploadDataColListForm) form;
        
        switch (consultProgramUploadDataColListForm.getStrutsAction())
        {
            case ConsultProgramUploadDataColListAction.BASE_SET_HEADER:
                setHeader(request, response, consultProgramUploadDataColListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case ConsultProgramUploadDataColListAction.LIST_FIND:
                findList(request, response, consultProgramUploadDataColListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case ConsultProgramUploadDataColListAction.LIST_DELETE:
                deleteList(request, consultProgramUploadDataColListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case ConsultProgramUploadDataColListAction.BASE_GRID_EXPORT:
                findList(request, response, consultProgramUploadDataColListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("consultProgramUploadDataColList");
                break;
        }
        return returnActionForward;    
}
    private void setHeader(HttpServletRequest request, HttpServletResponse response, ConsultProgramUploadDataColListForm consultProgramUploadDataColListForm) throws IOException
    {
        super.setHeader(request, response, consultProgramUploadDataColListForm.getListId(), consultProgramUploadDataColListForm.getCurrentPageId()); 
    }
   
    /**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param consultProgramUploadDataColListForm
     */
    
    private void findList(HttpServletRequest request, HttpServletResponse response, ConsultProgramUploadDataColListForm consultProgramUploadDataColListForm, boolean excelExport) throws Exception
    {
        ConsultProgramUploadDataColListService consultProgramUploadDataColListService = (ConsultProgramUploadDataColListService) getBean("consultProgramUploadDataColListService");
        ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO = consultProgramUploadDataColListForm.getConsultProgramUploadDataColListDTO();
        ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = consultProgramUploadDataColListForm.getConsultProgramUploadDataCommonDTO();
      
        //Paging
        consultProgramUploadDataColListDTO.setIsLoadMaxCount("Y".equals(consultProgramUploadDataColListForm.getIsLoadMaxCount())?true:false);
        consultProgramUploadDataColListDTO.setFirstRow(consultProgramUploadDataColListForm.getFirstRow());
        consultProgramUploadDataColListDTO.setOrderBy(consultProgramUploadDataColListForm.getOrderBy());
        consultProgramUploadDataColListDTO.setDirection(consultProgramUploadDataColListForm.getDirection());
        
        User user = getUser(request);
        List resultList = consultProgramUploadDataColListService.findList(consultProgramUploadDataCommonDTO, consultProgramUploadDataColListDTO, user);
        
        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(consultProgramUploadDataColListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = consultProgramUploadDataColListService.findTotalCount(consultProgramUploadDataCommonDTO,consultProgramUploadDataColListDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,consultProgramUploadDataColListForm.getListId(),consultProgramUploadDataColListForm.getCurrentPageId(), consultProgramUploadDataColListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * DELETE LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param consultProgramUploadDataColListForm
     */
    private void deleteList(HttpServletRequest request, ConsultProgramUploadDataColListForm consultProgramUploadDataColListForm) throws Exception
    {
        ConsultProgramUploadDataColListService consultProgramUploadDataColListService = (ConsultProgramUploadDataColListService) getBean("consultProgramUploadDataColListService");
        String[] deleteRows = consultProgramUploadDataColListForm.getDeleteRows();
        
        User user = getUser(request);
        consultProgramUploadDataColListService.deleteList(deleteRows, user);
        setAjaxStatus(request);
    }
    
    
}