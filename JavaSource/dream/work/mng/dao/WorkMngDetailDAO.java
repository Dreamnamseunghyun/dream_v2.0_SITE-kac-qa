package dream.work.mng.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngDetailDTO;

/**
 * WorkMng Page - Detail DAO
 * @author hyosung
 * @version $Id: WorkMngDetailDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkMngDetailDAO
{
    /**
     * FIND DETAIL
     * @param workMngCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public WorkMngDetailDTO findWorkMngDetail(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception;
    
    /**
     * INSERT DETAIL
     * @param workMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int insertWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;
    
    /**
     * UPDATE DETAIL
     * @param workMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;
    
    
    /**
     * INSERT FIELD DETAIL
     * @param workMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int fieldCreate(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;
    
    /**
     * PLAN CREATE
     * @param workMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int planCreate(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;
   
    /**
     * validCheck
     * @param workMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String validCheck(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;

	/**
	 * 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param workMngDetailDTO
	 * @param user
	 * @return
	 */
	public List<Map<String, String>> findField(WorkMngDetailDTO workMngDetailDTO, User user);

	/**
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param string
	 * @return
	 */
	public List<Map<String,String>> findEquip(String fdlocId);

	/**
	 * Create Equip Info
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param mnginslstId
	 * @param string
	 * @param string2
	 * @param string3
	 * @param pminsSchedId
	 * @param user 
	 */
	public void insertEquip(String mnginslstId, String string, String string2, String string3, String pminsSchedId, User user);
}