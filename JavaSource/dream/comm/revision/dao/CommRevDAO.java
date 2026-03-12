package dream.comm.revision.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.comm.revision.dto.CommRevCommonDTO;

/**
 * 상세 dao
 * @author jung7126
 * @version $Id: CommRevDAO.java,v 1.0 2015/12/02 08:25:47 jung7126 Exp $
 * @since 1.0
 */
public interface CommRevDAO extends BaseJdbcDaoSupportIntf
{
	/**
     * Detail 조희
     * @author jung7126
     * @version $Id: CommRevDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevDTO
     * @param user
     * @return
     * @throws Exception
     */
    public CommRevCommonDTO findDetail(CommRevCommonDTO commRevCommonDTO, User user) throws Exception;
    
    /**
     * detail insert
     * @author jung7126
     * @version $Id: CommRevDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevDTO
     * @return
     */
    public int insertRevHist(CommRevCommonDTO commRevCommonDTO);
    public int insertPm(CommRevCommonDTO commRevCommonDTO);
    public int insertPmPoint(CommRevCommonDTO commRevCommonDTO);
    public int insertAsset(CommRevCommonDTO commRevCommonDTO);
    public int insertMold(CommRevCommonDTO commRevCommonDTO);
	public int insertTool(CommRevCommonDTO commRevCommonDTO);
	public int insertBuilding(CommRevCommonDTO commRevCommonDTO);
	public int insertDevice(CommRevCommonDTO commRevCommonDTO);
	public int insertStwrk(CommRevCommonDTO commRevCommonDTO);
	public int insertEduYear(CommRevCommonDTO commRevCommonDTO);
	public int insertEduCourse(CommRevCommonDTO commRevCommonDTO);
	
    /**
     * update Revisionhist
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param revisionhistId
     * @param compNo
     * @return
     */
    public int updateRevHist(String revisionhistId, String revStat, String revStepStatus, String compNo);
    public int updatePm(String objectId, String compNo, String isLastVersion, String revStat);
    public int updatePmEquip(String objectId, String compNo);
    public int updatePmiSched(String oldObjectId, String newObjectId, String pmEquipId, String compNo);
    public int updatePminsList(String oldObjectId, String newObjectId, String pmEquipId, String compNo);
    public int updatePminsPoint(String oldObjectId, String newObjectId, String pmEquipId, String compNo);
    public int updateAsset(String objectId, String compNo, String isActive, String revStat);
    public int updateStwrk(String objectId, String compNo, String isActive, String revStat);
    public int updateEduYear(String objectId, String compNo, String isActive, String revStat);
    public int updateEduCourse(String objectId, String compNo, String isActive, String revStat);
    public int updateEduPlan(String objectId, String compNo, String isActive, String revStat);
    public int deletePmins(String oldObjectId, String newObjectId, String pmEquipId, String compNo);
    public int createPmins(String oldObjectId, String newObjectId, String pmEquipId, String compNo);
    
    /**
     * 현재 가장 최신버전의 ID값 조회
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param objectNo
     * @param compNo
     * @return
     */
    public List findOldPm(String objectNo, String compNo);
    public List findNewPm(String objectId, String compNo);
    public String findOldAsset(String objectNo, String compNo);
    public String findOldStwrk(String objectNo, String compNo);
    public String findOldEduCourse(String objectNo, String compNo);
    public String findOldEduYear(String objectNo, String compNo);
    
    /**
     * Delete Event Pm Sched Relation
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param revisionhistId
     * @param compNo
     * @return
     */
    public int deleteEvtPmMstr(String oldObjectId, String compNo);
    public int deleteEvtPmPoint(String oldObjectId, String compNo);
    public int deleteEvtPmESched(String oldObjectId, String compNo);
    public int deleteEvtPmSched(String oldObjectId, String compNo);
    
    /**
     * Validation
     * 저장시 각종 Validation
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @param user
     * @return
     */
    public String validRevNo(CommRevCommonDTO commRevCommonDTO, User user);
    public String validPmNo(CommRevCommonDTO commRevCommonDTO, User user);
    public String validItemNo(CommRevCommonDTO commRevCommonDTO, User user);
    public String validStwrkNo(CommRevCommonDTO commRevCommonDTO, User user);
    public String validEduNo(CommRevCommonDTO commRevCommonDTO, User user);
    public String validEduCourseNo(CommRevCommonDTO commRevCommonDTO, User user);
    public String chedkPendSched(CommRevCommonDTO commRevCommonDTO, User user);
    
    /**
     * 표준작업(STWRK) 항목변경
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param oldObjectId
     * @param newObjectId
     * @return
     */
    public String[][] findChangePointId(String oldObjectId, String newObjectId, String compNo);
    public String[] findChangePmId(String oldObjectId, String newObjectId, String compNo);
    public int updatePmPoint(String[] pmPoint, String compNo);
    public int copyRevHist(CommRevCommonDTO commRevCommonDTO, String oldObjectId);
    
    /**
     * Revision History 삭제
     * @author jung7126
     * @version $Id: CommRevDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevDTO
     * @return
     */
    public int deleteRevHist(String revisionhistId, String compNo);

	/**
	 * Find Linked Pm List
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param stwrkNo
	 * @param compNo 
	 * @param compNo 
	 * @return
	 */
	public List<Map<String, String>> findPmList(String stwrkId, String stwrkNo, String compNo);

	/**
	 * 추가된 항목 조회
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param oldObjectId
	 * @param newObjectId
	 * @param compNo
	 * @return
	 */
	public List<Map<String, String>> findAddedPointList(String oldObjectId, String newObjectId, String compNo);

	/**
	 * 표준항목 1개로 마스터 생성 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param compNo
	 * @param string
	 */
	public void execSP_PM_MAKE_MASTER_BYSTDPOINT(String compNo, String string);

	public void addPmPoint(String newPmId, String stwrkPointId, String compNo, String pmPointId, String string);

	/**
	 * 점검항목 PmSched로 이동 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pmPointId
	 * @param newPmId
	 * @param compNo
	 * @param pmschedId 
	 * @param string 
	 */
	public void addPmPointToRslt(String pmPointId, String newPmId, String compNo, String pminsschedId, String pminslistId);

	/**
	 * 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param newPmId
	 * @param compNo
	 * @return
	 */
	public List<Map<String,String>> findSchedListId(String newPmId, String compNo);
	
	/**
     * 첨부파일 저장경로 조회 및 복사
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @param user
     * @return
     */
    public List getDocInfo(String objectId, String objectType, User user);
    public List getDocDataInfo(String oldDocId, String objectType, User user);
    public int insertCopyObjDoc(String oldDocId, String newDocId, String newObjectId, String compNo);
    public int insertCopyDocument(String oldDocId, String newDocId, String compNo);
    public int insertCopyDocData(String newDocId, String oldDocDataId, String newDocDataId, String compNo);
}