package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrPartListDTO;
import dream.asset.list.form.MaEqMstrPartListForm;
import dream.asset.list.service.MaEqMstrPartListService;

/**
 * 구성자재 목록
 * @author  kim21017
 * @version $Id: MaEqMstrPartListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrPartList" name="maEqMstrPartListForm"
 *                input="/dream/asset/list/maEqMstrPartList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrPartList" path="/dream/asset/list/maEqMstrPartList.jsp"
 *                        redirect="false"
 */
public class MaEqMstrPartListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_PART_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_PART_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrPartListForm maEqMstrPartListForm = (MaEqMstrPartListForm) form;
        
        switch (maEqMstrPartListForm.getStrutsAction())
        {
        
            case MaEqMstrPartListAction.EQ_MSTR_PART_LIST_FIND:
                findPartList(request,response, maEqMstrPartListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrPartListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqMstrPartListForm.getListId(), maEqMstrPartListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrPartListAction.EQ_MSTR_PART_LIST_DELETE:
            	deletePartList(request,maEqMstrPartListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrPartListAction.BASE_GRID_EXPORT:
            	findPartList(request,response, maEqMstrPartListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqMstrPartList");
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
     * @param maEqMstrPartListForm
     * @throws Exception
     */
    private void findPartList(HttpServletRequest request,HttpServletResponse response, MaEqMstrPartListForm maEqMstrPartListForm) throws Exception
    {
        MaEqMstrPartListService maEqMstrPartListService = (MaEqMstrPartListService) getBean("maEqMstrPartListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrPartListForm.getMaEqMstrCommonDTO();
        MaEqMstrPartListDTO maEqMtrPartListDTO = maEqMstrPartListForm.getMaEqMstrPartListDTO();
        
        List resultList = maEqMstrPartListService.findPartList(maEqMstrCommonDTO, maEqMtrPartListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqMstrPartListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqMstrPartListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrPartListForm
     * @throws Exception
     */
    private void deletePartList(HttpServletRequest request, MaEqMstrPartListForm maEqMstrPartListForm) throws Exception
    {
    	MaEqMstrPartListService maEqMstrPartListService = (MaEqMstrPartListService) getBean("maEqMstrPartListService");
        
    	String[] deleteRows = maEqMstrPartListForm.getDeleteRows();
    
    	maEqMstrPartListService.deletePartList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}