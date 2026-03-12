package enhance.kac.edu.trainrecord.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.trainrecord.dto.LovEduTrainRecordListDTO;
import enhance.kac.edu.trainrecord.form.LovEduTrainRecordListForm;
import enhance.kac.edu.trainrecord.service.LovEduTrainRecordListService;

/**
 * LOV 초기교육완료목록 Action
 * @author  hyosung
 * @version $Id: LovEduTrainRecordListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduTrainRecordList" name="lovEduTrainRecordListForm"
 *                input="/enhance/kac/edu/trainrecord/lovEduTrainRecordList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduTrainRecordListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT         = 1001;
    
    public static final int LOV_EDU_AC_FIND         = 1002;
    public static final int LOV_EDU_AC_CERT_FIND    = 1003;
    public static final int LOV_EDU_AC_WORK_FIND    = 1004;
    public static final int LOV_EDU_AC_WRKGRP_FIND	= 1005;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduTrainRecordListForm lovEduTrainRecordListForm = (LovEduTrainRecordListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduTrainRecordListForm.getStrutsAction())
        {
            case LovEduTrainRecordListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduTrainRecordListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduTrainRecordListForm,response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduTrainRecordListAction.LOV_EDU_AC_CERT_FIND :
                findCertList(request, lovEduTrainRecordListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduTrainRecordListAction.LOV_EDU_AC_WORK_FIND :
                findWorkList(request, lovEduTrainRecordListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduTrainRecordListAction.LOV_EDU_AC_WRKGRP_FIND :
                findWrkgrpList(request, lovEduTrainRecordListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduTrainRecordListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduTrainRecordListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduTrainRecordListForm lovEduTrainRecordListForm) throws IOException
    {
        super.setHeader(request, response, lovEduTrainRecordListForm.getListId(),lovEduTrainRecordListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduTrainRecordListForm lovEduTrainRecordListForm,HttpServletResponse response, boolean excelExport) throws IOException
    {
        LovEduTrainRecordListService lovEduTrainRecordListService = (LovEduTrainRecordListService)getBean("lovEduTrainRecordListService");
        LovEduTrainRecordListDTO lovEduTrainRecordListDTO = lovEduTrainRecordListForm.getLovEduTrainRecordListDTO();
        
        //Paging
        lovEduTrainRecordListDTO.setIsLoadMaxCount("Y".equals(lovEduTrainRecordListForm.getIsLoadMaxCount())?true:false);
        lovEduTrainRecordListDTO.setFirstRow(lovEduTrainRecordListForm.getFirstRow());
        lovEduTrainRecordListDTO.setOrderBy(lovEduTrainRecordListForm.getOrderBy());
        lovEduTrainRecordListDTO.setDirection(lovEduTrainRecordListForm.getDirection());
        
        List resultList = lovEduTrainRecordListService.findList(lovEduTrainRecordListDTO,getUser(request),lovEduTrainRecordListForm);
        
        String totalCount = "";
        if(Integer.parseInt(lovEduTrainRecordListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = lovEduTrainRecordListService.findTotalCount(lovEduTrainRecordListDTO,getUser(request),lovEduTrainRecordListForm);

        if(excelExport) super.makeGridExport(resultList, request, response,lovEduTrainRecordListForm.getListId(),lovEduTrainRecordListForm.getCurrentPageId(), lovEduTrainRecordListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }

    private void findCertList(HttpServletRequest request,
            LovEduTrainRecordListForm lovEduTrainRecordListForm,HttpServletResponse response) throws IOException
    {
        LovEduTrainRecordListService lovEduTrainRecordListService = (LovEduTrainRecordListService)getBean("lovEduTrainRecordListService");
        LovEduTrainRecordListDTO lovEduTrainRecordListDTO = lovEduTrainRecordListForm.getLovEduTrainRecordListDTO();
        
        List resultList = lovEduTrainRecordListService.findCertList(lovEduTrainRecordListDTO,getUser(request),lovEduTrainRecordListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduTrainRecordListForm.getListId());
    }

    private void findWorkList(HttpServletRequest request,
            LovEduTrainRecordListForm lovEduTrainRecordListForm,HttpServletResponse response) throws IOException
    {
        LovEduTrainRecordListService lovEduTrainRecordListService = (LovEduTrainRecordListService)getBean("lovEduTrainRecordListService");
        LovEduTrainRecordListDTO lovEduTrainRecordListDTO = lovEduTrainRecordListForm.getLovEduTrainRecordListDTO();
        
        List resultList = lovEduTrainRecordListService.findWorkList(lovEduTrainRecordListDTO,getUser(request),lovEduTrainRecordListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduTrainRecordListForm.getListId());
    }
    

    private void findWrkgrpList(HttpServletRequest request,
            LovEduTrainRecordListForm lovEduTrainRecordListForm,HttpServletResponse response) throws IOException
    {
        LovEduTrainRecordListService lovEduTrainRecordListService = (LovEduTrainRecordListService)getBean("lovEduTrainRecordListService");
        LovEduTrainRecordListDTO lovEduTrainRecordListDTO = lovEduTrainRecordListForm.getLovEduTrainRecordListDTO();
        
        List resultList = lovEduTrainRecordListService.findWrkgrpList(lovEduTrainRecordListDTO,getUser(request),lovEduTrainRecordListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduTrainRecordListForm.getListId());
    }
}
