package dream.part.pur.req.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.pur.req.dto.MaPtReqCommonDTO;
import dream.part.pur.req.form.MaPtPurReqListForm;
import dream.part.pur.req.service.MaPtPurReqListService;

/**
 * 부품수리 - 목록 action
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maPtPurReqList" name="maPtPurReqListForm"
 *                input="/dream/part/pur/req/maPtPurReqList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtPurReqList" path="/dream/part/pur/req/maPtPurReqList.jsp"
 *                        redirect="false"
 */
public class MaPtPurReqListAction extends AuthAction
{
    /** 조회 */
    public static final int PTREQ_LIST_FIND     = 1001;
    /** 삭제 */
    public static final int PTREQ_LIST_DELETE   = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtPurReqListForm maPtPurReqListForm = (MaPtPurReqListForm) form;
        
        switch (maPtPurReqListForm.getStrutsAction())
        {
            case MaPtPurReqListAction.BASE_SET_HEADER:
                setHeader(request, response, maPtPurReqListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtPurReqListAction.PTREQ_LIST_FIND:
            	findPtReqList(request, maPtPurReqListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtPurReqListAction.PTREQ_LIST_DELETE:
            	deletePtReq(request, maPtPurReqListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaPtPurReqListAction.BASE_GRID_EXPORT:
                findPtReqList(request, maPtPurReqListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maPtPurReqList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaPtPurReqListForm maPtPurReqListForm) throws IOException
    {
        super.setHeader(request, response, maPtPurReqListForm.getListId(), maPtPurReqListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maPtPurReqListForm
     * @throws Exception
     */
    private void findPtReqList(HttpServletRequest request, MaPtPurReqListForm maPtPurReqListForm, HttpServletResponse response,boolean excelExport) throws IOException
    {
    	MaPtPurReqListService maPtPurReqListService = (MaPtPurReqListService) getBean("maPtPurReqListService");        

    	MaPtReqCommonDTO maPtReqCommonDTO = maPtPurReqListForm.getMaPtReqCommonDTO();
    	maPtReqCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	
    	maPtReqCommonDTO.setIsLoadMaxCount("Y".equals(maPtPurReqListForm.getIsLoadMaxCount())?true:false);
        maPtReqCommonDTO.setFirstRow(maPtPurReqListForm.getFirstRow());
        maPtReqCommonDTO.setOrderBy(maPtPurReqListForm.getOrderBy());
        maPtReqCommonDTO.setDirection(maPtPurReqListForm.getDirection());
        
        //리스트를 조회한다.
        List resultList = maPtPurReqListService.findList(maPtReqCommonDTO,getUser(request));
        String totalCount = "";
        if(Integer.parseInt(maPtPurReqListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maPtPurReqListService.findTotalCount(maPtReqCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,maPtPurReqListForm.getListId(),maPtPurReqListForm.getCurrentPageId(), maPtPurReqListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    /**
     * delete
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqListForm
     * @param request
     */
    private void deletePtReq(HttpServletRequest request, MaPtPurReqListForm maPtPurReqListForm) throws Exception
    {
    	MaPtPurReqListService maPtPurReqListService = (MaPtPurReqListService) getBean("maPtPurReqListService");
    	String[] deleteRows = maPtPurReqListForm.getDeleteRows();    // sheet 내역
        
        maPtPurReqListService.deleteList(getUser(request).getCompNo(), deleteRows);
        
        setAjaxStatus(request);
    }
}
