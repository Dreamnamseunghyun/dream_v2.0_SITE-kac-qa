package enhance.kac.dashboard.equipment.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.equipment.dto.DbEquipmentDTO;
import enhance.kac.dashboard.equipment.form.DbEquipmentForm;
import enhance.kac.dashboard.equipment.service.DbEquipmentService;


/**
 * 대시보드 - 관리시설 현황
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbEquipment" name="dbEquipmentForm"
 *                input="/enhance/kac/dashboard/equipment/dbEquipment.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbEquipment" path="/enhance/kac/dashboard/equipment/dbEquipment.jsp"
 *                        redirect="false"
 */
public class DbEquipmentAction extends AuthAction
{
	 /** 조회 */
    public static final int DB_EQUIP_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbEquipmentForm dbEquipmentForm = (DbEquipmentForm) form;

        switch (dbEquipmentForm.getStrutsAction())
        {
        	case DbEquipmentAction.DB_EQUIP_FIND:
        		findData(request, response, dbEquipmentForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findData(HttpServletRequest request, HttpServletResponse response, DbEquipmentForm dbEquipmentForm) throws Exception
    {
    	DbEquipmentService dbEquipmentService = (DbEquipmentService) getBean("dbEquipmentService", request);        

    	DbEquipmentDTO dbEquipmentDTO = dbEquipmentForm.getDbEquipmentDTO();
    	String[][] resultList = dbEquipmentService.findData(dbEquipmentDTO,getUser(request));
    	
    	setAjaxData(request, resultList);
	}
}
