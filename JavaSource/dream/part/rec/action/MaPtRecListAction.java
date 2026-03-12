package dream.part.rec.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.rec.dto.MaPtRecCommonDTO;
import dream.part.rec.form.MaPtRecListForm;
import dream.part.rec.service.MaPtRecListService;

/**
 * 구매입고 - 목록 action
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maPtRecList" name="maPtRecListForm"
 *                input="/dream/part/rec/maPtRecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtRecList" path="/dream/part/rec/maPtRecList.jsp"
 *                        redirect="false"
 */
public class MaPtRecListAction extends AuthAction
{
    /** 조회 */
    public static final int PTREC_LIST_FIND     = 1001;
    /** 삭제 */
    public static final int PTREC_LIST_DELETE   = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtRecListForm maPtRecListForm = (MaPtRecListForm) form;
        
        switch (maPtRecListForm.getStrutsAction())
        {
            case MaPtRecListAction.PTREC_LIST_FIND:
            	findPtRecList(request, maPtRecListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtRecListAction.BASE_SET_HEADER:
                setHeader(request, response, maPtRecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtRecListAction.PTREC_LIST_DELETE:
            	deletePtRec(request, maPtRecListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaPtRecListAction.BASE_GRID_EXPORT:
            	findPtRecList(request, maPtRecListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maPtRecList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaPtRecListForm maPtRecListForm) throws IOException
    {
        super.setHeader(request, response, maPtRecListForm.getListId(), maPtRecListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maPtRecListForm
     * @throws Exception
     */
    private void findPtRecList(HttpServletRequest request, MaPtRecListForm maPtRecListForm, HttpServletResponse response,boolean excelExport) throws IOException
    {
    	MaPtRecListService maPtRecListService = (MaPtRecListService) getBean("maPtRecListService");        

    	MaPtRecCommonDTO maPtRecCommonDTO = maPtRecListForm.getMaPtRecCommonDTO();
    	maPtRecCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	maPtRecCommonDTO.setIsLoadMaxCount("Y".equals(maPtRecListForm.getIsLoadMaxCount())?true:false);
        maPtRecCommonDTO.setFirstRow(maPtRecListForm.getFirstRow());
        maPtRecCommonDTO.setOrderBy(maPtRecListForm.getOrderBy());
        maPtRecCommonDTO.setDirection(maPtRecListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = maPtRecListService.findList(maPtRecCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(maPtRecListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maPtRecListService.findTotalCount(maPtRecCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,maPtRecListForm.getListId(),maPtRecListForm.getCurrentPageId(), maPtRecListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    /**
     * delete
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecListForm
     * @param request
     */
    private void deletePtRec(HttpServletRequest request, MaPtRecListForm maPtRecListForm) throws Exception
    {
    	MaPtRecListService maPtRecListService = (MaPtRecListService) getBean("maPtRecListService");
    	String[] deleteRows = maPtRecListForm.getDeleteRows();    // sheet 내역
        
        maPtRecListService.deleteList(getUser(request).getCompNo(), deleteRows);
        
        setAjaxStatus(request);
    }
}
