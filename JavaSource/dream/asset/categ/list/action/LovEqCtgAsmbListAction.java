package dream.asset.categ.list.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.categ.list.dto.LovEqCtgAsmbListDTO;
import dream.asset.categ.list.form.LovEqCtgAsmbListForm;
import dream.asset.categ.list.service.LovEqCtgAsmbListService;

/**
 * 설비종류작업부위 팝업
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovEqCtgAsmbList" name="lovEqCtgAsmbListForm"
 *                input="/dream/asset/categ/list/lovEqCtgAsmbList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="lovEqCtgAsmbPopup" path="/dream/asset/categ/list/lovEqCtgAsmbPopup.jsp"
 *                        redirect="false"
 */
public class LovEqCtgAsmbListAction extends AuthAction
{
    public static final int LOV_EQCTGASMB_DEFAULT 	= 1001;
    public static final int LOV_EQCTGASMB_FIND      = 1002;
    
    public static final int LOV_EQCTGASMB_AC_FIND      = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEqCtgAsmbListForm lovEqCtgAsmbListForm = (LovEqCtgAsmbListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEqCtgAsmbListForm.getStrutsAction())
        {
            case LovEqCtgAsmbListAction.LOV_EQCTGASMB_DEFAULT :
                returnActionForward = mapping.findForward("lovEqCtgAsmbPopup");
                break;
            case LovEqCtgAsmbListAction.LOV_EQCTGASMB_FIND :
                findEqCtgAsmbList(request, lovEqCtgAsmbListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEqCtgAsmbListAction.LOV_EQCTGASMB_AC_FIND :
                findEqCtgAsmbACList(request, lovEqCtgAsmbListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEqCtgAsmbListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEqCtgAsmbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEqCtgAsmbListForm lovEqCtgAsmbListForm) throws IOException
    {
        super.setHeader(request, response, lovEqCtgAsmbListForm.getListId(),lovEqCtgAsmbListForm.getCurrentPageId()); 
    }

    /**
     * TAEQCTGASMB 를 검색한다.
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param lovEqCtgAsmbListForm
     */
    private void findEqCtgAsmbList(HttpServletRequest request,
            LovEqCtgAsmbListForm lovEqCtgAsmbListForm,HttpServletResponse response) throws IOException
    {
        LovEqCtgAsmbListService lovEqCtgAsmbListService = (LovEqCtgAsmbListService)getBean("lovEqCtgAsmbListService");
        
        LovEqCtgAsmbListDTO lovEqCtgAsmbListDTO = lovEqCtgAsmbListForm.getLovEqCtgAsmbListDTO();
        List resultList = lovEqCtgAsmbListService.findEqCtgAsmbList(lovEqCtgAsmbListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, lovEqCtgAsmbListForm.getListId());
    	
    }
    
    private void findEqCtgAsmbACList(HttpServletRequest request,
            LovEqCtgAsmbListForm lovEqCtgAsmbListForm,HttpServletResponse response) throws IOException
    {
        LovEqCtgAsmbListService lovEqCtgAsmbListService = (LovEqCtgAsmbListService)getBean("lovEqCtgAsmbListService");
        
        LovEqCtgAsmbListDTO lovEqCtgAsmbListDTO = lovEqCtgAsmbListForm.getLovEqCtgAsmbListDTO();
        List resultList = lovEqCtgAsmbListService.findEqCtgAsmbACList(lovEqCtgAsmbListDTO, getUser(request), lovEqCtgAsmbListForm);
        
        super.makeJsonResult(resultList, request, response, lovEqCtgAsmbListForm.getListId());
        
    }

}