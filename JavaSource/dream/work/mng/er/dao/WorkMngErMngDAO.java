package dream.work.mng.er.dao;

import java.util.List;

import common.bean.User;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;

/**
 * WorkMngErMng Page - List DAO
 * @author hyosung
 * @version $Id: WorkMngErMngDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkMngErMngDAO
{
	/**
	 * FIND LIST
	 * @param workMngErMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public List findWorkMngErMng(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user) throws Exception;
    
    /**
	 * FIND LIST COUNT
	 * @param workMngErMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user) throws Exception;
    
}