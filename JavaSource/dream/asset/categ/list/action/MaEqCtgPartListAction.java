package dream.asset.categ.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.categ.list.form.MaEqCtgPartListForm;
import dream.asset.categ.list.service.MaEqCtgPartListService;

/**
 * 설비종류별 부품 목록
 * @author  kim21017
 * @version $Id: MaEqCtgPartListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqCtgPartList" name="maEqCtgPartListForm"
 *                input="/dream/asset/categ/list/maEqCtgPartList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqCtgPartList" path="/dream/asset/categ/list/maEqCtgPartList.jsp"
 *                        redirect="false"
 */
public class MaEqCtgPartListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_CTG_PART_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_CTG_PART_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqCtgPartListForm maEqCtgPartListForm = (MaEqCtgPartListForm) form;
        
        switch (maEqCtgPartListForm.getStrutsAction())
        {
        
            case MaEqCtgPartListAction.EQ_CTG_PART_LIST_FIND:
                findPartList(request,response, maEqCtgPartListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqCtgPartListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqCtgPartListForm.getListId(), maEqCtgPartListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqCtgPartListAction.EQ_CTG_PART_LIST_DELETE:
            	deletePartList(request,maEqCtgPartListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqCtgPartListAction.BASE_GRID_EXPORT:
            	findPartList(request,response, maEqCtgPartListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqCtgPartList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqCtgPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqCtgPartListForm
     * @throws Exception
     */
    private void findPartList(HttpServletRequest request,HttpServletResponse response, MaEqCtgPartListForm maEqCtgPartListForm) throws Exception
    {
        MaEqCtgPartListService maEqCtgPartListService = (MaEqCtgPartListService) getBean("maEqCtgPartListService");
        
        String eqCtgId = maEqCtgPartListForm.getMaEqCatalogCommonDTO().getEqCtgId();
        
        List resultList = maEqCtgPartListService.findPartList(eqCtgId, getUser(request).getCompNo());
        super.makeJsonResult(resultList, request, response, maEqCtgPartListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqCtgPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqCtgPartListForm
     * @throws Exception
     */
    private void deletePartList(HttpServletRequest request, MaEqCtgPartListForm maEqCtgPartListForm) throws Exception
    {
    	MaEqCtgPartListService maEqCtgPartListService = (MaEqCtgPartListService) getBean("maEqCtgPartListService");
        
    	String[] deleteRows = maEqCtgPartListForm.getDeleteRows();
    
    	maEqCtgPartListService.deletePartList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}