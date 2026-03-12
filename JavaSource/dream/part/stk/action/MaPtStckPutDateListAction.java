package dream.part.stk.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.MaPtStckPutDateListDTO;
import dream.part.stk.form.MaPtStckPutDateListForm;
import dream.part.stk.service.MaPtStckPutDateListService;

/**
 * 
 * @author  euna0207
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maPtStckPutDateList" name="maPtStckPutDateListForm"
 *                input="/dream/part/stk/maPtStckPutDateList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtStckPutDateList" path="/dream/part/stk/maPtStckPutDateList.jsp"
 *                        redirect="false"
 */
public class MaPtStckPutDateListAction extends AuthAction
{
    /** 조회 */
    public static final int PtStkDate_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtStckPutDateListForm maPtStckPutDateListForm = (MaPtStckPutDateListForm) form;
        
        switch (maPtStckPutDateListForm.getStrutsAction())
        {
            case MaPtStckPutDateListAction.PtStkDate_LIST_FIND:
            	findStkList(request, maPtStckPutDateListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtStckPutDateListAction.BASE_SET_HEADER:
                setHeader(request, response, maPtStckPutDateListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtStckPutDateListAction.BASE_GRID_EXPORT:
            	findStkList(request, maPtStckPutDateListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maPtStckPutDateList");
                break;
        }

        return returnActionForward;
    }

   

	private void setHeader(HttpServletRequest request, HttpServletResponse response, MaPtStckPutDateListForm maPtStckPutDateListForm) throws IOException
    {
        super.setHeader(request, response, maPtStckPutDateListForm.getListId(), maPtStckPutDateListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  euna0207
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maPtStckPutDateListAction
     * @throws ServiceException 
     * @throws Exception
     */
    private void findStkList(HttpServletRequest request, MaPtStckPutDateListForm maPtStckPutDateListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	MaPtStckPutDateListService maPtStckPutDateListService = (MaPtStckPutDateListService) getBean("maPtStckPutDateListService");        

    	MaPtStckPutDateListDTO maPtStckPutDateListDTO = maPtStckPutDateListForm.getMaPtStckPutDateListDTO();
    	MaPtStckDetailDTO maPtStckDetailDTO=maPtStckPutDateListForm.getMaPtStckDetailDTO();
    	
    	maPtStckPutDateListDTO.setPartId(maPtStckPutDateListForm.getMaPtStckCommonDTO().getPartId());
    	maPtStckPutDateListDTO.setCompNo(getUser(request).getCompNo());
    	

    	maPtStckPutDateListDTO.setIsLoadMaxCount("Y".equals(maPtStckPutDateListForm.getIsLoadMaxCount())?true:false);
        maPtStckPutDateListDTO.setFirstRow(maPtStckPutDateListForm.getFirstRow());
        maPtStckPutDateListDTO.setOrderBy(maPtStckPutDateListForm.getOrderBy());
        maPtStckPutDateListDTO.setDirection(maPtStckPutDateListForm.getDirection());
        
        //List find
        List resultList = maPtStckPutDateListService.findRecList(maPtStckPutDateListDTO,maPtStckDetailDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(maPtStckPutDateListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maPtStckPutDateListService.findTotalCount(maPtStckPutDateListDTO,maPtStckDetailDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,maPtStckPutDateListForm.getListId(),maPtStckPutDateListForm.getCurrentPageId(), maPtStckPutDateListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
}
