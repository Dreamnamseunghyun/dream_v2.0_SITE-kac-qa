package enhance.kac.fins.rslt.action;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.json.simple.JSONObject;

import common.struts.AuthAction;
import common.util.CommonUtil;
import enhance.kac.fins.rslt.form.KacFInsRsltListForm;
import enhance.kac.fins.rslt.service.KacFInsRsltListService;

/**
 * 비행검사결과 - 목록 action
 * @author  gnhan
 * @version $Id: KacFInsRsltAction.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 * @struts:action path="/kacFInsRsltList" name="kacFInsRsltListForm"
 *                input="/enhance/kac/fins/rslt/kacFInsRsltList.jsp" scope="request"
 *                validate="false"
 */
public class KacFInsRsltListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    /** Edit */
    public static final int LIST_SAVE       = 6001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacFInsRsltListForm kacFInsRsltListForm = (KacFInsRsltListForm) form;
        
        switch (kacFInsRsltListForm.getStrutsAction())
        {
            case KacFInsRsltListAction.LIST_FIND:
                findList(request, kacFInsRsltListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacFInsRsltListAction.BASE_SET_HEADER:
                setHeader(request, response, kacFInsRsltListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacFInsRsltListAction.LIST_SAVE:
                saveList(request, response, kacFInsRsltListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacFInsRsltListForm kacFInsRsltListForm) throws IOException
    {
        super.setHeader(request, response, kacFInsRsltListForm.getListId(), kacFInsRsltListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacFInsRsltListForm kacFInsRsltListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
        KacFInsRsltListService kacFInsRsltListService = (KacFInsRsltListService) getBean("kacFInsRsltListService");        

        //리스트를 조회한다.
        List resultList = kacFInsRsltListService.findList(kacFInsRsltListForm.getKacFInsRsltCommonDTO(),getUser(request));
        
        super.makeJsonResult(resultList, request, response, kacFInsRsltListForm.getListId());
    }
    
    private void saveList(HttpServletRequest request, HttpServletResponse response, KacFInsRsltListForm kacFInsRsltListForm) throws Exception 
    {
        KacFInsRsltListService kacFInsRsltListService = (KacFInsRsltListService) getBean("kacFInsRsltListService");
        
        List<Map> gridList = CommonUtil.setGridMap(request);

        kacFInsRsltListService.saveList(gridList, getUser(request));
        
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("status", "ok");
        response.getWriter().print(jsonObj.toString());
    }
}
