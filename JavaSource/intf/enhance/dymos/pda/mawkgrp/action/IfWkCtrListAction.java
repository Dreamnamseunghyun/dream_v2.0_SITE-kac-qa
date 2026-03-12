package intf.enhance.dymos.pda.mawkgrp.action;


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
import intf.enhance.dymos.pda.mawkgrp.form.IfWkCtrListForm;
import intf.enhance.dymos.pda.mawkgrp.service.IfWkCtrListService;

/**
 * 보전부서 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/ifWkCtrList" name="ifWkCtrListForm"
 *                input="/enhance/dymos/pda//mawkgrp/ifWkCtrList.jsp" scope="request"
 *                validate="false"
 */
public class IfWkCtrListAction extends IfAuthAction
{
    /** 조회 */
    public static final String WKCTR_LIST_FIND = "WKCTR_SND";

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfWkCtrListForm ifWkCtrListForm = (IfWkCtrListForm) form;

        switch (ifWkCtrListForm.getServiceName())
        {
            case IfWkCtrListAction.WKCTR_LIST_FIND:
                findList(request, response, ifWkCtrListForm);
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
    private void findList(HttpServletRequest request, HttpServletResponse response, IfWkCtrListForm ifWkCtrListForm) throws IOException, ParseException
    {
    	IfWkCtrListService ifWkCtrListService = (IfWkCtrListService) getBean("ifWkCtrListService");

    	Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifWkCtrListService.findWkCtrList(map);

        super.makeJsonResult(resultList, request, response);
    }

}
