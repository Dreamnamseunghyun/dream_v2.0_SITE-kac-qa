package dream.part.stk.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.form.MaPtStckChargListForm;
import dream.part.stk.service.MaPtStckChargListService;

/**
 * 예비품현재고 - 부품세부목록 action
 * @author  kim21017
 * @version $Id: MaPtStckChargListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maPtStckChargList" name="maPtStckChargListForm"
 *                input="/dream/part/stk/maPtStckChargList.jsp" scope="request"
 *                validate="false"
 */
public class MaPtStckChargListAction extends AuthAction
{
    /** 조회 */
    public static final int PTSTK_CHARG_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtStckChargListForm maPtStckChargListForm = (MaPtStckChargListForm) form;
        
        switch (maPtStckChargListForm.getStrutsAction())
        {
            case MaPtStckChargListAction.PTSTK_CHARG_LIST_FIND:
                findChargList(request, maPtStckChargListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtStckChargListAction.BASE_SET_HEADER:
                setHeader(request, response, maPtStckChargListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtStckChargListAction.BASE_GRID_EXPORT:
            	findChargList(request, maPtStckChargListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaPtStckChargListForm maPtStckChargListForm) throws IOException
    {
        super.setHeader(request, response, maPtStckChargListForm.getListId(), maPtStckChargListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaPtStckChargListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPtStckChargListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findChargList(HttpServletRequest request, MaPtStckChargListForm maPtStckChargListForm, HttpServletResponse response, boolean excelExport) throws IOException 
    {
    	MaPtStckChargListService maPtStckChargListService = (MaPtStckChargListService) getBean("maPtStckChargListService");        

    	MaPtStckCommonDTO maPtStckCommonDTO = maPtStckChargListForm.getMaPtStckCommonDTO();
    	maPtStckCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	maPtStckCommonDTO.setIsLoadMaxCount("Y".equals(maPtStckChargListForm.getIsLoadMaxCount())?true:false);
    	maPtStckCommonDTO.setFirstRow(maPtStckChargListForm.getFirstRow());
    	maPtStckCommonDTO.setOrderBy(maPtStckChargListForm.getOrderBy());
    	maPtStckCommonDTO.setDirection(maPtStckChargListForm.getDirection());
        
        //리스트를 조회한다.
        List resultList = maPtStckChargListService.findChargList(maPtStckCommonDTO, getUser(request));
 
        String totalCount = "";
        if(Integer.parseInt(maPtStckChargListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maPtStckChargListService.findTotalCount(maPtStckCommonDTO, getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,maPtStckChargListForm.getListId(),maPtStckChargListForm.getCurrentPageId(), maPtStckChargListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, maPtStckChargListForm.getListId());
    }
}
