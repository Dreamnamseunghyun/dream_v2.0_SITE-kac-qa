package dream.part.stk.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.stk.dto.LovChargListDTO;
import dream.part.stk.form.LovChargListForm;
import dream.part.stk.service.LovChargListService;


/**
 * 배치번호LOV 팝업
 * @author  hyosung
 * @version $Id: LovChargListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovChargList" name="lovChargListForm"
 *                input="/dream/part/stk/lovChargList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovChargListAction extends AuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovChargListForm lovChargListForm = (LovChargListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovChargListForm.getStrutsAction())
        {
            case LovChargListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.findForward("lovChargList");
                break;
            case LovChargListAction.LOV_EDU_AC_FIND :
                findList(request, lovChargListForm,response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovChargListAction.BASE_SET_HEADER:
                setHeader(request, response, lovChargListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovChargListForm lovChargListForm) throws IOException
    {
        super.setHeader(request, response, lovChargListForm.getListId(),lovChargListForm.getCurrentPageId()); 
    }

    /**
     * 배치번호LOV
     * @author  hyosung
     * @version $Id: LovChargListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovChargListForm
     */
    private void findList(HttpServletRequest request,
            LovChargListForm lovChargListForm,HttpServletResponse response,boolean excelExport) throws IOException
    {
        LovChargListService lovChargListService = (LovChargListService)getBean("lovChargListService");
        LovChargListDTO lovChargListDTO = lovChargListForm.getLovChargListDTO();
        
        lovChargListDTO.setIsLoadMaxCount("Y".equals(lovChargListForm.getIsLoadMaxCount())?true:false);
        lovChargListDTO.setFirstRow(lovChargListForm.getFirstRow());
        lovChargListDTO.setOrderBy(lovChargListForm.getOrderBy());
        lovChargListDTO.setDirection(lovChargListForm.getDirection());
        
        List resultList = lovChargListService.findList(lovChargListDTO,getUser(request),lovChargListForm);

        String totalCount = "";
        if(Integer.parseInt(lovChargListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovChargListService.findTotalCount(lovChargListDTO,getUser(request),lovChargListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovChargListForm.getListId(),lovChargListForm.getCurrentPageId(), lovChargListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);

        
//        super.makeJsonResult(resultList, request, response, lovChargListForm.getListId());
        
    }
   

}
