package dream.work.pm.list.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.comm.revision.form.CommRevForm;
import dream.work.pm.list.dao.MaPmMstrPointDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.dto.WorkPmListFinfoDetailDTO;
import dream.work.pm.list.form.MaPmMstrPointDetailForm;
import dream.work.pm.list.service.MaPmMstrPointDetailService;
import dream.work.pm.list.service.WorkPmListEquipListService;

/**
 * 작업결과 검사항목
 * @author jung7126
 * @version $Id: MaPmMstrPointDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 jung7126 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPmMstrPointDetailServiceTarget"
 * @spring.txbn id="maPmMstrPointDetailService"
 * @spring.property name="maPmMstrPointDetailDAO" ref="maPmMstrPointDetailDAO"
 * @spring.property name="workPmListEquipListService" ref="workPmListEquipListService"
 */
public class MaPmMstrPointDetailServiceImpl implements MaPmMstrPointDetailService
{
    private MaPmMstrPointDetailDAO maPmMstrPointDetailDAO = null;
    
    private WorkPmListEquipListService workPmListEquipListService = null;
    
    
    public WorkPmListEquipListService getWorkPmListEquipListService() {
		return workPmListEquipListService;
	}

	public void setWorkPmListEquipListService(WorkPmListEquipListService workPmListEquipListService) {
		this.workPmListEquipListService = workPmListEquipListService;
	}

	public MaPmMstrPointDetailDAO getMaPmMstrPointDetailDAO() {
		return maPmMstrPointDetailDAO;
	}

	public void setMaPmMstrPointDetailDAO(MaPmMstrPointDetailDAO maPmMstrPointDetailDAO) {
		this.maPmMstrPointDetailDAO = maPmMstrPointDetailDAO;
	}

	public MaPmMstrPointDetailDTO findDetail(String wkOrId, String pmPointId, User user)throws Exception
    {
        return maPmMstrPointDetailDAO.findDetail(wkOrId, pmPointId, user);
    }
    
	public int updateDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO) throws Exception
    {        
        return maPmMstrPointDetailDAO.updateDetail(maPmMstrPointDetailDTO, maPmMstrMstrCommonDTO);
    }
	public int insertDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO) throws Exception
    {        
        return maPmMstrPointDetailDAO.insertDetail( maPmMstrPointDetailDTO, maPmMstrMstrCommonDTO);
    }

	public WorkPmListFinfoDetailDTO findFinfoDetail(String pmId, String pmPointId, User user) 
	{
		return maPmMstrPointDetailDAO.findFinfoDetail(pmId, pmPointId, user);
	}

	@Override
	public void updateFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,MaPmMstrCommonDTO maPmMstrCommonDTO, User user) 
	{
		 maPmMstrPointDetailDAO.updateFinfoDetail(workPmListFinfoDetailDTO, maPmMstrCommonDTO);
	}

	@Override
	public void insertFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,MaPmMstrCommonDTO maPmMstrCommonDTO, MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, User user) 
	{ 
		maPmMstrPointDetailDAO.insertFinfoDetail( workPmListFinfoDetailDTO, maPmMstrCommonDTO, maPmMstrPointDetailDTO );
		
		/*List<Map> equipList = workPmListEquipListService.findEqList(maPmMstrCommonDTO, user);
		 String equipId= "";
		 for(Map equip : equipList)
		 {			 
			 equipId = String.valueOf(equip.get("equipId"));
			 //update all point of Master with Same Equipment 
			 maPmMstrPointDetailDAO.updatePointWithEquip(workPmListFinfoDetailDTO, maPmMstrCommonDTO, equipId);
		 }*/
	}
	
	public String[][] validArith(MaPmMstrPointDetailForm maPmMstrPointDetailForm, User user)
	{
		MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailForm.getMaPmMstrPointDetailDTO();
		WorkPmListFinfoDetailDTO  workPmListFinfoDetailDTO = maPmMstrPointDetailForm.getWorkPmListFinfoDetailDTO();
        
		return maPmMstrPointDetailDAO.validArith(maPmMstrPointDetailDTO, workPmListFinfoDetailDTO, user);
	}
}
