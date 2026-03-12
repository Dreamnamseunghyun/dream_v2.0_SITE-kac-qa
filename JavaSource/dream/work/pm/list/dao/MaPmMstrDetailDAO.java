package dream.work.pm.list.dao;

import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;

/**
 * 상세 dao
 * @author jung7126
 * @version $Id: MaPmMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 jung7126 Exp $
 * @since 1.0
 */
public interface MaPmMstrDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param compNo
     * @return
     */
    public MaPmMstrDetailDTO findDetail(String pmId, User user);
    
    /**
     * detail insert
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int insertDetail(MaPmMstrDetailDTO maPmMstrDetailDTO);
    /**
     * detail update
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int updateDetail(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;

    public int updateWorkOrder(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;
    
    public int updateLastSchedDate(String compNo, String pmId) throws Exception;

    /**
     * 오늘날짜 이후 wo미발행 스케쥴 삭제
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int deletePmSched(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;
    
    public int createPmSchedule(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;

    public int createWorkOrder(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;

    public String checkDetail(MaPmMstrDetailDTO maPmMstrDetailDTO, User user);
    
    public String checkEquip(MaPmMstrDetailDTO maPmMstrDetailDTO, User user);
    
    public String[] findPmEquipIdList(String compNo, String oldPmId);
    
    public int deletePmWo(String compNo, String pmId, String pmEquipId) throws Exception;
    public int deletePmIns(String compNo, String pmId, String pmEquipId) throws Exception;
    public int deletePmInsD(String compNo, String pmId, String pmEquipId) throws Exception;
    
    /**
	 * Find PmMstr List by equip Id and pmPointNo
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param equipId
	 * @param pminslistId
	 * @param user
	 * @return
	 */
	public List<Map> findPmList(String equipId, String pminslistId, User user);

	/**
	 * Find Result List
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pminslistId
	 * @param user
	 * @return
	 */
	public List<Map<String, String>> findPointRsltList(String pminslistId, User user);

	/**
	 * Find New Point of PM Mstr
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param newPmId
	 * @return
	 */
	public List<Map<String, String>> findPointList(String newPmId);

	/**
	 * Update Ref Min/Max/Basis Value of selected Pm Mstr for Specific Equipment.
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param newPmId
	 * @param string
	 * @param rsltPoint
	 */
	public void updatePmMstrPointRefVal(String newPmId, String string, Map<String, String> rsltPoint);
	
	/**
	 * 기준값 백업
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param newPmId
	 * @param string
	 * @param rsltPoint
	 */
	public void updatePmMstrPointBasisValBack(String newPmId, String string, Map<String, String> rsltPoint);

	/**
	 * Find 기술성능기록부의 변경된 Point List
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pmId
	 * @return
	 */
	public List<Map<String, String>> findOldPointList(String pmId);

	/**
	 * Find Equip Id
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pmId
	 * @return
	 */
	public String[] findEquipList(String pmId, User user);
	
	/**
	 * insert Sched Date 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pmId
	 * @return
	 */
	public int insertPminsSched(String pminsSchedId, String pmId, String date, String flyInsType, User user);
	public int createPminsSched(String pminsSchedId, User user);
	public int insertPmSched(String pmSchedId, String pmId, String date, User user);
	public int createPmSched(String pmSchedId, User user);
	public String[] findPmIdArr(String equipId, String pmType, String workKind, User user);
	public int insertEventSched(String pmId, String pminsSchedId, String date, String compNo);

	/**
	 * Update Special Schedule Reason
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pminsSchedId
	 * @param remark
	 */
	public void updatePminslist(String pminsSchedId, String remark);

	public int updatePointWithEquip(String string, String string2, String equipId);

    public List<ListOrderedMap> findZworkNumList(String pmId,User user);

	public int updateStEqPointRefVal(String newPmId, String pmPointNo, Map<String, String> rsltPoint, User user);

}