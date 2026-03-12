package dream.consult.program.page.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.MwareConfig;
import common.config.service.ConfigService;
import common.struts.AuthAction;
import common.struts.BaseAction;
import common.struts.ConsultAuthAction;
import dream.consult.program.page.dto.MaPgMngCommonDTO;
import dream.consult.program.page.dto.MaPgMngFieldListDTO;
import dream.consult.program.page.form.MaPgMngFieldListForm;
import dream.consult.program.page.service.MaPgMngFieldListService;

/**
 * 화면별 필드 목록
 * @author  kim21017
 * @version $Id: MaPgMngFieldListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maPgMngFieldList" name="maPgMngFieldListForm"
 *                input="/dream/consult/program/page/maPgMngFieldList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPgMngFieldList" path="/dream/consult/program/page/maPgMngFieldList.jsp"
 *                        redirect="false"
 */
public class MaPgMngFieldListAction extends ConsultAuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int PG_FIELD_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int PG_FIELD_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPgMngFieldListForm maPgMngFieldListForm = (MaPgMngFieldListForm) form;
        
        switch (maPgMngFieldListForm.getStrutsAction())
        {
        
            case MaPgMngFieldListAction.PG_FIELD_LIST_FIND:
                findFieldList(request,response, maPgMngFieldListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPgMngFieldListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maPgMngFieldListForm.getListId(), maPgMngFieldListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPgMngFieldListAction.PG_FIELD_LIST_DELETE:
            	deleteFieldList(request,maPgMngFieldListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPgMngFieldListAction.BASE_GRID_EXPORT:
            	findFieldList(request,response, maPgMngFieldListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maPgMngFieldList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaPgMngFieldListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPgMngFieldListForm
     * @throws IllegalAccessException 
     * @throws InstantiationException 
     * @throws ClassNotFoundException 
     * @throws IOException 
     * @throws Exception
     */
    private void findFieldList(HttpServletRequest request,HttpServletResponse response, MaPgMngFieldListForm maPgMngFieldListForm) throws ClassNotFoundException, InstantiationException, IllegalAccessException, IOException 
    {
        MaPgMngFieldListService maPgMngFieldListService = (MaPgMngFieldListService) getBean("maPgMngFieldListService");
        
        /*String inputStr = "maPtMstrList";
        //dream.mapt.mamstr.mac.dto.maPtMstrCommonDTO
        StringBuffer t1= new StringBuffer();

        t1.append("mware");
        int cntr = 0;
        for (int i = 0; i < inputStr.length(); i++) {

//            String dt = Character.toString(inputStr.charAt(i));
            
            if(Character.isUpperCase(inputStr.charAt(i)))
            {   
                cntr++;
                if(cntr > 0 && cntr <= 2) t1.append(".ma"+Character.toString(inputStr.charAt(i)).toLowerCase());
            }
            else if(cntr > 0 && cntr <= 2) t1.append(Character.toString(inputStr.charAt(i)).toLowerCase());


        }
        String className = Character.toUpperCase(inputStr.charAt(0))+inputStr.substring(1)+"DTO";
        String commonClass= "";
        
        if(className.indexOf("List") > 0)
        {
            commonClass= className.replace("List", "Common");
        }
        else if(className.indexOf("Detail") > 0) commonClass= className.replace("Detail", "Common");
            
        t1.append(".dto.");
        String[] clsName = new String[2];
        clsName[0] = t1.toString()+className;
        clsName[1] = t1.toString()+ commonClass;
        
//        t1.append(".dto."+className);
//        System.out.println(t1.toString());

        for(String cName : clsName)
        {
    System.out.println("@@@"+cName);
            Class clss = null;
            try
            {
                clss = Class.forName(cName);
                boolean isMethod = false;

                for(Field field : clss.getDeclaredFields())
                {
                    System.out.println(clss.getSimpleName()+"    "+field.getName());
                    
                }
            }
            catch (ClassNotFoundException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    
            
        }*/
        MaPgMngCommonDTO maPgMngCommonDTO = maPgMngFieldListForm.getMaPgMngCommonDTO();
        MaPgMngFieldListDTO maPgMngFieldListDTO = maPgMngFieldListForm.getMaPgMngFieldListDTO();
        maPgMngCommonDTO.setUserLang(getUser(request).getLangId());
        
        List resultList = maPgMngFieldListService.findFieldList(maPgMngCommonDTO, maPgMngFieldListDTO);
        super.makeJsonResult(resultList, request, response, maPgMngFieldListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaPgMngFieldListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPgMngFieldListForm
     * @throws Exception
     */
    private void deleteFieldList(HttpServletRequest request, MaPgMngFieldListForm maPgMngFieldListForm) throws Exception
    {
    	MaPgMngFieldListService maPgMngFieldListService = (MaPgMngFieldListService) getBean("maPgMngFieldListService");
        
    	String[] deleteRows = maPgMngFieldListForm.getDeleteRows();
    
    	maPgMngFieldListService.deleteFieldList(deleteRows);
    	
        ConfigService configService = (ConfigService) BaseAction.ctx.getBean("configService");
        MwareConfig.setButtonTable(configService.findPageButtons());
        
    	setAjaxStatus(request);
    }
}