package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrMoldProdListDTO;
import dream.asset.list.form.MaEqMstrMoldProdListForm;
import dream.asset.list.service.MaEqMstrMoldProdListService;

/**
 * 구성자재 목록
 * @author  kim21017
 * @version $Id: MaEqMstrPartListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrMoldProdList" name="maEqMstrMoldProdListForm"
 *                input="/dream/asset/list/maEqMstrMoldProdList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrMoldProdList" path="/dream/asset/list/maEqMstrMoldProdList.jsp"
 *                        redirect="false"
 */
public class MaEqMstrMoldProdListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_MOLDPROD_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_MOLDPROD_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrMoldProdListForm maEqMstrMoldProdListForm = (MaEqMstrMoldProdListForm) form;
        
        switch (maEqMstrMoldProdListForm.getStrutsAction())
        {
        
            case MaEqMstrMoldProdListAction.EQ_MSTR_MOLDPROD_LIST_FIND:
                findMoldProdList(request,response, maEqMstrMoldProdListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrMoldProdListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqMstrMoldProdListForm.getListId(), maEqMstrMoldProdListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrMoldProdListAction.EQ_MSTR_MOLDPROD_LIST_DELETE:
            	deleteMoldProdList(request,maEqMstrMoldProdListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrMoldProdListAction.BASE_GRID_EXPORT:
            	findMoldProdList(request,response, maEqMstrMoldProdListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqMstrMoldProdList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqMstrPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrMoldProdListForm
     * @throws Exception
     */
    private void findMoldProdList(HttpServletRequest request,HttpServletResponse response, MaEqMstrMoldProdListForm maEqMstrMoldProdListForm) throws Exception
    {
        MaEqMstrMoldProdListService maEqMstrMoldProdListService = (MaEqMstrMoldProdListService) getBean("maEqMstrMoldProdListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrMoldProdListForm.getMaEqMstrCommonDTO();
        MaEqMstrMoldProdListDTO maEqMtrPartListDTO = maEqMstrMoldProdListForm.getMaEqMstrMoldProdListDTO();
        
        List resultList = maEqMstrMoldProdListService.findMoldProdList(maEqMstrCommonDTO, maEqMtrPartListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqMstrMoldProdListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqMstrPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrMoldProdListForm
     * @throws Exception
     */
    private void deleteMoldProdList(HttpServletRequest request, MaEqMstrMoldProdListForm maEqMstrMoldProdListForm) throws Exception
    {
    	MaEqMstrMoldProdListService maEqMstrMoldProdListService = (MaEqMstrMoldProdListService) getBean("maEqMstrMoldProdListService");
        
    	String[] deleteRows = maEqMstrMoldProdListForm.getDeleteRows();
    
    	maEqMstrMoldProdListService.deleteMoldProdList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}