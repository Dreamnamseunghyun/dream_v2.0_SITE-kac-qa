package dream.part.rpt.mawopthist.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistDetailDTO;
import dream.part.rpt.mawopthist.form.MaWoPtHistDetailForm;
import dream.part.rpt.mawopthist.service.MaWoPtHistDetailService;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/maWoPtHistDetail" name="maWoPtHistDetailForm"
 *                input="/dream/part/rpt/mawopthist/maWoPtHistDetail.jsp" scope="request"
 *                validate="false"
 */
public class MaWoPtHistDetailAction extends AuthAction
{
    public static final int PTHIST_DETAIL_INIT            = 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoPtHistDetailForm maWoPtHistDetailForm = (MaWoPtHistDetailForm) form;
        
        switch (maWoPtHistDetailForm.getStrutsAction())
        {
            case MaWoPtHistDetailAction.PTHIST_DETAIL_INIT:
                this.findDetail(request, maWoPtHistDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, MaWoPtHistDetailForm maWoPtHistDetailForm)throws Exception 
    {   
    	MaWoPtHistDetailService maWoPtHistDetailService = (MaWoPtHistDetailService)getBean("maWoPtHistDetailService");
    	MaWoPtHistCommonDTO maWoPtHistCommonDTO = maWoPtHistDetailForm.getMaWoPtHistCommonDTO();
    	maWoPtHistCommonDTO.setCompNo(getUser(request).getCompNo());

    	MaWoPtHistDetailDTO maWoPtHistDetailDTO = maWoPtHistDetailService.findDetail(maWoPtHistCommonDTO, getUser(request));
        
        maWoPtHistDetailForm.setMaWoPtHistDetailDTO(maWoPtHistDetailDTO);
    }
}
