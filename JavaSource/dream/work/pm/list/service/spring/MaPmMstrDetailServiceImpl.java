package dream.work.pm.list.service.spring;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.util.CommonUtil;
import dream.comm.revision.dao.CommRevDAO;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.work.cal.pmperiod.dao.MaWoSchedListDAO;
import dream.work.pm.list.dao.MaPmInsListDetailDAO;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dao.MaPmMstrListDAO;
import dream.work.pm.list.dao.WorkPmListEquipDetailDAO;
import dream.work.pm.list.dto.MaPmInsListDetailDTO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import dream.work.pm.list.service.MaPmMstrDetailService;
import dream.work.pmi.list.dao.WorkPmiPointListDAO;

/**
 * 상세 serviceimpl 
 * @author  jung7126
 * @version $Id: MaPmMstrDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrDetailServiceTarget"
 * @spring.txbn id="maPmMstrDetailService"
 * @spring.property name="maPmMstrDetailDAO" ref="maPmMstrDetailDAO"
 * @spring.property name="workPmListEquipDetailDAO" ref="workPmListEquipDetailDAO"
 * @spring.property name="maWoSchedListDAO" ref="maWoSchedListDAO"
 * @spring.property name="workPmiPointListDAO" ref="workPmiPointListDAO"
 * @spring.property name="commRevDAO" ref="commRevDAO"
 * @spring.property name="maPmMstrListDAO" ref="maPmMstrListDAO"
 * @spring.property name="maPmInsListDetailDAO" ref="maPmInsListDetailDAO"
 */
public class MaPmMstrDetailServiceImpl implements MaPmMstrDetailService
{
    private MaPmMstrDetailDAO maPmMstrDetailDAO = null;
    
    private WorkPmiPointListDAO workPmiPointListDAO = null;
    
    private WorkPmListEquipDetailDAO workPmListEquipDetailDAO = null;
    
    private MaWoSchedListDAO maWoSchedListDAO = null;
    
    private CommRevDAO commRevDAO= null;
    
    private MaPmMstrListDAO maPmMstrListDAO = null;
    
    private MaPmInsListDetailDAO maPmInsListDetailDAO = null;
    
    public MaPmInsListDetailDAO getMaPmInsListDetailDAO() {
		return maPmInsListDetailDAO;
	}

	public void setMaPmInsListDetailDAO(MaPmInsListDetailDAO maPmInsListDetailDAO) {
		this.maPmInsListDetailDAO = maPmInsListDetailDAO;
	}

	public MaPmMstrListDAO getMaPmMstrListDAO() {
		return maPmMstrListDAO;
	}

	public void setMaPmMstrListDAO(MaPmMstrListDAO maPmMstrListDAO) {
		this.maPmMstrListDAO = maPmMstrListDAO;
	}

	public CommRevDAO getCommRevDAO() {
		return commRevDAO;
	}

	public void setCommRevDAO(CommRevDAO commRevDAO) {
		this.commRevDAO = commRevDAO;
	}

	public WorkPmiPointListDAO getWorkPmiPointListDAO() {
		return workPmiPointListDAO;
	}

	public void setWorkPmiPointListDAO(WorkPmiPointListDAO workPmiPointListDAO) {
		this.workPmiPointListDAO = workPmiPointListDAO;
	}

	public MaWoSchedListDAO getMaWoSchedListDAO() {
		return maWoSchedListDAO;
	}

	public void setMaWoSchedListDAO(MaWoSchedListDAO maWoSchedListDAO) {
		this.maWoSchedListDAO = maWoSchedListDAO;
	}

	public WorkPmListEquipDetailDAO getWorkPmListEquipDetailDAO() {
		return workPmListEquipDetailDAO;
	}

	public void setWorkPmListEquipDetailDAO(WorkPmListEquipDetailDAO workPmListEquipDetailDAO) {
		this.workPmListEquipDetailDAO = workPmListEquipDetailDAO;
	}

	public MaPmMstrDetailDAO getMaPmMstrDetailDAO() {
		return maPmMstrDetailDAO;
	}

	public void setMaPmMstrDetailDAO(MaPmMstrDetailDAO maPmMstrDetailDAO) {
		this.maPmMstrDetailDAO = maPmMstrDetailDAO;
	}

	public MaPmMstrDetailDTO findDetail(String eqCtgId, User user)throws Exception
    {
        return maPmMstrDetailDAO.findDetail(eqCtgId,user);
    }
	
	public int insertDetail(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {   
		maPmMstrDetailDAO.insertDetail(maPmMstrDetailDTO);
		
		if("Y".equals(maPmMstrDetailDTO.getIsActive())){
    		maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
    		return maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
    	}else{
    		return 0;
    	}
    }
	
	public String checkDetail(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception
    {  
		return maPmMstrDetailDAO.checkDetail(maPmMstrDetailDTO, user);
    }
	
	public String checkEquip(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception
    {  
		return maPmMstrDetailDAO.checkEquip(maPmMstrDetailDTO, user);
    }
	
	public int updateDetail(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
		int rtnValue = 0;
		rtnValue += maPmMstrDetailDAO.updateDetail(maPmMstrDetailDTO);
		
		// 기존 작업예정일과 입력한 작업예정일이 다른경우 TAPMEQUIP테이블에 Update
		if(!(maPmMstrDetailDTO.getLastSchDate()).equals(maPmMstrDetailDTO.getInitWrkDate()))
		{
			rtnValue += workPmListEquipDetailDAO.updateInitWrkDate(maPmMstrDetailDTO.getInitWrkDate(), maPmMstrDetailDTO.getCompNo(), maPmMstrDetailDTO.getPmId());
		}
		
		if("N".equals(maPmMstrDetailDTO.getIsActive())){
			String[] pmEquipId = maPmMstrDetailDAO.findPmEquipIdList(maPmMstrDetailDTO.getCompNo(),maPmMstrDetailDTO.getPmId());
			
			for(String id : pmEquipId)
	        {
				maPmMstrDetailDAO.deletePmWo(maPmMstrDetailDTO.getCompNo(),maPmMstrDetailDTO.getPmId(), id);
	        }
			return 0;
    	}else if("Y".equals(maPmMstrDetailDTO.getIsActive())){
    		rtnValue += maPmMstrDetailDAO.updateLastSchedDate(maPmMstrDetailDTO.getCompNo(), maPmMstrDetailDTO.getPmId());
    		
    		maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
    		maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
    	}
		
		return rtnValue;
    }
	
	/**
	 * Update point ref. 비행후검사 결재 완료후 호출필요
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 *
	 */
	public void updatePointRefVal(String pmId, String pminslistId, User user) {
		// 비행검사 결과 - 비행검사항목(결과반영) 목록
		List<Map<String,String>> pmRsltList = maPmMstrDetailDAO.findPointRsltList(pminslistId, user);
		if(pmRsltList.isEmpty()) return;

		//결제된 점검 PMMSTR의 설비를 조회...
		String[] equipIdArr = maPmMstrDetailDAO.findEquipList(pmId, user);
		
		for(String equipId : equipIdArr) {
			//PM MSTR 찾기 by one equip id (is_lastversion, reversion_status, is_active)
			List<Map> pmMstrList = maPmMstrDetailDAO.findPmList(equipId, pminslistId, user);

			String oldPmId;
			CommRevCommonDTO commRevCommonDTO = new CommRevCommonDTO();
			
			for(Map pmMstr : pmMstrList) {
				String workKind = String.valueOf(pmMstr.get("WORKKIND"));
				// 비행사후점검, 기술성능기록부, 일상점검, 성능점검, 성능확인점검만 진행.
				if(CommonUtil.isNullCheck(workKind) || "FUNCINS".equals(workKind)
													|| "FUNCINFO".equals(workKind)
													|| "FPOSINS".equals(workKind) ) {
					oldPmId = pmMstr.get("PMID").toString();

					//Start Revision
					String newPmId = maPmMstrDetailDAO.getNextSequence("SQAPM_ID");
					String revhistId = maPmMstrDetailDAO.getNextSequence("SQAREVISIONHIST_ID");

					commRevCommonDTO.setCompNo(user.getCompNo());
					commRevCommonDTO.setObjectId(newPmId);
                    commRevCommonDTO.setOldObjectId(oldPmId);
					commRevCommonDTO.setRevisionhistId(revhistId);
					commRevCommonDTO.setRevisionStatusId("C");
					commRevCommonDTO.setRevisionObjType("PMSTD");
					commRevCommonDTO.setRevisionType("R");
					commRevCommonDTO.setRevisionGenType("FLYINSPM"); //비행후검사 변경 필요
					commRevCommonDTO.setWrkEmpId(user.getEmpId());
					commRevCommonDTO.setRevDesc("비행검사 사후 결과적용");

					commRevDAO.copyRevHist(commRevCommonDTO, oldPmId);

					//pm master COPY
					maPmMstrListDAO.insertCopyDetail(commRevCommonDTO, "", user, false);
					//pm point COPY
					maPmMstrListDAO.insertCopyPoint(newPmId, oldPmId, user);
					//pm evt Schd insert
					maPmMstrListDAO.insertCopyEvtSchd(newPmId, oldPmId, user);
					//pm equip COPY
					maPmMstrListDAO.insertCopyEquip(newPmId, oldPmId, user);
					//pm steq point COPY
					maPmMstrListDAO.insertCopyStEqPoint(newPmId, oldPmId, user);
					//기존 PM revision 상태 변경
					commRevDAO.updatePm(oldPmId, user.getCompNo(), "N", "C");
					commRevDAO.updatePm(newPmId, user.getCompNo(), "Y", "C");

					List<Map<String,String>> pmPointList = maPmMstrDetailDAO.findPointList(newPmId);
					for(Map<String,String> point : pmPointList) {
						String pmPointNo = String.valueOf(point.get("pmPointNo"));

						for(Map<String,String> rsltPoint : pmRsltList) {
							if(pmPointNo !=null && pmPointNo.equals(rsltPoint.get("pmPointNo").toString())) {
								//기술성능기록부이면 기준값 백업, 표준치 수정
								if("FUNCINFO".equals(String.valueOf(pmMstr.get("WORKKIND")))) {
									maPmMstrDetailDAO.updatePmMstrPointBasisValBack(newPmId, pmPointNo, rsltPoint);
									maPmMstrDetailDAO.updateStEqPointRefVal(newPmId, pmPointNo, rsltPoint, user);
								}else {
									//새로 생성된 PM Mstr 항목 기준값 수정
									maPmMstrDetailDAO.updatePmMstrPointRefVal(newPmId, pmPointNo, rsltPoint);
								}
							}
						} // end for

					}// end for

				}// end if

			}// end for

		}// end for
	}
	
	public void updatePointRefValByPmMstr(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception{
		String newFuncinfoPmId = maPmMstrDetailDTO.getPmId();
		List<Map<String,String>> pmPointList = maPmMstrDetailDAO.findPointList(newFuncinfoPmId);
		String[] equipIdArr = maPmMstrDetailDAO.findEquipList(newFuncinfoPmId, user);
		
		for(String equipId : equipIdArr) {
			//PM MSTR 찾기 by one equip id (is_lastversion, reversion_status, is_active)
			List<Map> pmMstrList = maPmMstrDetailDAO.findPmList(equipId, "", user);

			String oldPmId;
			CommRevCommonDTO commRevCommonDTO = new CommRevCommonDTO();

			// 기술성능기록부는 제외하고 동일 설비 사용중 기준서 모두 개정.
			for(Map pmMstr : pmMstrList) {
				String workKind = String.valueOf(pmMstr.get("WORKKIND"));
				if(!"FUNCINFO".equals(workKind)) {
					oldPmId = pmMstr.get("PMID").toString();
					
					//Start Revision
					String newPmId = maPmMstrDetailDAO.getNextSequence("SQAPM_ID");
					String revhistId = maPmMstrDetailDAO.getNextSequence("SQAREVISIONHIST_ID");
					
					commRevCommonDTO.setCompNo(user.getCompNo());
					commRevCommonDTO.setObjectId(newPmId);
					commRevCommonDTO.setOldObjectId(oldPmId);
					commRevCommonDTO.setRevisionhistId(revhistId);
					commRevCommonDTO.setRevisionStatusId("C");
					commRevCommonDTO.setRevisionObjType("PMSTD");
					commRevCommonDTO.setRevisionType("R");
					commRevCommonDTO.setRevisionGenType("STWRKPM"); // 기술성능기록부 수정 으로 변경 필요
					commRevCommonDTO.setWrkEmpId(user.getEmpId());
					commRevCommonDTO.setRevDesc("기술성능기록부 개정");

					commRevDAO.copyRevHist(commRevCommonDTO, oldPmId);
					
					//pm master COPY
					maPmMstrListDAO.insertCopyDetail(commRevCommonDTO, "", user, false);
					//pm point COPY 
					maPmMstrListDAO.insertCopyPoint(newPmId, oldPmId, user);
					//pm equip COPY
					maPmMstrListDAO.insertCopyEquip(newPmId, oldPmId, user);
					//기존 PM revision 상태 변경
					commRevDAO.updatePm(oldPmId, user.getCompNo(), "N", "C");
					commRevDAO.updatePm(newPmId, user.getCompNo(), "Y", "C");

					// 일정 보정
					maPmMstrDetailDAO.updateLastSchedDate(user.getCompNo(), newPmId);
					// 기존 PM 일정 생성
					maPmMstrDetailDTO.setPmId(newPmId);
					maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
					maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
				}//end if
			}

			// 기술성능기록부 제외 모든 기준서 최대,최소,표준 등 변경
			for(Map<String,String> pmPoint : pmPointList)
			{
				//update all point of Master with Same Equipment  //pm_point_id(FINFO), pm_point_no(FINFO), equip_id(FINFO)
				String pmPointId = String.valueOf(pmPoint.get("pmPointId"));
				String pmPointNo = String.valueOf(pmPoint.get("pmPointNo"));
				maPmMstrDetailDAO.updatePointWithEquip(pmPointId, pmPointNo, equipId);
			}
		}
	}
	
	/**
	 * 특정일자(date)로 스케쥴 생성 
	 * @author  hankyul
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pmId
	 * @param date
	 * @param user
	 */
	public String[] insertSchedDate(String equipId, String pmType, String workKind, String date, User user)
	{
		String[] pmIdArr = maPmMstrDetailDAO.findPmIdArr(equipId, pmType, workKind, user);
		
		String[] pminsSchedId = new String[pmIdArr.length];
		
		for(int i=0; i < pmIdArr.length; i++){
			pminsSchedId[i] = insertPminsSched(pmIdArr[i], date, user);
			if("EINS".equals(pmType))
			{
				maPmMstrDetailDAO.insertEventSched(pmIdArr[i], pminsSchedId[i], date, user.getCompNo());
			}
		}
		
		return pminsSchedId;
	}
	
	public String insertPminsSched(String pmId, String date, User user)
	{
		String pminsSchedId = maPmMstrDetailDAO.getNextSequence("SQAPMINSSCHED_ID");
		
		maPmMstrDetailDAO.insertPminsSched(pminsSchedId, pmId, date, "", user);
		maPmMstrDetailDAO.createPminsSched(pminsSchedId, user);
		
		return pminsSchedId;
	}
	
	public String insertPmSched(String pmId, String date, User user)
	{
		String pmSchedId = maPmMstrDetailDAO.getNextSequence("SQAPMSCHED_ID");
		
		maPmMstrDetailDAO.insertPmSched(pmSchedId, pmId, date, user);
		maPmMstrDetailDAO.createPmSched(pmSchedId, user);
		
		return pmSchedId;
	}
	
	public String insertPminsSched(String pmId, String date, String remark, String flyInsType, String pmType, User user)
	{
		String pminsSchedId = maPmMstrDetailDAO.getNextSequence("SQAPMINSSCHED_ID");
		
		maPmMstrDetailDAO.insertPminsSched(pminsSchedId, pmId, date, flyInsType, user);
		
		if("EINS".equals(pmType)) {
			try {
				this.spPmMakeToPmi(pminsSchedId, pmId, user);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else {
			maPmMstrDetailDAO.createPminsSched(pminsSchedId, user);
		}
		
		maPmMstrDetailDAO.updatePminslist(pminsSchedId, remark);
		
		return pminsSchedId;
	}
	
	private void spPmMakeToPmi(String pminsSchedId, String pmId, User user) throws Exception {

		MaPmInsListDetailDTO maPmInsListDetailDTO = new MaPmInsListDetailDTO();

		maPmInsListDetailDTO = maPmInsListDetailDAO.findSchedDetail(pminsSchedId, user);
		
		maPmInsListDetailDTO.setPminslistId(maPmInsListDetailDAO.getNextSequence("SQAPMINSLIST_ID"));
		maPmInsListDetailDAO.insertPminslist(maPmInsListDetailDTO, user);
		maPmInsListDetailDAO.insertPminspoint(maPmInsListDetailDTO, user);
		maPmInsListDetailDAO.updatePminssched(maPmInsListDetailDTO, user);
	}
	
	/*
	 * Update check point of Preventive Maintenance for FINFO
	 */
	public void updateFinfoPoint(MaPmMstrDetailDTO maPmMstrDetailDTO, User user)
	{
		List<Map<String,String>> pmPointList = maPmMstrDetailDAO.findPointList(maPmMstrDetailDTO.getPmId());
		String[] equipList = maPmMstrDetailDAO.findEquipList(maPmMstrDetailDTO.getPmId(), user);

		for(String equipId : equipList)
		{			 
			for(Map<String,String> pmPoint : pmPointList)
			{
				//update all point of Master with Same Equipment  //pm_point_id(FINFO), pm_point_no(FINFO), equip_id(FINFO)
			    String pmPointId = String.valueOf(pmPoint.get("pmPointId"));
			    String pmPointNo = String.valueOf(pmPoint.get("pmPointNo"));
				maPmMstrDetailDAO.updatePointWithEquip(pmPointId, pmPointNo, equipId);				
			}
		}
	}

    @Override
    public String valNoPointWork(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception
    {
        String rtnMsg = "-1";
        String pmId = maPmMstrDetailDTO.getPmId();
        
        Integer integerWorkNumber = Integer.parseInt(maPmMstrDetailDTO.getWorkNumber());
        int workNumber = integerWorkNumber.intValue();

        List<ListOrderedMap> zworkNumList = maPmMstrDetailDAO.findZworkNumList(pmId, user);
        
        boolean hasZero = false;
        for (ListOrderedMap map : zworkNumList) {
            BigDecimal value = (BigDecimal) map.get("ZWORK_NUMBER");
            if (value != null && value.intValue() == 0) {
                hasZero = true;
                break;
            }
        }
        
        if (!hasZero) {
            for (int i = 1; i <= workNumber; i++) {
                boolean found = false;
                for (ListOrderedMap map : zworkNumList) {
                    BigDecimal value = (BigDecimal) map.get("ZWORK_NUMBER");
                    if (value != null && value.intValue() == i) {
                        found = true;
                        break;
                    }
                }
                
                if (!found) {
                    rtnMsg = "작업회차가 일일 작업 횟수만큼 등록되지 않았습니다";
                    break;
                }
            }
        }
        
        return rtnMsg;
    
    }

}
