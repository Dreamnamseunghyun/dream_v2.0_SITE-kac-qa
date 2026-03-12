package intf.enhance.dymos.mes.mamesstop.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.mes.mamesstop.dto.MaIfMesStopCommonDTO;
import intf.enhance.dymos.mes.mamesstop.form.MaIfMesStopListForm;
import intf.enhance.dymos.mes.mamesstop.service.MaIfMesStopListService;

/**
 * MES정지시간 Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfMesStopList" name="maIfMesStopListForm"
 *                input="/intf/enhance/dymos/mes/mamesstop/maIfMesStopList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfMesStopList" path="/intf/enhance/dymos/mes/mamesstop/maIfMesStopList.jsp"
 *                        redirect="false"
 */
public class MaIfMesStopListAction extends AuthAction
{
    /** 조회 */
    public static final int MESSTOP_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfMesStopListForm maIfMesStopListForm = (MaIfMesStopListForm) form;
        
        switch (maIfMesStopListForm.getStrutsAction())
        {
            case MaIfMesStopListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfMesStopListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfMesStopListAction.MESSTOP_LIST_FIND:
                findList(request, response, maIfMesStopListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfMesStopListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfMesStopListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfMesStopList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfMesStopListForm maIfMesStopListForm) throws IOException
    {
        super.setHeader(request, response, maIfMesStopListForm.getListId(), maIfMesStopListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfMesStopListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfMesStopListForm maIfMesStopListForm) throws IOException
    {
    	MaIfMesStopListService maIfMesStopListService = (MaIfMesStopListService) getBean("maIfMesStopListService");        

    	MaIfMesStopCommonDTO maIfMesStopCommonDTO = maIfMesStopListForm.getMaIfMesStopCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfMesStopListService.findList(maIfMesStopCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfMesStopListForm.getListId());
    }
}
