package enhance.dymos.mamolds.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;
import enhance.dymos.mamolds.form.MaMoldsListForm;
import enhance.dymos.mamolds.service.MaMoldsListService;

/**
 * 금형관리 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maMoldsList" name="maMoldsListForm"
 *                input="/enhance/dymos/mamolds/maMoldsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMoldsList" path="/enhance/dymos/mamolds/maMoldsList.jsp"
 *                        redirect="false"
 */
public class MaMoldsListAction extends AuthAction
{
    /** 조회 */
    public static final int MOLDS_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaMoldsListForm maMoldsListForm = (MaMoldsListForm) form;
        
        switch (maMoldsListForm.getStrutsAction())
        {
            case MaMoldsListAction.BASE_SET_HEADER:
                setHeader(request, response, maMoldsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaMoldsListAction.MOLDS_LIST_FIND:
                findList(request, response, maMoldsListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;  
            case MaMoldsListAction.BASE_GRID_EXPORT:
            	findList(request, response, maMoldsListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maMoldsList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaMoldsListForm maMoldsListForm) throws IOException
    {
        super.setHeader(request, response, maMoldsListForm.getListId(), maMoldsListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maMoldsListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaMoldsListForm maMoldsListForm,boolean excelExport) throws IOException
    {
    	MaMoldsListService maMoldsListService = (MaMoldsListService) getBean("maMoldsListService");        

    	MaMoldsCommonDTO maMoldsCommonDTO = maMoldsListForm.getMaMoldsCommonDTO();
    	// 로긴 comp_no 를 셋팅한다.
    	maMoldsCommonDTO.setCompNo((getUser(request).getCompNo()));
    	
    	maMoldsCommonDTO.setIsLoadMaxCount("Y".equals(maMoldsListForm.getIsLoadMaxCount())?true:false);
        maMoldsCommonDTO.setFirstRow(maMoldsListForm.getFirstRow());
        maMoldsCommonDTO.setOrderBy(maMoldsListForm.getOrderBy());
        maMoldsCommonDTO.setDirection(maMoldsListForm.getDirection());
        
        //리스트를 조회한다.
        List resultList = maMoldsListService.findList(maMoldsCommonDTO,getUser(request));

        String totalCount = "";
        if(Integer.parseInt(maMoldsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maMoldsListService.findTotalCount(maMoldsCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,maMoldsListForm.getListId(),maMoldsListForm.getCurrentPageId(), maMoldsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
}
