package dream.mgr.dtchange.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;
import dream.mgr.dtchange.form.MgrDtChangeHistListForm;
import dream.mgr.dtchange.service.MgrDtChangeHistListService;

/**
 * Audit Trail Hist Page - List Action
 * 
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @struts:action path="/mgrDtChangeHistList" name="mgrDtChangeHistListForm"
 *                input="/dream/mgr/dtchange/mgrDtChangeHistList.jsp" scope="request"
 *                validate="false"
 */
public class MgrDtChangeHistListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MgrDtChangeHistListForm mgrDtChangeHistListForm = (MgrDtChangeHistListForm) form;
        
        switch (mgrDtChangeHistListForm.getStrutsAction())
        {
            case MgrDtChangeHistListAction.BASE_SET_HEADER:
                setHeader(request, response, mgrDtChangeHistListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrDtChangeHistListAction.LIST_FIND:
                findList(request, response, mgrDtChangeHistListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MgrDtChangeHistListAction.BASE_GRID_EXPORT:
                findList(request, response, mgrDtChangeHistListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;    
}
    private void setHeader(HttpServletRequest request, HttpServletResponse response, MgrDtChangeHistListForm mgrDtChangeHistListForm) throws IOException
    {
        super.setHeader(request, response, mgrDtChangeHistListForm.getListId(), mgrDtChangeHistListForm.getCurrentPageId()); 
    }
   
    /**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param mgrDtChangeHistListForm
     */
    
    private void findList(HttpServletRequest request, HttpServletResponse response, MgrDtChangeHistListForm mgrDtChangeHistListForm, boolean excelExport) throws Exception
    {
        MgrDtChangeHistListService mgrDtChangeHistListService = (MgrDtChangeHistListService) getBean("mgrDtChangeHistListService");
        MgrDtChangeHistListDTO mgrDtChangeHistListDTO = mgrDtChangeHistListForm.getMgrDtChangeHistListDTO();
        MgrDtChangeCommonDTO mgrDtChangeCommonDTO = mgrDtChangeHistListForm.getMgrDtChangeCommonDTO();
      
        //Paging
        mgrDtChangeCommonDTO.setIsLoadMaxCount("Y".equals(mgrDtChangeHistListForm.getIsLoadMaxCount())?true:false);
        mgrDtChangeCommonDTO.setFirstRow(mgrDtChangeHistListForm.getFirstRow());
        mgrDtChangeCommonDTO.setOrderBy(mgrDtChangeHistListForm.getOrderBy());
        mgrDtChangeCommonDTO.setDirection(mgrDtChangeHistListForm.getDirection());
        
        User user = getUser(request);
        List resultList = mgrDtChangeHistListService.findList(mgrDtChangeCommonDTO, mgrDtChangeHistListDTO, user);
        
        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(mgrDtChangeHistListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = mgrDtChangeHistListService.findTotalCount(mgrDtChangeCommonDTO,mgrDtChangeHistListDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,mgrDtChangeHistListForm.getListId(),mgrDtChangeHistListForm.getCurrentPageId(), mgrDtChangeHistListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
}