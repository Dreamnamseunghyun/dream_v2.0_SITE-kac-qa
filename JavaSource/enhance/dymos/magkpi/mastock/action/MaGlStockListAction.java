package enhance.dymos.magkpi.mastock.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.magkpi.mastock.dto.MaGlStockCommonDTO;
import enhance.dymos.magkpi.mastock.form.MaGlStockListForm;
import enhance.dymos.magkpi.mastock.service.MaGlStockListService;

/**
 * 공장별현재고 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maGlStockList" name="maGlStockListForm"
 *                input="/enhance/dymos/magkpi/mastock/maGlStockList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maGlStockList" path="/enhance/dymos/magkpi/mastock/maGlStockList.jsp"
 *                        redirect="false"
 */
public class MaGlStockListAction extends AuthAction
{
    /** 조회 */
    public static final int GLSTOCK_LIST_FIND   = 1001;
    /** 삭제 */
    public static final int GLSTOCK_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaGlStockListForm maGlStockListForm = (MaGlStockListForm) form;
        
        switch (maGlStockListForm.getStrutsAction())
        {
            case MaGlStockListAction.BASE_SET_HEADER:
                setHeader(request, response, maGlStockListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaGlStockListAction.GLSTOCK_LIST_FIND:
                findList(request, response, maGlStockListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case MaGlStockListAction.BASE_GRID_EXPORT:
            	findList(request, response, maGlStockListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maGlStockList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaGlStockListForm maGlStockListForm) throws IOException
    {
        super.setHeader(request, response, maGlStockListForm.getListId(), maGlStockListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maGlStockListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaGlStockListForm maGlStockListForm)  throws IOException
    {
    	MaGlStockListService maGlStockListService = (MaGlStockListService) getBean("maGlStockListService");        

    	MaGlStockCommonDTO maGlStockCommonDTO = maGlStockListForm.getMaGlStockCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	maGlStockCommonDTO.setCompNo((getUser(request).getCompNo()));

        //리스트를 조회한다.
        List resultList = maGlStockListService.findGlStockList(maGlStockCommonDTO, getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maGlStockListForm.getListId());
    }
    
}
