package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMachMstrFunCheckListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.form.MaEqMachMstrFunCheckListForm;
import dream.asset.list.service.MaEqMachMstrFunCheckListService;

/**
 * 성능확인점검 목록
 * @author  euna0207
 * @version $Id: MaEqMachMstrFunCheckListAction.java,v 1.0 2015/12/04 09:09:30 euna0207 Exp $
 * @since   1.0
 * @struts:action path="/maEqMachMstrFunCheckList" name="maEqMachMstrFunCheckListForm"
 *                input="/dream/asset/list/maEqMachMstrFunCheckList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMachMstrFunCheckList" path="/dream/asset/list/maEqMachMstrFunCheckList.jsp"
 *                        redirect="false"
 */
public class MaEqMachMstrFunCheckListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int FUNCHECK_LIST_FIND 		= 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMachMstrFunCheckListForm maEqMachMstrFunCheckListForm = (MaEqMachMstrFunCheckListForm) form;
        
        switch (maEqMachMstrFunCheckListForm.getStrutsAction())
        {
            case MaEqMachMstrFunCheckListAction.FUNCHECK_LIST_FIND:
            	findCheckList(request,response, maEqMachMstrFunCheckListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMachMstrFunCheckListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqMachMstrFunCheckListForm.getListId(), maEqMachMstrFunCheckListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMachMstrFunCheckListAction.BASE_GRID_EXPORT:
            	findCheckList(request,response, maEqMachMstrFunCheckListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqMachMstrFunCheckList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  euna0207
     * @version $Id: MaEqMachMstrFunCheckListAction.java,v 1.0 2015/12/02 09:10:21 euna0207 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMachMstrFunCheckListForm
     * @throws Exception
     */
    private void findCheckList(HttpServletRequest request,HttpServletResponse response, MaEqMachMstrFunCheckListForm maEqMachMstrFunCheckListForm) throws Exception
    {
        MaEqMachMstrFunCheckListService maEqMachMstrFunCheckListService = (MaEqMachMstrFunCheckListService) getBean("maEqMachMstrFunCheckListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMachMstrFunCheckListForm.getMaEqMstrCommonDTO();
        MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO = maEqMachMstrFunCheckListForm.getMaEqMachMstrFunCheckListDTO();
        
        List resultList = maEqMachMstrFunCheckListService.findCheckList(maEqMstrCommonDTO, maEqMachMstrFunCheckListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqMachMstrFunCheckListForm.getListId());
    }
    
}