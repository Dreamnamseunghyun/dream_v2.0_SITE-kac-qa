package dream.mgr.mngpt.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.mngpt.dto.MgrMngPtCommonDTO;
import dream.mgr.mngpt.form.MgrMngPtListForm;
import dream.mgr.mngpt.service.MgrMngPtListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/mgrMngPtList" name="mgrMngPtListForm"
 *                input="/dream/mgr/mngpt/mgrMngPtList.jsp" scope="request"
 *                validate="false"
 */
public class MgrMngPtListAction extends AuthAction
{
    public static final int MNGPT_ORI_FIND 	    = 1001;
    public static final int MNGPT_COPY_FIND	    = 1002;
    public static final int MNGPT_COPY_MOVE     = 1003;
    public static final int MNGPT_COPY_DELETE   = 1004;
    public static final int MNGPT_COPY_DROP     = 1005;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MgrMngPtListForm mgrMngPtListForm=(MgrMngPtListForm) form;
        
        switch (mgrMngPtListForm.getStrutsAction())
        {
            case MgrMngPtListAction.MNGPT_ORI_FIND:
            	findOriList(request, mgrMngPtListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrMngPtListAction.MNGPT_COPY_FIND:
                findCopyList(request, mgrMngPtListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrMngPtListAction.BASE_SET_HEADER:
                setHeader(request, response, mgrMngPtListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrMngPtListAction.BASE_GRID_EXPORT:
            	findOriList(request, mgrMngPtListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case MgrMngPtListAction.MNGPT_COPY_MOVE:
                moveDataList(request, mgrMngPtListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MgrMngPtListAction.MNGPT_COPY_DELETE:
                deleteDataList(request, mgrMngPtListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MgrMngPtListAction.MNGPT_COPY_DROP:
                dropTableList(request, mgrMngPtListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MgrMngPtListForm mgrMngPtListForm) throws IOException
    {
        super.setHeader(request, response, mgrMngPtListForm.getListId(), mgrMngPtListForm.getCurrentPageId()); 
    }
    
    private void findOriList(HttpServletRequest request, MgrMngPtListForm mgrMngPtListForm, HttpServletResponse response,boolean excelExport) throws Exception
    {
    	MgrMngPtListService mgrMngPtListService = (MgrMngPtListService) getBean("mgrMngPtListService");        

    	MgrMngPtCommonDTO mgrMngPtCommonDTO = mgrMngPtListForm.getMgrMngPtCommonDTO();
    	mgrMngPtCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        List resultList = mgrMngPtListService.findOriList(mgrMngPtCommonDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, mgrMngPtListForm.getListId());
    }

    private void findCopyList(HttpServletRequest request, MgrMngPtListForm mgrMngPtListForm, HttpServletResponse response,boolean excelExport) throws Exception
    {
        MgrMngPtListService mgrMngPtListService = (MgrMngPtListService) getBean("mgrMngPtListService");        
        MgrMngPtCommonDTO mgrMngPtCommonDTO = mgrMngPtListForm.getMgrMngPtCommonDTO();

        List resultList = mgrMngPtListService.findCopyList(mgrMngPtCommonDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, mgrMngPtListForm.getListId());
    }
    
    private void moveDataList(HttpServletRequest request, MgrMngPtListForm mgrMngPtListForm) throws Exception
    {
        MgrMngPtListService mgrMngPtListService = (MgrMngPtListService) getBean("mgrMngPtListService");        
        MgrMngPtCommonDTO mgrMngPtCommonDTO = mgrMngPtListForm.getMgrMngPtCommonDTO();

        mgrMngPtListService.moveDataList(mgrMngPtCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void deleteDataList(HttpServletRequest request, MgrMngPtListForm mgrMngPtListForm) throws Exception
    {
        MgrMngPtListService mgrMngPtListService = (MgrMngPtListService) getBean("mgrMngPtListService");        
        MgrMngPtCommonDTO mgrMngPtCommonDTO = mgrMngPtListForm.getMgrMngPtCommonDTO();

        mgrMngPtListService.deleteDataList(mgrMngPtCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void dropTableList(HttpServletRequest request, MgrMngPtListForm mgrMngPtListForm) throws Exception
    {
        MgrMngPtListService mgrMngPtListService = (MgrMngPtListService) getBean("mgrMngPtListService");        
        MgrMngPtCommonDTO mgrMngPtCommonDTO = mgrMngPtListForm.getMgrMngPtCommonDTO();

        mgrMngPtListService.dropTableList(mgrMngPtCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
