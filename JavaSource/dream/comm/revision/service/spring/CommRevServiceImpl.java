package dream.comm.revision.service.spring;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import common.bean.MwareConfig;
import common.bean.User;
import common.file.FileUploadUtil;
import dream.asset.list.dao.MaEqMstrListDAO;
import dream.comm.revision.dao.CommRevDAO;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.comm.revision.form.CommRevForm;
import dream.comm.revision.service.CommRevService;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dao.MaPmMstrListDAO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import dream.work.pm.list.service.MaPmMstrDetailService;
import dream.work.pm.std.dao.MaStdPointHdrListDAO;
import enhance.kac.edu.course.dao.EduCourseListDAO;
import enhance.kac.edu.yearplan.dao.EduYearPlanHdrListDAO;

/**
 * 상세 serviceimpl 
 * @author  jung7126
 * @version $Id: CommRevServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="commRevServiceTarget"
 * @spring.txbn id="commRevService"
 * @spring.property name="commRevDAO" ref="commRevDAO"
 * @spring.property name="maPmMstrListDAO" ref="maPmMstrListDAO"
 * @spring.property name="maPmMstrDetailDAO" ref="maPmMstrDetailDAO"
 * @spring.property name="maEqMstrListDAO" ref="maEqMstrListDAO"
 * @spring.property name="maStdPointHdrListDAO" ref="maStdPointHdrListDAO"
 * @spring.property name="eduYearPlanHdrListDAO" ref="eduYearPlanHdrListDAO"
 * @spring.property name="eduCourseListDAO" ref="eduCourseListDAO"
 * @spring.property name="maPmMstrDetailService" ref="maPmMstrDetailService"
 */
public class CommRevServiceImpl implements CommRevService
{
    private CommRevDAO commRevDAO = null;
    private MaPmMstrListDAO maPmMstrListDAO = null;
    private MaPmMstrDetailDAO maPmMstrDetailDAO = null;
    private MaEqMstrListDAO maEqMstrListDAO = null;
    private MaStdPointHdrListDAO maStdPointHdrListDAO = null;
    private EduYearPlanHdrListDAO eduYearPlanHdrListDAO = null;
    private EduCourseListDAO eduCourseListDAO = null;
    
    private MaPmMstrDetailService maPmMstrDetailService = null;
    
    
	public MaPmMstrDetailService getMaPmMstrDetailService() {
		return maPmMstrDetailService;
	}
	public void setMaPmMstrDetailService(MaPmMstrDetailService maPmMstrDetailService) {
		this.maPmMstrDetailService = maPmMstrDetailService;
	}
	public MaStdPointHdrListDAO getMaStdPointHdrListDAO() {
		return maStdPointHdrListDAO;
	}
	public void setMaStdPointHdrListDAO(MaStdPointHdrListDAO maStdPointHdrListDAO) {
		this.maStdPointHdrListDAO = maStdPointHdrListDAO;
	}
    public MaEqMstrListDAO getMaEqMstrListDAO() {
		return maEqMstrListDAO;
	}
	public void setMaEqMstrListDAO(MaEqMstrListDAO maEqMstrListDAO) {
		this.maEqMstrListDAO = maEqMstrListDAO;
	}
	public MaPmMstrDetailDAO getMaPmMstrDetailDAO() {
		return maPmMstrDetailDAO;
	}
	public void setMaPmMstrDetailDAO(MaPmMstrDetailDAO maPmMstrDetailDAO) {
		this.maPmMstrDetailDAO = maPmMstrDetailDAO;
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
	public EduYearPlanHdrListDAO getEduYearPlanHdrListDAO()
    {
        return eduYearPlanHdrListDAO;
    }
    public void setEduYearPlanHdrListDAO(
            EduYearPlanHdrListDAO eduYearPlanHdrListDAO)
    {
        this.eduYearPlanHdrListDAO = eduYearPlanHdrListDAO;
    }
    public EduCourseListDAO getEduCourseListDAO()
    {
        return eduCourseListDAO;
    }
    public void setEduCourseListDAO(EduCourseListDAO eduCourseListDAO)
    {
        this.eduCourseListDAO = eduCourseListDAO;
    }
    
    public CommRevForm findDetail(CommRevForm commRevForm, User user) throws Exception{
	    CommRevCommonDTO commRevCommonDTO= commRevDAO.findDetail(commRevForm.getCommRevCommonDTO(), user);
	    commRevForm.setCommRevCommonDTO(commRevCommonDTO);
		return commRevForm;
	}
	
	public int insertRegislate(CommRevForm commRevForm,User user) throws Exception
    {   
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(user.getUserId());
        commRevCommonDTO.setCompNo(user.getCompNo());
        
		int result=0;
		
		String revhistId = commRevDAO.getNextSequence("SQAREVISIONHIST_ID");
		commRevCommonDTO.setRevisionhistId(revhistId);
		// 신규 Revision 생성
		commRevDAO.insertRevHist(commRevCommonDTO);
		
		
		if("PMSTD".equals(commRevCommonDTO.getRevisionObjType()))
    	{
			result += commRevDAO.insertPm(commRevCommonDTO);
			
			if("FUNCINS".equals(commRevCommonDTO.getWorkKindGrp()))
			{
				result += commRevDAO.insertPmPoint(commRevCommonDTO);
			}
    	}
		else if("ASSET".equals(commRevCommonDTO.getRevisionObjType()))
		{
			if("MD".equals(commRevCommonDTO.getEqCtgTypeId())){
				commRevDAO.insertMold(commRevCommonDTO);
			}else if("TL".equals(commRevCommonDTO.getEqCtgTypeId())){
				commRevDAO.insertTool(commRevCommonDTO);
			}else if("BD".equals(commRevCommonDTO.getEqCtgTypeId())){
				commRevDAO.insertBuilding(commRevCommonDTO);
			}else if("PT".equals(commRevCommonDTO.getEqCtgTypeId())){
				commRevDAO.insertDevice(commRevCommonDTO);
			}
			
			result += commRevDAO.insertAsset(commRevCommonDTO);
		}
		else if("STWRK".equals(commRevCommonDTO.getRevisionObjType()))
		{
			commRevDAO.insertStwrk(commRevCommonDTO);
		}
		else if("EDUYEAR".equals(commRevCommonDTO.getRevisionObjType()))
        {
            commRevDAO.insertEduYear(commRevCommonDTO);
        }
		else if("EDUCOURSE".equals(commRevCommonDTO.getRevisionObjType()))
		{
		    commRevDAO.insertEduCourse(commRevCommonDTO);
		}
		return result;
    }
	
	public int insertRevision(CommRevForm commRevForm, User loginUser) throws Exception
    {   
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(loginUser.getUserId());
        commRevCommonDTO.setCompNo(loginUser.getCompNo());
        
		int result=0;
		
		String revhistId = commRevDAO.getNextSequence("SQAREVISIONHIST_ID");
		commRevCommonDTO.setRevisionhistId(revhistId);
		
		String compNo = loginUser.getCompNo();
		String newSeq = commRevCommonDTO.getObjectId();
		String id = commRevCommonDTO.getOldObjectId();
		
		// 신규 Revision 생성
		commRevDAO.insertRevHist(commRevCommonDTO);
		
		if("PMSTD".equals(commRevCommonDTO.getRevisionObjType()))
	    {
			//기존 PM revision 상태 변경
			commRevDAO.updatePm(id, compNo, "Y", "P");
			//pm master COPY
			result += maPmMstrListDAO.insertCopyDetail(commRevCommonDTO, "", loginUser, false);
			//pm equip COPY
			result += maPmMstrListDAO.insertCopyEquip(newSeq, id, loginUser);
			//pm evt Schd insert
    		result += maPmMstrListDAO.insertCopyEvtSchd(newSeq, id, loginUser);
			//pm point COPY 
			result += maPmMstrListDAO.insertCopyPoint(newSeq, id, loginUser);
    		//pm steq point COPY
    		result += maPmMstrListDAO.insertCopyStEqPoint(newSeq, id, loginUser);
	    }
		else if("ASSET".equals(commRevCommonDTO.getRevisionObjType()))
	    {
			//기존 설비 revision 상태 변경
			commRevDAO.updateAsset(id, compNo, "Y", "P");
			
			result += maEqMstrListDAO.insertCopyDetail(newSeq, id, revhistId, "P", loginUser, "N");
			result += maEqMstrListDAO.insertCopyEqAsmb(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqMold(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqTool(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqBuilding(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqSpec(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqPart(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqAsset(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqItems(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqVendor(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqDevice(newSeq, id, loginUser);
			result += maEqMstrListDAO.insertCopyEqHist(newSeq, id, loginUser);
	        
	        maEqMstrListDAO.SP_IF_UPD_TXEQUIPMENT(newSeq,loginUser);
	    }
		else if("STWRK".equals(commRevCommonDTO.getRevisionObjType()))
	    {
			//기존 설비 revision 상태 변경
			commRevDAO.updateStwrk(id, compNo, "Y", "P");
			
			result += maStdPointHdrListDAO.insertCopyDetail(newSeq, id, revhistId, "P", loginUser, "N");
			result += maStdPointHdrListDAO.insertCopyPoint(newSeq, id, loginUser, "N");
			result += maStdPointHdrListDAO.insertCopyWoType(newSeq, id, loginUser);
			result += maStdPointHdrListDAO.insertCopyWork(newSeq, id, loginUser);
			result += maStdPointHdrListDAO.insertCopyPart(newSeq, id, loginUser);
	    }
	    else if("EDUYEAR".equals(commRevCommonDTO.getRevisionObjType()))
	    {
	    	//기존 설비 revision 상태 변경
	    	commRevDAO.updateEduYear(id, compNo, "Y", "P");
          
	    	result += eduYearPlanHdrListDAO.insertCopyDetail(newSeq, id, revhistId, "P", loginUser, "N");
	    	result += eduYearPlanHdrListDAO.insertCopyCrs(newSeq, id, loginUser);
	    }
	    else if("EDUCOURSE".equals(commRevCommonDTO.getRevisionObjType()))
        {
            commRevDAO.updateEduCourse(id, compNo, "Y", "P");
            
            result += eduCourseListDAO.insertCopyDetail(newSeq, id, revhistId, "P", loginUser, "N");
            result += eduCourseListDAO.insertCopyCont(newSeq, id, loginUser);
            result += eduCourseListDAO.insertCopyChild(newSeq, id, loginUser);
            result += eduCourseListDAO.insertCopyCert(newSeq, id, loginUser);
            result += eduCourseListDAO.insertCopyEq(newSeq, id, loginUser);
            result += eduCourseListDAO.insertCopyManul(newSeq, id, loginUser);
        }
		
		//첨부문서 COPY
		copyDocument(commRevCommonDTO, id, loginUser);
		
		return result;
    }
	
	public int completeRegislate(CommRevForm commRevForm,User user) throws Exception
    {
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(user.getUserId());
        commRevCommonDTO.setCompNo(user.getCompNo());
        
		int result = 0;
		
		String revisionhistId = commRevCommonDTO.getRevisionhistId();
		String compNo = commRevCommonDTO.getCompNo();
		String objectId = commRevCommonDTO.getObjectId();
		String isActive = commRevCommonDTO.getIsActive();
		
		// Revision History Update. 제개정완료(=C), 결재완료(=CMP)
		commRevDAO.updateRevHist(revisionhistId, "C", "CMP", compNo);
		
		if("PMSTD".equals(commRevCommonDTO.getRevisionObjType()))
		{
			// PM Update
			result += commRevDAO.updatePm(objectId, compNo, "Y", "C");
			
			if("Y".equals(isActive))
			{
				// 기존 PM 일정 생성
				MaPmMstrDetailDTO maPmMstrDetailDTO = setPmDetailDTO(commRevCommonDTO);
				maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
				maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);	
			}
		}
		else if("ASSET".equals(commRevCommonDTO.getRevisionObjType()))
		{
			// PM Update
			result += commRevDAO.updateAsset(objectId, compNo, "Y", "C");
		}
		else if("STWRK".equals(commRevCommonDTO.getRevisionObjType()))
		{
			commRevDAO.updateStwrk(objectId, compNo, "Y", "C");
		}
		else if("EDUYEAR".equals(commRevCommonDTO.getRevisionObjType()))
        {
            commRevDAO.updateEduYear(objectId, compNo, "Y", "C");
        }
		else if("EDUCOURSE".equals(commRevCommonDTO.getRevisionObjType()))
		{
		    commRevDAO.updateEduCourse(objectId, compNo, "Y", "C");
		}
		
		return result;
    }
	
	/**
	 * PM Mstr 재개정 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param oldPmId
	 * @param stwrkNo
	 * @param compNo
	 * @param user
	 * @return
	 */
	private String pmMstrRevision(String oldPmId, String stwrkNo, String compNo, User user)
	{
		CommRevCommonDTO commRevCommonDTO = new CommRevCommonDTO();
		
		String newPmId = commRevDAO.getNextSequence("SQAPM_ID");
		String revhistId = commRevDAO.getNextSequence("SQAREVISIONHIST_ID");
		
		commRevCommonDTO.setObjectId(newPmId);
		commRevCommonDTO.setOldObjectId(oldPmId);
		commRevCommonDTO.setRevisionhistId(revhistId);
		commRevCommonDTO.setRevisionStatusId("C");
		commRevCommonDTO.setRevisionObjType("PMSTD");
		commRevCommonDTO.setRevisionType("R");
		commRevCommonDTO.setRevisionGenType("STWRKPM");
		commRevCommonDTO.setWrkEmpId(user.getEmpId());
		
		commRevDAO.copyRevHist(commRevCommonDTO, oldPmId);
		
		//pm master COPY
		maPmMstrListDAO.insertCopyDetail(commRevCommonDTO, "", user, false);
		//pm point COPY 
		maPmMstrListDAO.insertCopyPoint(newPmId, oldPmId, user);
		//pm equip COPY
		maPmMstrListDAO.insertCopyEquip(newPmId, oldPmId, user);
		//기존 PM revision 상태 변경
		commRevDAO.updatePm(oldPmId, compNo, "N", "C");
		commRevDAO.updatePm(newPmId, compNo, "Y", "C");

		
		return newPmId;
		
	}
	
	public int completeRevision(CommRevForm commRevForm,User user) throws Exception
    {
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(user.getUserId());
        commRevCommonDTO.setCompNo(user.getCompNo());
        
		int result = 0;
		
		String compNo = commRevCommonDTO.getCompNo();
		String oldObjectId = "";
		String newObjectId = commRevCommonDTO.getObjectId();
		String isActive = commRevCommonDTO.getIsActive();
		
		// Revision History Update
		commRevDAO.updateRevHist(commRevCommonDTO.getRevisionhistId(), "C", "CMP", compNo);
		
		if("PMSTD".equals(commRevCommonDTO.getRevisionObjType()))
		{
			MaPmMstrDetailDTO maPmMstrDetailDTO = setPmDetailDTO(commRevCommonDTO);
			
			// 개정전 점검데이터 조회
			List<Map<String, Object>> oldListMap = commRevDAO.findOldPm(commRevCommonDTO.getObjectNo(), compNo);
			
			oldObjectId = String.valueOf(oldListMap.get(0).get("OBJID"));
			String woType = String.valueOf(oldListMap.get(0).get("WOTYPE"));
			String pmType = String.valueOf(oldListMap.get(0).get("PMTYPE"));
			String oldCycle = String.valueOf(oldListMap.get(0).get("CYCLE"));
			String oldPeriodType = String.valueOf(oldListMap.get(0).get("PERIODTYPE"));
			String workKind = String.valueOf(oldListMap.get(0).get("WORKKIND"));
			String oldDow = String.valueOf(oldListMap.get(0).get("DOW"));
			String oldWeekNd = String.valueOf(oldListMap.get(0).get("WEEKND"));
			String oldInitWrkDate = String.valueOf(oldListMap.get(0).get("INITWRKDATE"));
			String oldWorkNumber = String.valueOf(oldListMap.get(0).get("WORKNUMBER"));
			String oldWrkCalListId = String.valueOf(oldListMap.get(0).get("WRKCALLISTID"));
			String oldIsActive = String.valueOf(oldListMap.get(0).get("ISACTIVE"));
			
			// PM Update(사용여부, 제개정완료)
			result += commRevDAO.updatePm(oldObjectId, compNo, "N", "C");
			result += commRevDAO.updatePm(newObjectId, compNo, "Y", "C");
			
			if("N".equals(isActive))
			{
				// 기존 PM 일정 삭제
				String[] oldPmEquipIdArr = maPmMstrDetailDAO.findPmEquipIdList(compNo, oldObjectId);
				for(String oldPmEquipId : oldPmEquipIdArr)
		        {
					// 사용여부가  "N"인 점검의 TAPMEQUIP테이블의 last_sch_date, next_sch_date 값을 오늘날짜로 변경.
					result += commRevDAO.updatePmEquip(oldPmEquipId, compNo);
					
					if("PMI".equals(woType))
					{
						if("DINS".equals(pmType))
						{
							result += maPmMstrDetailDAO.deletePmInsD(compNo, oldObjectId, oldPmEquipId);
						}
						else
						{
							result += maPmMstrDetailDAO.deletePmIns(compNo, oldObjectId, oldPmEquipId);
						}
					}
					else
					{
						result += maPmMstrDetailDAO.deletePmWo(compNo, oldObjectId, oldPmEquipId);
					}
		        }
			}
			else
			{
				//기술성능기록부가 아닌경우
				if(!"FUNCINFO".equals(workKind))
				{
					// 개정한 점검데이터조회
					List<Map<String, Object>> newListMap = commRevDAO.findNewPm(commRevCommonDTO.getObjectId(), compNo);
					
					String newCycle = String.valueOf(newListMap.get(0).get("CYCLE"));
					String newPeriodType = String.valueOf(newListMap.get(0).get("PERIODTYPE"));
					String newDow = String.valueOf(newListMap.get(0).get("DOW"));
					String newWeekNd = String.valueOf(newListMap.get(0).get("WEEKND"));
					String newInitWrkDate = String.valueOf(newListMap.get(0).get("INITWRKDATE"));
					String newWorkNumber = String.valueOf(newListMap.get(0).get("WORKNUMBER"));
					String newWrkCalListId = String.valueOf(newListMap.get(0).get("WRKCALLISTID"));
					String newIsActive = String.valueOf(newListMap.get(0).get("ISACTIVE"));
					
					// 주기(cycle, period), 요일(dow, weekNd), 최초작업예정일(initWrkDate), 근무달력(wrkCalListId), 회차(workNumber), 사용여부(isActive) 변경이 없는 개정의 경우 
					// 기존 일정의 tapminssched 의 pm_id와  pmequip_id 만 개정한 ID 로 업데이트함.
					if(oldCycle.equals(newCycle) 
							&& oldPeriodType.equals(newPeriodType)
							&& oldDow.equals(newDow) 
							&& oldWeekNd.equals(newWeekNd)
							&& oldInitWrkDate.equals(newInitWrkDate) 
							&& oldWorkNumber.equals(newWorkNumber)
							&& oldWrkCalListId.equals(newWrkCalListId)
							&& oldIsActive.equals(newIsActive)
							)
					{
						//일상점검인 경우
						if("DINS".equals(pmType))
						{
							// 기존 PM 일정 삭제
//							String[] pmEquipIdArr = maPmMstrDetailDAO.findPmEquipIdList(compNo, newObjectId);
//							for(String pmEquipId : pmEquipIdArr)
//					        {
//								result += maPmMstrDetailDAO.deletePmInsD(compNo, oldObjectId, pmEquipId);
//					        }
							maPmMstrDetailDAO.updateLastSchedDate(compNo, newObjectId);
							
							maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
							maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
						}
						// 일상점검 이외의 점검
						else
						{
							// 기존 PM 일정 Update
							String[] newPmEquipIdArr = maPmMstrDetailDAO.findPmEquipIdList(compNo, newObjectId);
							for(String newPmEquipId : newPmEquipIdArr)
					        {
								// 비행검사 본검사와 사전,사후,결과레포트 점검일정을 하나로 묶으면서 점검일정 재생성이 아닌 Update가 필요했음.
								result += commRevDAO.updatePmiSched(oldObjectId, newObjectId, newPmEquipId, compNo);
								// 점검결과 입력 헤더(TAPMINSLIST)와 항목(TAPMINSPOINT) 테이블은 update 가 필요없으므로 삭제후 재생성.
								result += commRevDAO.deletePmins(oldObjectId, newObjectId, newPmEquipId, compNo);
								result += commRevDAO.createPmins(oldObjectId, newObjectId, newPmEquipId, compNo);
								
//								result += commRevDAO.updatePminsList(oldObjectId, newObjectId, pmEquipId, compNo);
//								result += commRevDAO.updatePminsPoint(oldObjectId, newObjectId, pmEquipId, compNo);
					        }
						}
					}
					// 주기 등 변경이 있는 경우
					else 
					{
						// PM이 비행점검 본검사 인 경우 개정할 때 연관된 사전, 사후, 결과레포트 특별점검 일정 및 일자 삭제. 
						if("FREGINS".equals(workKind))
						{
							commRevDAO.deleteEvtPmMstr(oldObjectId, compNo);
							commRevDAO.deleteEvtPmPoint(oldObjectId, compNo);
							commRevDAO.deleteEvtPmESched(oldObjectId, compNo);
							commRevDAO.deleteEvtPmSched(oldObjectId, compNo);
						}
						
						// 기존 PM 일정 삭제
						String[] pmEquipIdArr = maPmMstrDetailDAO.findPmEquipIdList(compNo, oldObjectId);
						for(String oldPmEquipId : pmEquipIdArr)
				        {
							if("PMI".equals(woType))
							{
//								if("DINS".equals(pmType))
//								{
//									result += maPmMstrDetailDAO.deletePmInsD(compNo, oldObjectId, pmEquipId);
//								}
//								else
//								{
//									result += maPmMstrDetailDAO.deletePmIns(compNo, oldObjectId, pmEquipId);
//								}
							}
							else
							{
								maPmMstrDetailDAO.deletePmWo(compNo, oldObjectId, oldPmEquipId);
							}
				        }
						
						maPmMstrDetailDAO.updateLastSchedDate(compNo, newObjectId);
						
						// 기존 PM 일정 생성
						maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
						maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
					}
				}else { //기술성능기록부 (FUNCINFO)
					maPmMstrDetailService.updatePointRefValByPmMstr(maPmMstrDetailDTO, user);
				}
			}
		}
		else if("ASSET".equals(commRevCommonDTO.getRevisionObjType()))
		{
			oldObjectId = commRevDAO.findOldAsset(commRevCommonDTO.getObjectNo(), compNo);
			
			result += commRevDAO.updateAsset(oldObjectId, compNo, "N", "C");
			result += commRevDAO.updateAsset(newObjectId, compNo, "Y", "C");
		}
		else if("STWRK".equals(commRevCommonDTO.getRevisionObjType()))
		{
			String stwrkNo = commRevCommonDTO.getObjectNo();
			oldObjectId = commRevDAO.findOldStwrk(commRevCommonDTO.getObjectNo(), compNo);
			
			commRevDAO.updateStwrk(oldObjectId, compNo, "N", "C");
			commRevDAO.updateStwrk(newObjectId, compNo, "Y", "C");

			/* 
			// 변경된 점검항목 사용중인 PM조회 및 모두 개정
			String[] pmIdList = commRevDAO.findChangePmId(oldObjectId, newObjectId, compNo);
			Map<String,String> newPmIdMap = new HashMap<String,String>();
			for(String oldPmId : pmIdList)
			{
				String newPmId = commRevDAO.getNextSequence("SQAPM_ID");
				String revhistId = commRevDAO.getNextSequence("SQAREVISIONHIST_ID");
				
				commRevCommonDTO.setObjectId(newPmId);
				commRevCommonDTO.setOldObjectId(oldPmId);
				commRevCommonDTO.setRevisionhistId(revhistId);
				commRevCommonDTO.setRevisionStatusId("C");
				commRevCommonDTO.setRevisionObjType("PMSTD");
				commRevCommonDTO.setRevisionType("R");
				commRevCommonDTO.setRevisionGenType("STWRKPM");
				commRevCommonDTO.setWrkEmpId(user.getEmpId());
				
				commRevDAO.copyRevHist(commRevCommonDTO, oldPmId);
				
				//pm master COPY
				result += maPmMstrListDAO.insertCopyDetail(commRevCommonDTO, "", user, false);
				//pm point COPY 
				result += maPmMstrListDAO.insertCopyPoint(newPmId, oldPmId, user);
				//pm equip COPY
				result += maPmMstrListDAO.insertCopyEquip(newPmId, oldPmId, user);
				//기존 PM revision 상태 변경
				commRevDAO.updatePm(oldPmId, compNo, "N", "C");
				commRevDAO.updatePm(newPmId, compNo, "Y", "C");
				
				newPmIdMap.put(oldPmId, newPmId);
			}
			
			
			// 변경된 표준점검항목 조회
			String[][] stwrkPointList = commRevDAO.findChangePointId(oldObjectId, newObjectId, compNo);
			
			// 변경된 표준점검항목 수정
			if(stwrkPointList.length > 0)
			{
				for(int i=0; i<stwrkPointList.length; i++)
				{
					commRevDAO.updatePmPoint(stwrkPointList[i], compNo);
				}
			}
			
			//추가된 표준점검항목 조회
			List<Map<String,String>> addedStwrkPointList = commRevDAO.findAddedPointList(oldObjectId, newObjectId, compNo);
			//비행본검사일경우 아무것도 안함
			
			//설비종류에 해당하는 특별점검(EINS) PM Mstr 조회 
			List<Map<String,String>> pmList = commRevDAO.findPmList(newObjectId, stwrkNo, compNo);
			String newPmId;
			String pmPointId;
			for(Map<String,String> stwrkPntMap : addedStwrkPointList)
			{
				//비행 전/후검사일 경우 EINS,(FPREINS,FPOSINS),  
				if("Y".equals(stwrkPntMap.get("ISFINS")))
				{
					for(Map<String,String> pmMap : pmList)
					{
						//PM Mstr가 특별검사 사전,사후인 경우 재개정후 항목추가
						if("FPREINS".equals(pmMap.get("WORKKIND")) || "FPOSINS".equals(pmMap.get("WORKKIND")))
						{
							pmPointId = commRevDAO.getNextSequence("SQAPM_POINT_ID");
							//재개정!
							newPmId= pmMstrRevision(pmMap.get("PMID"),stwrkNo, compNo, user);
							//항목 추가 
							commRevDAO.addPmPoint(newPmId, stwrkPntMap.get("STWRKPOINTID"), compNo, pmPointId, pmMap.get("PMEQUIPID"));
							//생성되어 있던 일정을 재개정된 PM Mstr로 붙임.
							commRevDAO.updatePmiSched(pmMap.get("PMID"), newPmId, compNo);
							
							List<Map<String,String>> insschedListId = commRevDAO.findSchedListId(newPmId, compNo);
							
							for(Map<String,String> pminssched : insschedListId)
							{
								//새로 생성된 점검항목을 점검결과항목에 복사.
								commRevDAO.addPmPointToRslt(pmPointId, newPmId, compNo, pminssched.get("PMINSSCHED_ID"), pminssched.get("PMINSLIST_ID"));
							}
						}
					}

					//일반항목(비행전/후검사 포함)일 경우, 마스터 생성
					commRevDAO.execSP_PM_MAKE_MASTER_BYSTDPOINT(compNo, stwrkPntMap.get("STWRKPOINTID"));
				}
				//항목이 비행결과일경우, 비행결과 PM 찾아서 항목 추가해줌. (WORK_KIND:FRSTINS, PM_TYPE :EINS)
				else if("Y".equals(stwrkPntMap.get("ISFINSRSLT")))
				{
					for(Map<String,String> pmMap : pmList)
					{
						//PM Mstr가 특별검사 비행결과인 경우 재개정후 항목추가
						if("FRSTINS".equals(pmMap.get("WORKKIND")))
						{
							//재개정!
							newPmId= pmMstrRevision(pmMap.get("PMID"),stwrkNo, compNo, user);
							
							pmPointId = commRevDAO.getNextSequence("SQAPM_POINT_ID");
							//점검항목 새로 생긴 PM Mstr에 추가 
							commRevDAO.addPmPoint(newPmId, stwrkPntMap.get("STWRKPOINTID"), compNo, pmPointId, pmMap.get("PMEQUIPID"));
							
							//생성되어 있던 일정을 재개정된 PM Mstr로 붙임.
							commRevDAO.updatePmiSched(pmMap.get("PMID"), newPmId, compNo);
							
							List<Map<String,String>> insschedListId = commRevDAO.findSchedListId(newPmId, compNo);
							
							for(Map<String,String> pminssched : insschedListId)
							{
								//새로 생성된 점검항목을 점검결과항목에 복사.
								commRevDAO.addPmPointToRslt(pmPointId, newPmId, compNo, pminssched.get("PMINSSCHED_ID"), pminssched.get("PMINSLIST_ID"));
							}
						}
					}
				}
				else
				{
					//일반항목(비행전/후검사 포함)일 경우, 마스터 생성
					commRevDAO.execSP_PM_MAKE_MASTER_BYSTDPOINT(compNo, stwrkPntMap.get("STWRKPOINTID"));
				}
			}
			*/
		}
        else if("EDUYEAR".equals(commRevCommonDTO.getRevisionObjType()))
        {
            oldObjectId = commRevDAO.findOldEduYear(commRevCommonDTO.getObjectNo(), compNo);
            
            commRevDAO.updateEduPlan(oldObjectId, compNo, "N", "C");
            commRevDAO.updateEduPlan(newObjectId, compNo, "Y", "C");
        }		
        else if("EDUCOURSE".equals(commRevCommonDTO.getRevisionObjType()))
        {
            oldObjectId = commRevDAO.findOldEduCourse(commRevCommonDTO.getObjectNo(), compNo);
            
            commRevDAO.updateEduCourse(oldObjectId, compNo, "N", "C");
            commRevDAO.updateEduCourse(newObjectId, compNo, "Y", "C");
        }		
		return result;
    }
	
	public String validRevNo(CommRevForm commRevForm, User user){
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(user.getUserId());
        commRevCommonDTO.setCompNo(user.getCompNo());
        
		return commRevDAO.validRevNo(commRevCommonDTO, user);
	}
	
	public String validObjectNo(CommRevForm commRevForm, User user)
	{
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(user.getUserId());
        commRevCommonDTO.setCompNo(user.getCompNo());
        
		String rtnValue = "";
		
		if("PMSTD".equals(commRevCommonDTO.getRevisionObjType()))
		{
			rtnValue = commRevDAO.validPmNo(commRevCommonDTO, user);
		}
		else if("ASSET".equals(commRevCommonDTO.getRevisionObjType()))
		{
			rtnValue = commRevDAO.validItemNo(commRevCommonDTO, user);
		}
		else if("STWRK".equals(commRevCommonDTO.getRevisionObjType()))
		{
			rtnValue = commRevDAO.validStwrkNo(commRevCommonDTO, user);
		}
		else if("EDUYEAR".equals(commRevCommonDTO.getRevisionObjType()))
        {
            rtnValue = commRevDAO.validEduNo(commRevCommonDTO, user);
        }
		else if("EDUCOURSE".equals(commRevCommonDTO.getRevisionObjType()))
		{
		    rtnValue = commRevDAO.validEduCourseNo(commRevCommonDTO, user);
		}
		
		return rtnValue;
	}
	
	public String chedkPendSched(CommRevForm commRevForm, User user)
	{
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        commRevCommonDTO.setEnterBy(user.getUserId());
        commRevCommonDTO.setCompNo(user.getCompNo());
        
		return commRevDAO.chedkPendSched(commRevCommonDTO, user);
	}
	
	protected MaPmMstrDetailDTO setPmDetailDTO(CommRevCommonDTO commRevCommonDTO)
	{
		MaPmMstrDetailDTO maPmMstrDetailDTO = new MaPmMstrDetailDTO();
		
		maPmMstrDetailDTO.setCompNo(commRevCommonDTO.getCompNo());
		maPmMstrDetailDTO.setPmId(commRevCommonDTO.getObjectId());
		maPmMstrDetailDTO.setEnterBy(commRevCommonDTO.getEnterBy());
		
		return maPmMstrDetailDTO;
	}
	public String selectCustomObjectNo(CommRevForm commRevForm, User user)
	{
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        
		return commRevCommonDTO.getObjectId();
	}
	
	protected void copyDocument(CommRevCommonDTO commRevCommonDTO, String oldObjectId, User user) throws IOException
	{
		String docObjType = "";
		
		if("PMSTD".equals(commRevCommonDTO.getRevisionObjType())) docObjType="";
		else if("ASSET".equals(commRevCommonDTO.getRevisionObjType())) docObjType="EQMSTR";
		else if("STWRK".equals(commRevCommonDTO.getRevisionObjType())) docObjType="STDPOINT";
	    else if("EDUYEAR".equals(commRevCommonDTO.getRevisionObjType())) docObjType="";
	    else if("EDUCOURSE".equals(commRevCommonDTO.getRevisionObjType())) docObjType="";
		
		List<Map<String, String>> docInfoList = commRevDAO.getDocInfo(oldObjectId, docObjType, user);
		
		for(Map<String, String> docInfoMap : docInfoList)
		{
			String oldDocId = String.valueOf(docInfoMap.get("DOCID"));
			String newDocId = commRevDAO.getNextSequence("SQADOC_ID");
			
			commRevDAO.insertCopyObjDoc(oldDocId, newDocId, commRevCommonDTO.getObjectId(), user.getCompNo());
			commRevDAO.insertCopyDocument(oldDocId, newDocId, user.getCompNo());
			
			List<Map<String, String>> docDataInfoList = commRevDAO.getDocDataInfo(oldDocId, docObjType, user);
			
			for(Map<String, String> docDataInfoMap : docDataInfoList)
			{
				String oldDocDataId = String.valueOf(docDataInfoMap.get("DOCDATAID"));
				String nfFilePath = String.valueOf(docDataInfoMap.get("NFFILEPATH"));
				String newDocDataId = commRevDAO.getNextSequence("SQADOCDATA_NO");
				String fileDir = MwareConfig.getFileDir();
				
				String originFilePath = fileDir + nfFilePath + "\\" + oldDocDataId;
				String destFilePath = fileDir + nfFilePath + "\\" + newDocDataId;
				
			    FileUploadUtil.fileCopy(originFilePath, destFilePath);
			    commRevDAO.insertCopyDocData(newDocId, oldDocDataId, newDocDataId, user.getCompNo());
			}
		}
	}
}
