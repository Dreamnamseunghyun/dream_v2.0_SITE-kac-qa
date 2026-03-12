package intf.enhance.dymos.pda.mawktp.action;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.json.simple.parser.ParseException;

import common.struts.IfAuthAction;
import intf.enhance.dymos.pda.mawktp.form.IfUpWkTypeListForm;
import intf.enhance.dymos.pda.mawktp.service.IfUpWkTypeListService;

/**
 * 보전부서 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/ifUpWkTypeList" name="ifUpWkTypeListForm"
 *                input="/enhance/dymos/pda/mawktp/ifUpWkTypeList.jsp" scope="request"
 *                validate="false"
 */
public class IfUpWkTypeListAction extends IfAuthAction
{
    /** 조회 */
    public static final String WKCTR_LIST_FIND = "UNPLANNEDWO_SND";

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfUpWkTypeListForm ifUpWkTypeListForm = (IfUpWkTypeListForm) form;

        switch (ifUpWkTypeListForm.getServiceName())
        {
            case IfUpWkTypeListAction.WKCTR_LIST_FIND:
                findList(request, response, ifUpWkTypeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }

    /**
     * grid find
     * @author
     * @version $Id: $
     * @since   1.0
     *
     * @param request
     * @param ifDeptListForm
     * @throws ParseException
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, IfUpWkTypeListForm ifUpWkTypeListForm) throws IOException, ParseException
    {
    	IfUpWkTypeListService ifUpWkTypeListService = (IfUpWkTypeListService) getBean("ifUpWkTypeListService");

    	Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifUpWkTypeListService.findUpWkTypeList(map);

        super.makeJsonResult(resultList, request, response);
    }

}
