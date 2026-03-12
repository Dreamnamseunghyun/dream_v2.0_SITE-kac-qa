package enhance.kac.bd.mng.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.form.KacBdEquipListForm;
import enhance.kac.bd.mng.service.KacBdEquipListService;

/**
 * 예방설비 목록
 * @author  kim21017
 * @version $Id: KacBdEquipListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/kacBdEquipList" name="kacBdEquipListForm"
 *                input="/enhance/kac/bd/mng/kacBdEquipList.jsp" scope="request"
 *                validate="false"
 */
public class KacBdEquipListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BD_EQ_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int BD_EQ_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdEquipListForm kacBdEquipListForm = (KacBdEquipListForm) form;
        
        switch (kacBdEquipListForm.getStrutsAction())
        {
        
            case KacBdEquipListAction.BD_EQ_LIST_FIND:
                findEqList(request,response, kacBdEquipListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdEquipListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, kacBdEquipListForm.getListId(), kacBdEquipListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdEquipListAction.BD_EQ_LIST_DELETE:
            	deleteEqList(request,kacBdEquipListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacBdEquipListAction.BASE_GRID_EXPORT:
            	findEqList(request,response, kacBdEquipListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: KacBdEquipListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param kacBdEquipListForm
     * @throws Exception
     */
    private void findEqList(HttpServletRequest request,HttpServletResponse response, KacBdEquipListForm kacBdEquipListForm) throws Exception
    {
        KacBdEquipListService kacBdEquipListService = (KacBdEquipListService) getBean("kacBdEquipListService");
        KacBdCommonDTO kacBdCommonDTO = kacBdEquipListForm.getKacBdCommonDTO();
        
        List resultList = kacBdEquipListService.findEqList(kacBdCommonDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, kacBdEquipListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: KacBdEquipListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param kacBdEquipListForm
     * @throws Exception
     */
    private void deleteEqList(HttpServletRequest request, KacBdEquipListForm kacBdEquipListForm) throws Exception
    {
    	KacBdEquipListService kacBdEquipListService = (KacBdEquipListService) getBean("kacBdEquipListService");
        
    	String[] deleteRows = kacBdEquipListForm.getDeleteRows();
    
    	kacBdEquipListService.deleteEqList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}