package intf.enhance.dymos.pda.maissemg.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.json.simple.parser.ParseException;

import common.struts.IfAuthAction;
import intf.enhance.dymos.pda.maissemg.dto.IfPtIssEmgCommonDTO;
import intf.enhance.dymos.pda.maissemg.form.IfPtIssEmgListForm;
import intf.enhance.dymos.pda.maissemg.service.IfPtIssEmgListService;

/**
 * 작업결과 - 목록 action
 * @author  kim21017
 * @version $Id: IfPtIssEmgListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/ifPtIssEmgList" name="ifPtIssEmgListForm"
 *                input="/enhance/dymos/pda/maissemg/ifPtIssEmgList.jsp" scope="request"
 *                validate="false"
 */
public class IfPtIssEmgListAction extends IfAuthAction
{

	/** 긴급출고결과 저앙 */
    public static final String PT_EMERGENCY_ISSUE_SAVE       = "PT_EMGISS_REC";

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfPtIssEmgListForm ifPtIssEmgListForm = (IfPtIssEmgListForm) form;

        ifPtIssEmgListForm.setIfPtIssEmgCommonDTO((IfPtIssEmgCommonDTO)makeDTO(request, IfPtIssEmgCommonDTO.class));

        switch (ifPtIssEmgListForm.getServiceName())
        {
            case IfPtIssEmgListAction.PT_EMERGENCY_ISSUE_SAVE:
                saveEmgIssueList(request, ifPtIssEmgListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }

    private void saveEmgIssueList(HttpServletRequest request, IfPtIssEmgListForm ifPtIssEmgListForm,HttpServletResponse response) throws IOException, ParseException
    {
        IfPtIssEmgListService ifPtIssEmgListService = (IfPtIssEmgListService) getBean("ifPtIssEmgListService");

        List list = getListData(request);
        int qty = ifPtIssEmgListService.savePtEmgIssueList(list);

        setMessage(response, "", "OK");
    }

}
