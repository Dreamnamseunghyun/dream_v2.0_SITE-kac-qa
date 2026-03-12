package enhance.ottogi.maeq.mamstr.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppListDTO;
import enhance.ottogi.maeq.mamstr.form.MaEqNotesAppListForm;
import enhance.ottogi.maeq.mamstr.service.MaEqNotesAppListService;

/**
 * 설비기안 목록
 * @author  kim21017
 * @version $Id: MaEqNotesAppListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqNotesAppList" name="maEqNotesAppListForm"
 *                input="/enhance/ottogi/maeq/mamstr/maEqNotesAppList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqNotesAppList" path="/enhance/ottogi/maeq/mamstr/maEqNotesAppList.jsp"
 *                        redirect="false"
 */
public class MaEqNotesAppListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_APP_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_APP_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqNotesAppListForm maEqNotesAppListForm = (MaEqNotesAppListForm) form;
        
        switch (maEqNotesAppListForm.getStrutsAction())
        {
        
            case MaEqNotesAppListAction.EQ_MSTR_APP_LIST_FIND:
                findEqAppList(request,response, maEqNotesAppListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqNotesAppListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqNotesAppListForm.getListId(), maEqNotesAppListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqNotesAppListAction.EQ_MSTR_APP_LIST_DELETE:
            	deleteEqAppList(request,maEqNotesAppListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqNotesAppListAction.BASE_GRID_EXPORT:
            	findEqAppList(request,response, maEqNotesAppListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqNotesAppList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqNotesAppListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqNotesAppListForm
     * @throws Exception
     */
    private void findEqAppList(HttpServletRequest request,HttpServletResponse response, MaEqNotesAppListForm maEqNotesAppListForm) throws Exception
    {
        MaEqNotesAppListService maEqNotesAppListService = (MaEqNotesAppListService) getBean("maEqNotesAppListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqNotesAppListForm.getMaEqMstrCommonDTO();
        MaEqNotesAppListDTO maEqNotesAppListDTO = maEqNotesAppListForm.getMaEqNotesAppListDTO();
        
        List resultList = maEqNotesAppListService.findEqAppList(maEqMstrCommonDTO,maEqNotesAppListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqNotesAppListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqNotesAppListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqNotesAppListForm
     * @throws Exception
     */
    private void deleteEqAppList(HttpServletRequest request, MaEqNotesAppListForm maEqNotesAppListForm) throws Exception
    {
    	MaEqNotesAppListService maEqNotesAppListService = (MaEqNotesAppListService) getBean("maEqNotesAppListService");
        
    	String[] deleteRows = maEqNotesAppListForm.getDeleteRows();
    
    	maEqNotesAppListService.deleteEqAppList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}