package dream.work.mng.field.dao;

import java.util.List;

import common.bean.User;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;

/**
 * WorkMng Page - List DAO
 * @author hyosung
 * @version $Id: WorkMngFieldMngDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkMngFieldMngDAO
{
	/**
	 * FIND LIST
	 * @param workMngFieldMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public List findWorkMngFieldMng(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception;
    /**
	 * FIND LIST COUNT
	 * @param workMngFieldMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception;
    
}