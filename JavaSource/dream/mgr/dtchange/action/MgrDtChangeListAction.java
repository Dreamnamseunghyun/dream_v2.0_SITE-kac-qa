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
import dream.mgr.dtchange.form.MgrDtChangeListForm;
import dream.mgr.dtchange.service.MgrDtChangeListService;

/**
 * Audit Trail  Action
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @struts:action path="/mgrDtChangeList" name="mgrDtChangeListForm"
 *                input="/dream/mgr/dtchange/mgrDtChangeList.jsp" scope="request"
 *                validate="false"
 */
public class MgrDtChangeListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MgrDtChangeListForm mgrDtChangeListForm = (MgrDtChangeListForm) form;
        
        switch (mgrDtChangeListForm.getStrutsAction())
        {
            case MgrDtChangeListAction.LIST_FIND:
            	findList(request, mgrDtChangeListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrDtChangeListAction.BASE_SET_HEADER:
                setHeader(request, response, mgrDtChangeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrDtChangeListAction.BASE_GRID_EXPORT:
            	findList(request, mgrDtChangeListForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MgrDtChangeListForm mgrDtChangeListForm) throws IOException
    {
        super.setHeader(request, response, mgrDtChangeListForm.getListId(),mgrDtChangeListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param request
     * @param mgrDtChangeListForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MgrDtChangeListForm mgrDtChangeListForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	MgrDtChangeListService mgrDtChangeListService = (MgrDtChangeListService) getBean("mgrDtChangeListService");        

    	MgrDtChangeCommonDTO mgrDtChangeCommonDTO = mgrDtChangeListForm.getMgrDtChangeCommonDTO();
    	
    	//Paging
        mgrDtChangeCommonDTO.setIsLoadMaxCount("Y".equals(mgrDtChangeListForm.getIsLoadMaxCount())?true:false);
        mgrDtChangeCommonDTO.setFirstRow(mgrDtChangeListForm.getFirstRow());
        mgrDtChangeCommonDTO.setOrderBy(mgrDtChangeListForm.getOrderBy());
        mgrDtChangeCommonDTO.setDirection(mgrDtChangeListForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = mgrDtChangeListService.findList(mgrDtChangeCommonDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(mgrDtChangeListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = mgrDtChangeListService.findTotalCount(mgrDtChangeCommonDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,mgrDtChangeListForm.getListId(),mgrDtChangeListForm.getCurrentPageId(), mgrDtChangeListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
