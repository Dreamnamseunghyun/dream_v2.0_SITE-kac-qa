package dream.asset.list.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 설비마스터 - 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqMachMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqUtilMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqBuildMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqToolMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqMoldMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    
    public String  findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqList(String id, String compNo);
    public int deleteEqMold(String id, String compNo);
    public int deleteEqTool(String id, String compNo);
    public int deleteEqBuilding(String id, String compNo);
    public int deleteEqSpec(String id, String compNo);
    public int deleteEqPart(String id, String compNo);
    public int deleteEqAsmb(String id, String compNo);
    public int deleteEqAsset(String id, String compNo);
    public int deleteEqItem(String id, String compNo);
    public int deleteEqVendor(String id, String compNo);
    public int deleteEqDevice(String id, String compNo);
    public int deleteEqAppList(String id, String compNo);
    


	public int insertQrCode(String id, String compNo, User loginUser);
	public int insertListQrCode(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser);
	public int deleteQrCode(User loginUser) throws Exception;
	
	/**
	 * copy detail insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyDetail(String newId, String oldId, String revisionHistId, String revisionStatus, User user, String isCopy);
	/**
	 * copy eqasmb insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyEqAsmb(String newId, String oldId, User user);
	public int insertCopyEqMold(String newId, String oldId, User user);
	public int insertCopyEqTool(String newId, String oldId, User user);
	public int insertCopyEqBuilding(String newId, String oldId, User user);
	public int insertCopyEqSpec(String newId, String oldId, User user);
	public int insertCopyEqPart(String newId, String oldId, User user);
	public int insertCopyEqAsset(String newId, String oldId, User user);
	public int insertCopyEqItems(String newId, String oldId, User user);
	public int insertCopyEqVendor(String newId, String oldId, User user);
	public int insertCopyEqDevice(String newId, String oldId, User user);
	

	/**
	 * copy eqasmb insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyEqHist(String newId, String oldId, User user);
	
	public void SP_IF_UPD_TXEQUIPMENT(String equipId, User user) throws Exception;
	/**
	 * Find Eq Part
	 * @param maEqMstrCommonDTO
	 * @param user
	 * @return
	 */
	public List findEqPartMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	
	
	public String findPtTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	public String findMcTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	public String findUtTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	public String findBdTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	public String findTlTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	public String findMdTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);

	public List findEqItMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
	public String findItTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
}