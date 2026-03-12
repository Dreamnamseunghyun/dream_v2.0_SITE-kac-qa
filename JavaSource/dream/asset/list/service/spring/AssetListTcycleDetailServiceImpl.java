package dream.asset.list.service.spring;

import common.bean.User;
import common.util.CommonUtil;
import dream.asset.list.dao.AssetListTcycleDetailDAO;
import dream.asset.list.dto.AssetListTcycleDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.service.AssetListTcycleDetailService;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dao.WorkPmListEquipDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import dream.work.pm.list.dto.WorkPmListEquipDetailDTO;

/**
 * 교정주기 상세
 * @author kim2107
 * @version $Id: AssetListTcycleDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetListTcycleDetailServiceTarget"
 * @spring.txbn id="assetListTcycleDetailService"
 * @spring.property name="assetListTcycleDetailDAO" ref="assetListTcycleDetailDAO"
 * @spring.property name="maPmMstrDetailDAO" ref="maPmMstrDetailDAO"
 * @spring.property name="workPmListEquipDetailDAO" ref="workPmListEquipDetailDAO"
 */
public class AssetListTcycleDetailServiceImpl implements AssetListTcycleDetailService
{
    private AssetListTcycleDetailDAO assetListTcycleDetailDAO = null;
    private MaPmMstrDetailDAO maPmMstrDetailDAO = null;
    private WorkPmListEquipDetailDAO workPmListEquipDetailDAO = null;
    
    public WorkPmListEquipDetailDAO getWorkPmListEquipDetailDAO() {
		return workPmListEquipDetailDAO;
	}

	public void setWorkPmListEquipDetailDAO(
			WorkPmListEquipDetailDAO workPmListEquipDetailDAO) {
		this.workPmListEquipDetailDAO = workPmListEquipDetailDAO;
	}

	public MaPmMstrDetailDAO getMaPmMstrDetailDAO() {
		return maPmMstrDetailDAO;
	}

	public void setMaPmMstrDetailDAO(MaPmMstrDetailDAO maPmMstrDetailDAO) {
		this.maPmMstrDetailDAO = maPmMstrDetailDAO;
	}

	public AssetListTcycleDetailDAO getAssetListTcycleDetailDAO() {
		return assetListTcycleDetailDAO;
	}

	public void setAssetListTcycleDetailDAO(AssetListTcycleDetailDAO assetListTcycleDetailDAO) {
		this.assetListTcycleDetailDAO = assetListTcycleDetailDAO;
	}

	public AssetListTcycleDetailDTO findDetail(String equipId, String eqPmCycleId, User user)throws Exception
    {
        return assetListTcycleDetailDAO.findDetail(equipId, eqPmCycleId, user);
    }
    
	public int updateDetail(AssetListTcycleDetailDTO assetListTcycleDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception
    {   
		MaPmMstrDetailDTO maPmMstrDetailDTO = new MaPmMstrDetailDTO();
		maPmMstrDetailDTO = setPmDto(maPmMstrDetailDTO, assetListTcycleDetailDTO, maEqMstrCommonDTO,user);
		
		// PM마스터 수정
        maPmMstrDetailDAO.updateDetail(maPmMstrDetailDTO);
        // PM Equip 수정
     	MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
     	WorkPmListEquipDetailDTO workPmListEquipDetailDTO = new WorkPmListEquipDetailDTO();
     	maPmMstrCommonDTO.setCompNo(maEqMstrCommonDTO.getCompNo());
     	workPmListEquipDetailDTO.setPmEquipId(assetListTcycleDetailDTO.getPmEquipId());
     	workPmListEquipDetailDTO.setEquipId(maEqMstrCommonDTO.getEquipId());
     	workPmListEquipDetailDTO.setInitWrkDate(CommonUtil.convertDate(assetListTcycleDetailDTO.getInitWrkDate()));
     	workPmListEquipDetailDTO.setIsActive(assetListTcycleDetailDTO.getIsActive());
     	assetListTcycleDetailDTO.setRemark(assetListTcycleDetailDTO.getRemark());
        
        if("N".equals(maPmMstrDetailDTO.getIsActive())){
    		maPmMstrDetailDAO.deletePmSched(maPmMstrDetailDTO);
    	}else if("Y".equals(maPmMstrDetailDTO.getIsActive())){
    		maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
    		maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
    	}else{
    		return 0;
    	}
        return workPmListEquipDetailDAO.updateDetail(workPmListEquipDetailDTO, maPmMstrCommonDTO);
    }
	
	
	public int insertDetail(AssetListTcycleDetailDTO assetListTcycleDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception
    {  
		assetListTcycleDetailDTO.setPmId(assetListTcycleDetailDAO.getNextSequence("SQAPM_ID"));
		
		// PM마스터 생성
		MaPmMstrDetailDTO maPmMstrDetailDTO = new MaPmMstrDetailDTO();
		maPmMstrDetailDTO = setPmDto(maPmMstrDetailDTO, assetListTcycleDetailDTO, maEqMstrCommonDTO,user);
		maPmMstrDetailDAO.insertDetail(maPmMstrDetailDTO);
		
		// PM Equip 생성
		MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
		WorkPmListEquipDetailDTO workPmListEquipDetailDTO = new WorkPmListEquipDetailDTO();
		maPmMstrCommonDTO.setCompNo(maEqMstrCommonDTO.getCompNo());
		maPmMstrCommonDTO.setPmId(assetListTcycleDetailDTO.getPmId());
		workPmListEquipDetailDTO.setPmEquipId(assetListTcycleDetailDAO.getNextSequence("SQAPMEQUIP_ID"));
		workPmListEquipDetailDTO.setEquipId(maEqMstrCommonDTO.getEquipId());
		workPmListEquipDetailDTO.setInitWrkDate(CommonUtil.convertDate(assetListTcycleDetailDTO.getInitWrkDate()));
		workPmListEquipDetailDTO.setIsActive(assetListTcycleDetailDTO.getIsActive());
		assetListTcycleDetailDTO.setRemark(assetListTcycleDetailDTO.getRemark());
		workPmListEquipDetailDAO.insertDetail(workPmListEquipDetailDTO, maPmMstrCommonDTO);
		
		// PM 스케쥴 생성
        maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
        
        // 교정주기 테이블 Inert
		assetListTcycleDetailDAO.insertDetail(assetListTcycleDetailDTO, maEqMstrCommonDTO);
		
		return 0;
    }
	
	private MaPmMstrDetailDTO setPmDto(MaPmMstrDetailDTO maPmMstrDetailDTO, AssetListTcycleDetailDTO assetListTcycleDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		maPmMstrDetailDTO.setEquipId(maEqMstrCommonDTO.getEquipId());
		maPmMstrDetailDTO.setCompNo(maEqMstrCommonDTO.getCompNo());
		maPmMstrDetailDTO.setDeptId(assetListTcycleDetailDTO.getDeptId());
		maPmMstrDetailDTO.setDescription(assetListTcycleDetailDTO.getEquipDesc()+" - 교정작업");
		maPmMstrDetailDTO.setPmId(assetListTcycleDetailDTO.getPmId());
		maPmMstrDetailDTO.setPmNo(assetListTcycleDetailDTO.getPmId());
		maPmMstrDetailDTO.setCycle(assetListTcycleDetailDTO.getCycle());
		maPmMstrDetailDTO.setPeriodType(assetListTcycleDetailDTO.getPeriodType());
		maPmMstrDetailDTO.setInitWrkDate(CommonUtil.convertDate(assetListTcycleDetailDTO.getInitWrkDate()));
		maPmMstrDetailDTO.setWoResBef(assetListTcycleDetailDTO.getWoResBef());
		maPmMstrDetailDTO.setWkCtrId(assetListTcycleDetailDTO.getWkCtrId());
		maPmMstrDetailDTO.setIsActive(assetListTcycleDetailDTO.getIsActive());
		maPmMstrDetailDTO.setRemark(assetListTcycleDetailDTO.getRemark());
		maPmMstrDetailDTO.setEnterBy(assetListTcycleDetailDTO.getEnterBy());
		maPmMstrDetailDTO.setWorkNumber("1");
		maPmMstrDetailDTO.setScheduleType("T");
		maPmMstrDetailDTO.setWoType("PMC");
		maPmMstrDetailDTO.setPmType(assetListTcycleDetailDTO.getPmcTypeId());
		maPmMstrDetailDTO.setWrkcalListId(assetListTcycleDetailDTO.getWrkcalListId());
		
		return maPmMstrDetailDTO;
	}
}
