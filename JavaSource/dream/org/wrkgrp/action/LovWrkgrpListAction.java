package dream.org.wrkgrp.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.org.wrkgrp.dto.LovWrkgrpListDTO;
import dream.org.wrkgrp.form.LovWrkgrpListForm;
import dream.org.wrkgrp.service.LovWrkgrpListService;


/**
 * 전문분야 대상자 LOV
 * @author  hyosung
 * @version $Id: LovWrkgrpListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovWrkgrpList" name="lovWrkgrpListForm"
 *                input="/dream/org/wrkgrp/lovWrkgrpList.jsp" scope="request"
 *                validate="false"
 */
public class LovWrkgrpListAction extends SuperAuthAction
{
    public static final int LOV_TASK_DEFAULT    = 1001;
    
    public static final int LOV_TASK_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovWrkgrpListForm lovWrkgrpListForm = (LovWrkgrpListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovWrkgrpListForm.getStrutsAction())
        {
            case LovWrkgrpListAction.LOV_TASK_DEFAULT :
                returnActionForward = mapping.findForward("lovWrkgrpList");
                break;
            case LovWrkgrpListAction.LOV_TASK_AC_FIND :
                findWrkgrpList(request, lovWrkgrpListForm,response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovWrkgrpListAction.BASE_SET_HEADER:
                setHeader(request, response, lovWrkgrpListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovWrkgrpListForm lovWrkgrpListForm) throws IOException
    {
        super.setHeader(request, response, lovWrkgrpListForm.getListId(),lovWrkgrpListForm.getCurrentPageId()); 
    }

    /**
     * 전문분야 대상자 검색한다.
     * @author  hyosung
     * @version $Id: LovWrkgrpListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovWrkgrpListForm
     */
    private void findWrkgrpList(HttpServletRequest request,
            LovWrkgrpListForm lovWrkgrpListForm,HttpServletResponse response,boolean excelExport) throws IOException
    {
        LovWrkgrpListService lovWrkgrpListService = (LovWrkgrpListService)getBean("lovWrkgrpListService");
        
        LovWrkgrpListDTO lovWrkgrpListDTO = lovWrkgrpListForm.getLovWrkgrpListDTO();
        lovWrkgrpListDTO.setCompNo(getUser(request).getCompNo());
        
        lovWrkgrpListDTO.setIsLoadMaxCount("Y".equals(lovWrkgrpListForm.getIsLoadMaxCount())?true:false);
        lovWrkgrpListDTO.setFirstRow(lovWrkgrpListForm.getFirstRow());
        lovWrkgrpListDTO.setOrderBy(lovWrkgrpListForm.getOrderBy());
        lovWrkgrpListDTO.setDirection(lovWrkgrpListForm.getDirection());
        
        List resultList = lovWrkgrpListService.findWrkgrpList(lovWrkgrpListDTO,getUser(request),lovWrkgrpListForm);
        
        String totalCount = "";
        if(Integer.parseInt(lovWrkgrpListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovWrkgrpListService.findTotalCount(lovWrkgrpListDTO,getUser(request),lovWrkgrpListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovWrkgrpListForm.getListId(),lovWrkgrpListForm.getCurrentPageId(), lovWrkgrpListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
        
    }
   

}
