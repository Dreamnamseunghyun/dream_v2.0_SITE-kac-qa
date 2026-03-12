package dream.work.mng.dao;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * WorkMng Page - List DAO
 * @author hyosung
 * @version $Id: WorkMngListDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkMngListDAO
{
	/**
	 * FIND LIST
	 * @param workMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public List findWorkMngList(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception;
    
    /**
     * DELETE LIST
     * @param id
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteWorkMngList(String id, User user) throws Exception;
    /**
	 * FIND LIST COUNT
	 * @param workMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception;
    
}