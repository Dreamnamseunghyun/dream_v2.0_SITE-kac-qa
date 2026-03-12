package enhance.dymos.malayout.mamold.action;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.malayout.mamold.dto.MaMoldLayoutCommonDTO;
import enhance.dymos.malayout.mamold.form.MaMoldLayoutForm;
import enhance.dymos.malayout.mamold.service.MaMoldLayoutService;

/**
 * 금형 layout action
 * 
 * @author kim2107
 * @version $Id: MaMoldLayoutAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMoldLayout" name="maMoldLayoutForm"
 *                input="/enhance/dymos/malayout/mamold/maMoldLayout.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMoldLayout" path="/enhance/dymos/malayout/mamold/maMoldLayout.jsp"
 *                        redirect="false"
 */
public class MaMoldLayoutAction extends AuthAction
{
	/** 조회 */
    public static final int MOLD_EQUIP_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMoldLayoutForm maMoldLayoutForm = (MaMoldLayoutForm) form;
        
        switch (maMoldLayoutForm.getStrutsAction())
        {
	        case MaMoldLayoutAction.MOLD_EQUIP_FIND:
	            findEquip(request, maMoldLayoutForm, response);
	            returnActionForward = mapping.findForward("ajaxXmlVal");
	            break;
	            
            default:
                returnActionForward = mapping.findForward("maMoldLayout");
                break;
        }
        return returnActionForward;
    }
    
    private void findEquip(HttpServletRequest request, MaMoldLayoutForm maMoldLayoutForm, HttpServletResponse response) throws IOException
    {
    	MaMoldLayoutService maMoldLayoutService = (MaMoldLayoutService) getBean("maMoldLayoutService");        

    	MaMoldLayoutCommonDTO maMoldLayoutCommonDTO = maMoldLayoutForm.getMaMoldLayoutCommonDTO();
    	maMoldLayoutCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        String[][] resultList = maMoldLayoutService.findEquip(maMoldLayoutCommonDTO);

        setAjaxData(request, resultList);
	}
    
    
}