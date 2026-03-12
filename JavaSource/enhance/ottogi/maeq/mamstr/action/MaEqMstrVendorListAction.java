package enhance.ottogi.maeq.mamstr.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;
import enhance.ottogi.maeq.mamstr.form.MaEqMstrVendorListForm;
import enhance.ottogi.maeq.mamstr.service.MaEqMstrVendorListService;

/**
 * 설비거래처 목록
 * @author  kim21017
 * @version $Id: MaEqMstrVendorListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrVendorList" name="maEqMstrVendorListForm"
 *                input="/enhance/ottogi/maeq/mamstr/maEqMstrVendorList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrVendorList" path="/enhance/ottogi/maeq/mamstr/maEqMstrVendorList.jsp"
 *                        redirect="false"
 */
public class MaEqMstrVendorListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_VENDOR_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_VENDOR_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrVendorListForm maEqMstrVendorListForm = (MaEqMstrVendorListForm) form;
        
        switch (maEqMstrVendorListForm.getStrutsAction())
        {
        
            case MaEqMstrVendorListAction.EQ_MSTR_VENDOR_LIST_FIND:
                findVendorList(request,response, maEqMstrVendorListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrVendorListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqMstrVendorListForm.getListId(), maEqMstrVendorListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrVendorListAction.EQ_MSTR_VENDOR_LIST_DELETE:
            	deleteVendorList(request,maEqMstrVendorListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrVendorListAction.BASE_GRID_EXPORT:
            	findVendorList(request,response, maEqMstrVendorListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqMstrVendorList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqMstrVendorListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrVendorListForm
     * @throws Exception
     */
    private void findVendorList(HttpServletRequest request,HttpServletResponse response, MaEqMstrVendorListForm maEqMstrVendorListForm) throws Exception
    {
        MaEqMstrVendorListService maEqMstrVendorListService = (MaEqMstrVendorListService) getBean("maEqMstrVendorListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrVendorListForm.getMaEqMstrCommonDTO();
        MaEqMstrVendorListDTO maEqMstrVendorListDTO = maEqMstrVendorListForm.getMaEqMstrVendorListDTO();
        
        List resultList = maEqMstrVendorListService.findVendorList(maEqMstrCommonDTO, maEqMstrVendorListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqMstrVendorListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqMstrVendorListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrVendorListForm
     * @throws Exception
     */
    private void deleteVendorList(HttpServletRequest request, MaEqMstrVendorListForm maEqMstrVendorListForm) throws Exception
    {
    	MaEqMstrVendorListService maEqMstrVendorListService = (MaEqMstrVendorListService) getBean("maEqMstrVendorListService");
        
    	String[] deleteRows = maEqMstrVendorListForm.getDeleteRows();
    
    	maEqMstrVendorListService.deleteVendorList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}