package dream.work.pmi.func.dao;

import java.util.List;

import common.bean.User;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;

/**
 * WorkPmiFuncUser Page - List DAO
 * @author hyosung
 * @version $Id: WorkPmiFuncUserListDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkPmiFuncUserListDAO
{
	/**
	 * FIND LIST
	 * @param workPmiFuncUserCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public List findWorkPmiFuncUserList(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception;
    
    /**
     * DELETE LIST
     * @param id
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteWorkPmiFuncUserList(String id, User user) throws Exception;
    /**
	 * FIND LIST COUNT
	 * @param workPmiFuncUserCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception;
    
}