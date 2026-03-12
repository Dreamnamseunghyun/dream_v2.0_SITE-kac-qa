package enhance.dymos.malayout.mamtlmold.action;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.malayout.mamtlmold.dto.MaMtlMoldLayoutCommonDTO;
import enhance.dymos.malayout.mamtlmold.form.MaMtlMoldLayoutForm;
import enhance.dymos.malayout.mamtlmold.service.MaMtlMoldLayoutService;

/**
 * 금형 layout action
 * 
 * @author kim2107
 * @version $Id: MaMtlMoldLayoutAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMtlMoldLayout" name="maMtlMoldLayoutForm"
 *                input="/enhance/dymos/malayout/mamtlmold/maMtlMoldLayout.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMtlMoldLayout" path="/enhance/dymos/malayout/mamtlmold/maMtlMoldLayout.jsp"
 *                        redirect="false"
 */
public class MaMtlMoldLayoutAction extends AuthAction
{
	/** 조회 */
    public static final int MOLD_EQUIP_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMtlMoldLayoutForm maMtlMoldLayoutForm = (MaMtlMoldLayoutForm) form;
        
        switch (maMtlMoldLayoutForm.getStrutsAction())
        {
	        case MaMtlMoldLayoutAction.MOLD_EQUIP_FIND:
	            findEquip(request, maMtlMoldLayoutForm, response);
	            returnActionForward = mapping.findForward("ajaxXmlVal");
	            break;
	            
            default:
                returnActionForward = mapping.findForward("maMtlMoldLayout");
                break;
        }
        return returnActionForward;
    }
    
    private void findEquip(HttpServletRequest request, MaMtlMoldLayoutForm maMtlMoldLayoutForm, HttpServletResponse response) throws IOException
    {
    	MaMtlMoldLayoutService maMtlMoldLayoutService = (MaMtlMoldLayoutService) getBean("maMtlMoldLayoutService");        

    	MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO = maMtlMoldLayoutForm.getMaMtlMoldLayoutCommonDTO();
    	maMtlMoldLayoutCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        String[][] resultList = maMtlMoldLayoutService.findEquip(maMtlMoldLayoutCommonDTO);

        setAjaxData(request, resultList);
	}
    
    
}