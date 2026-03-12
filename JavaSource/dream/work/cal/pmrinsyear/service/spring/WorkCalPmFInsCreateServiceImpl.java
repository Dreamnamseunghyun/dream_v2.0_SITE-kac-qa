package dream.work.cal.pmrinsyear.service.spring;

import common.bean.User;
import dream.work.cal.pmrinsyear.dao.WorkCalPmFInsCreateDAO;
import dream.work.cal.pmrinsyear.dto.WorkCalPmFInsCreateDTO;
import dream.work.cal.pmrinsyear.form.WorkCalPmFInsCreateForm;
import dream.work.cal.pmrinsyear.service.WorkCalPmFInsCreateService;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;

/**
 * 비행점검 일정생성 POP serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmFInsCreateServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmFInsCreateServiceTarget"
 * @spring.txbn id="workCalPmFInsCreateService"
 * @spring.property name="workCalPmFInsCreateDAO" ref="workCalPmFInsCreateDAO"
 * @spring.property name="maPmMstrDetailDAO" ref="maPmMstrDetailDAO"
 */
public class WorkCalPmFInsCreateServiceImpl implements WorkCalPmFInsCreateService
{
    private WorkCalPmFInsCreateDAO workCalPmFInsCreateDAO = null;
    private MaPmMstrDetailDAO maPmMstrDetailDAO = null;

	public MaPmMstrDetailDAO getMaPmMstrDetailDAO() {
		return maPmMstrDetailDAO;
	}
	public void setMaPmMstrDetailDAO(MaPmMstrDetailDAO maPmMstrDetailDAO) {
		this.maPmMstrDetailDAO = maPmMstrDetailDAO;
	}
	public WorkCalPmFInsCreateDAO getWorkCalPmFInsCreateDAO() {
		return workCalPmFInsCreateDAO;
	}
	public void setWorkCalPmFInsCreateDAO(WorkCalPmFInsCreateDAO workCalPmFInsCreateDAO) {
		this.workCalPmFInsCreateDAO = workCalPmFInsCreateDAO;
	}
	
	public String[] createSched(WorkCalPmFInsCreateForm workCalPmFInsCreateForm, User user) throws Exception{
        String[] result = new String[2];
        String pCntRslt = "N";
        String wKindRslt = "N";
        
        WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO = workCalPmFInsCreateForm.getWorkCalPmFInsCreateDTO();
        MaPmMstrDetailDTO maPmMstrDetailDTO = new MaPmMstrDetailDTO();
        
        String[] pmInsSchedIdArr = workCalPmFInsCreateDTO.getPmInsSchedId().split("\\^");
        String[] equipIdArr = workCalPmFInsCreateDTO.getEquipId().split("\\^");
        String[] workKindArr = workCalPmFInsCreateDTO.getWorkKindArr().split("\\^");
        
        if(!equipIdArr.equals(null)) 
        {
            for(int i=0; i<equipIdArr.length; i++)
            {
            	if("FREGINS".equals(workKindArr[i]) || "RREGINS".equals(workKindArr[i]))
            	{
            		String rtnValue = workCalPmFInsCreateDAO.findEvntPmCount(workCalPmFInsCreateDTO, pmInsSchedIdArr[i], user);
            		
            		if("0".equals(rtnValue)){
            			String pmEventSchedId = workCalPmFInsCreateDAO.getNextSequence("SQAPMEVENTSCHED_ID");
                    	String updatePmId = workCalPmFInsCreateDAO.findEvntPmId(workCalPmFInsCreateDTO, equipIdArr[i], user);
                    	
                        workCalPmFInsCreateDAO.createEvntSched(workCalPmFInsCreateDTO, updatePmId, pmEventSchedId, user);
                        
                        maPmMstrDetailDTO.setCompNo(user.getCompNo());
                        maPmMstrDetailDTO.setPmId(updatePmId);
                        maPmMstrDetailDTO.setEnterBy(user.getUserId());
                        
                        maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
                		maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
                		
                		workCalPmFInsCreateDAO.updatePmInsSchedRlt(pmEventSchedId, pmInsSchedIdArr[i], user);
            		}
            		else
            		{
            			// 결과. 이미 생성된 특별점검이 있는경우.
            			pCntRslt = "Y";
            		}
            	}
            	else
            	{
            		// 결과. 본검사 이외의 점검일정을 생성하려고 할때.
            		wKindRslt = "Y";
            	}
            }
        }
        
        result[0] = pCntRslt;
        result[1] = wKindRslt;
        
        return result;
    }
}

