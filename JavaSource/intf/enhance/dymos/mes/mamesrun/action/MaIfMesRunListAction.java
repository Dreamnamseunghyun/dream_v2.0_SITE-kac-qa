package intf.enhance.dymos.mes.mamesrun.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.mes.mamesrun.dto.MaIfMesRunCommonDTO;
import intf.enhance.dymos.mes.mamesrun.form.MaIfMesRunListForm;
import intf.enhance.dymos.mes.mamesrun.service.MaIfMesRunListService;

/**
 * MES가동시간 Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfMesRunList" name="maIfMesRunListForm"
 *                input="/intf/enhance/dymos/mes/mamesrun/maIfMesRunList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfMesRunList" path="/intf/enhance/dymos/mes/mamesrun/maIfMesRunList.jsp"
 *                        redirect="false"
 */
public class MaIfMesRunListAction extends AuthAction
{
    /** 조회 */
    public static final int MESRUN_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfMesRunListForm maIfMesRunListForm = (MaIfMesRunListForm) form;
        
        switch (maIfMesRunListForm.getStrutsAction())
        {
            case MaIfMesRunListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfMesRunListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfMesRunListAction.MESRUN_LIST_FIND:
                findList(request, response, maIfMesRunListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfMesRunListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfMesRunListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfMesRunList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfMesRunListForm maIfMesRunListForm) throws IOException
    {
        super.setHeader(request, response, maIfMesRunListForm.getListId(), maIfMesRunListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfMesRunListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfMesRunListForm maIfMesRunListForm) throws IOException
    {
    	MaIfMesRunListService maIfMesRunListService = (MaIfMesRunListService) getBean("maIfMesRunListService");        

    	MaIfMesRunCommonDTO maIfMesRunCommonDTO = maIfMesRunListForm.getMaIfMesRunCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfMesRunListService.findList(maIfMesRunCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfMesRunListForm.getListId());
    }
}
