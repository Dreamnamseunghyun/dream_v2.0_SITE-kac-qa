package dream.mgr.dtchange.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeDetailDTO;
import dream.mgr.dtchange.form.MgrDtChangeDetailForm;
import dream.mgr.dtchange.service.MgrDtChangeDetailService;

/**
 * Audit Trail - 상세 action
 * 
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @struts:action path="/mgrDtChangeDetail" name="mgrDtChangeDetailForm"
 *                input="/dream/mgr/dtchange/mgrDtChangeDetail.jsp" scope="request"
 *                validate="false"
 */
public class MgrDtChangeDetailAction extends SuperAuthAction
{
	/** Audit Trail 조회 */
    public static final int DETAIL_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MgrDtChangeDetailForm mgrDtChangeDetailForm = (MgrDtChangeDetailForm) form;
        
        switch (mgrDtChangeDetailForm.getStrutsAction())
        {
            case MgrDtChangeDetailAction.DETAIL_FIND:
            	findDetail(mgrDtChangeDetailForm, request);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * Param 조회
     * @author youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param request
     * @param mgrDtChangeDetailForm
     */
    private void findDetail(MgrDtChangeDetailForm mgrDtChangeDetailForm, HttpServletRequest request)throws Exception 
    {   
    	MgrDtChangeDetailService mgrDtChangeDetailService = (MgrDtChangeDetailService)getBean("mgrDtChangeDetailService");
    	
    	MgrDtChangeCommonDTO mgrDtChangeCommonDTO = mgrDtChangeDetailForm.getMgrDtChangeCommonDTO();
    	
    	MgrDtChangeDetailDTO mgrDtChangeDetailDTO = mgrDtChangeDetailService.findDetail(mgrDtChangeCommonDTO, getUser(request));
    	
        mgrDtChangeDetailForm.setMgrDtChangeDetailDTO(mgrDtChangeDetailDTO);
    }
}