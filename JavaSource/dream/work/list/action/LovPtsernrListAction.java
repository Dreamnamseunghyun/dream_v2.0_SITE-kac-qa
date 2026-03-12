package dream.work.list.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.list.dto.LovPtsernrListDTO;
import dream.work.list.form.LovPtsernrListForm;
import dream.work.list.service.LovPtsernrListService;


/**
 * 투입부품시리얼 팝업
 * @author  hyosung
 * @version $Id: LovPtsernrListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovPtsernrList" name="lovPtsernrListForm"
 *                input="/dream/work/list/lovPtsernrList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovPtsernrListAction extends SuperAuthAction
{
    public static final int LOV_PTSERIAL_DEFAULT    = 1001;
    
    public static final int LOV_PTSERIAL_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovPtsernrListForm lovPtsernrListForm = (LovPtsernrListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovPtsernrListForm.getStrutsAction())
        {
            case LovPtsernrListAction.LOV_PTSERIAL_DEFAULT :
                returnActionForward = mapping.findForward("lovPtsernrList");
                break;
            case LovPtsernrListAction.LOV_PTSERIAL_AC_FIND :
                findList(request, lovPtsernrListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovPtsernrListAction.BASE_SET_HEADER:
                setHeader(request, response, lovPtsernrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovPtsernrListForm lovPtsernrListForm) throws IOException
    {
        super.setHeader(request, response, lovPtsernrListForm.getListId(),lovPtsernrListForm.getCurrentPageId()); 
    }

    /**
     * 투입부품시리얼
     * @author  hyosung
     * @version $Id: LovPtsernrListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovPtsernrListForm
     */
    private void findList(HttpServletRequest request,
            LovPtsernrListForm lovPtsernrListForm,HttpServletResponse response) throws IOException
    {
        LovPtsernrListService lovPtsernrListService = (LovPtsernrListService)getBean("lovPtsernrListService");
        LovPtsernrListDTO lovPtsernrListDTO = lovPtsernrListForm.getLovPtsernrListDTO();
        
        List resultList = lovPtsernrListService.findList(lovPtsernrListDTO,getUser(request),lovPtsernrListForm);
        
        super.makeJsonResult(resultList, request, response, lovPtsernrListForm.getListId());
    }
   

}
