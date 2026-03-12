package intf.enhance.dymos.pda.mapmschedlist.action;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.json.simple.parser.ParseException;

import common.struts.IfAuthAction;
import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedCommonDTO;
import intf.enhance.dymos.pda.mapmschedlist.form.IfPmSchedListForm;
import intf.enhance.dymos.pda.mapmschedlist.service.IfPmSchedListService;

/**
 * 월간예방일정 - 목록 action
 * @author  kim21017
 * @version $Id: IfPmSchedListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/ifPmSchedList" name="ifPmSchedListForm"
 *                input="/enhance/dymos/pda/mapmschedlist/ifPmSchedList.jsp" scope="request"
 *                validate="false"
 */
public class IfPmSchedListAction extends IfAuthAction
{
    /** 점검  */
    public static final String PM_SCHED_LIST_FIND 			= "PMWO_SND";
    /** 점검  */
    public static final String PMINS_SCHED_LIST_FIND 		= "PMINS_SND";
    /** 점검 결과 저장  */
    public static final String PM_RESULT_SAVE               = "PMIWO_REC";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfPmSchedListForm ifPmSchedListForm = (IfPmSchedListForm) form;
        //DTO 세팅
        ifPmSchedListForm.setIfPmSchedCommonDTO((IfPmSchedCommonDTO)makeDTO(request, IfPmSchedCommonDTO.class));
        
        switch (ifPmSchedListForm.getServiceName())
        {
            case IfPmSchedListAction.PM_SCHED_LIST_FIND:
                findSchedList(request, ifPmSchedListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case IfPmSchedListAction.PMINS_SCHED_LIST_FIND:
            	findAllSchedList(request, ifPmSchedListForm, response);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case IfPmSchedListAction.PM_RESULT_SAVE:
                saveResultPoint(request, ifPmSchedListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("ifPmSchedList");
                break;
        }

        return returnActionForward;
    }

    private void saveResultPoint(HttpServletRequest request,IfPmSchedListForm ifPmSchedListForm, HttpServletResponse response) throws Exception
    {
        IfPmSchedListService ifPmSchedListService = (IfPmSchedListService) getBean("ifPmSchedListService");        

        List list = getListData(request);
        int qty = ifPmSchedListService.updatePoint(list);
        
        setMessage(response, "","OK");
    }

    /**
     * grid find
     * @author  kim2107
     * @version $Id: IfPmSchedListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param ifPmSchedListForm
     * @param response
     * @throws Exception
     */ 
    private void findSchedList(HttpServletRequest request, IfPmSchedListForm ifPmSchedListForm, HttpServletResponse response) throws Exception
    {
    	long stime = System.currentTimeMillis(); 
    	SimpleDateFormat dayTime = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");
    	String str = dayTime.format(new Date(stime));
    	System.out.println("시작시간:"+str);
    	
    	IfPmSchedListService ifPmSchedListService = (IfPmSchedListService) getBean("ifPmSchedListService");        

//    	IfPmSchedCommonDTO ifPmSchedCommonDTO = ifPmSchedListForm.getIfPmSchedCommonDTO();
//    	ifPmSchedCommonDTO.setCompNo(getUser(request).getCompNo());
    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = ifPmSchedListService.findSchedList(map);

    	long etime = System.currentTimeMillis(); 
    	String estr = dayTime.format(new Date(etime));
    	System.out.println("쿼리종료시간:"+estr);
    	
        super.makeJsonResult(resultList, request, response );
	}
    
    private void findAllSchedList(HttpServletRequest request, IfPmSchedListForm ifPmSchedListForm, HttpServletResponse response) throws Exception
    {
    	
    	long stime = System.currentTimeMillis(); 
    	SimpleDateFormat dayTime = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");
    	String str = dayTime.format(new Date(stime));
    	System.out.println("시작시간:"+str);

    	IfPmSchedListService ifPmSchedListService = (IfPmSchedListService) getBean("ifPmSchedListService");        
    	
//    	IfPmSchedCommonDTO ifPmSchedCommonDTO = ifPmSchedListForm.getIfPmSchedCommonDTO();
//    	ifPmSchedCommonDTO.setCompNo(getUser(request).getCompNo());
    	Map map = getMapData(request);
    	
    	//리스트를 조회한다.
    	List resultList = ifPmSchedListService.findAllSchedList(map);
    	
    	long etime = System.currentTimeMillis(); 
    	String estr = dayTime.format(new Date(etime));
    	System.out.println("쿼리종료시간:"+estr);
    	super.makeJsonResult(resultList, request, response );
    }
    
}
