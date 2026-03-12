package dream.work.pm.std.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;
import dream.work.pm.std.form.MaStWrkInsPrcListForm;
import dream.work.pm.std.service.MaStWrkInsPrcListService;

/**
 * 표준항목 리스트 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maStWrkInsPrcList" name="maStWrkInsPrcListForm"
 *                input="/dream/work/pm/std/maStWrkInsPrcList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maStWrkInsPrcList" path="/dream/work/pm/std/maStWrkInsPrcList.jsp"
 *                        redirect="false"
 */
public class MaStWrkInsPrcListAction extends AuthAction
{
    /** 조회 */
    public static final int STD_LIST_FIND      = 1001;
    /** 삭제 */
    public static final int STD_LIST_DELETE    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaStWrkInsPrcListForm maStWrkInsPrcListForm = (MaStWrkInsPrcListForm) form;
        
        switch (maStWrkInsPrcListForm.getStrutsAction())
        {
            case MaStWrkInsPrcListAction.BASE_SET_HEADER:
                setHeader(request, response, maStWrkInsPrcListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaStWrkInsPrcListAction.STD_LIST_FIND:
                findList(request, response, maStWrkInsPrcListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;               
            case MaStWrkInsPrcListAction.STD_LIST_DELETE:
                deleteList(request, maStWrkInsPrcListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaStWrkInsPrcListAction.BASE_GRID_EXPORT:
            	findList(request, response, maStWrkInsPrcListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maStWrkInsPrcList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaStWrkInsPrcListForm maStWrkInsPrcListForm) throws IOException
    {
        super.setHeader(request, response, maStWrkInsPrcListForm.getListId(), maStWrkInsPrcListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maStWrkInsPrcListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaStWrkInsPrcListForm maStWrkInsPrcListForm,boolean excelExport)  throws IOException
    {
    	MaStWrkInsPrcListService maStWrkInsPrcListService = (MaStWrkInsPrcListService) getBean("maStWrkInsPrcListService");        
    	MaStdPointListDTO maStdPointListDTO=maStWrkInsPrcListForm.getMaStdPointListDTO();
    	MaStdPointDetailDTO maStdPointDetailDTO=maStWrkInsPrcListForm.getMaStdPointDetailDTO();
    	MaStWrkInsPrcListDTO maStWrkInsPrcListDTO = maStWrkInsPrcListForm.getMaStWrkInsPrcListDTO();
    	// 로긴 comp_no 를 셋팅한다.
    	maStdPointListDTO.setCompNo((getUser(request).getCompNo()));
    	maStdPointListDTO.setStWrkPointId(maStdPointDetailDTO.getStWrkPointId());

    	maStdPointListDTO.setIsLoadMaxCount("Y".equals(maStWrkInsPrcListForm.getIsLoadMaxCount())?true:false);
        maStdPointListDTO.setFirstRow(maStWrkInsPrcListForm.getFirstRow());
        maStdPointListDTO.setOrderBy(maStWrkInsPrcListForm.getOrderBy());
        maStdPointListDTO.setDirection(maStWrkInsPrcListForm.getDirection());
        //리스트를 조회한다.
        List resultList = maStWrkInsPrcListService.findStdPointList(maStdPointListDTO,maStWrkInsPrcListDTO, getUser(request));

     // 조회한 List 를 form에 셋팅한다.
        String totalCount = "";
        if(Integer.parseInt(maStWrkInsPrcListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maStWrkInsPrcListService.findTotalCount(maStdPointListDTO,maStWrkInsPrcListDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,maStWrkInsPrcListForm.getListId(),maStWrkInsPrcListForm.getCurrentPageId(), maStWrkInsPrcListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStWrkInsPrcListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaStWrkInsPrcListForm maStWrkInsPrcListForm) throws Exception
    {
        MaStWrkInsPrcListService maStWrkInsPrcListService = (MaStWrkInsPrcListService) getBean("maStWrkInsPrcListService");        

        String[] deleteRows = maStWrkInsPrcListForm.getDeleteRows();    // sheet 내역
        
        maStWrkInsPrcListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
