package dream.work.mng.service;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
/**
 * WorkMng Page - List Service
 * @author hyosung
 * @version $Id: WorkMngListService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 */
public interface WorkMngListService {
	/**
	 * FIND PROGRAM GUIDE LIST
	 * @param workMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public List findWorkMngList(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception;
	/**
	 * DELETE PROGRAM GUIDE LIST
	 * @param deleteRows
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public int deleteWorkMngList(String[] deleteRows, User user) throws Exception;
	/**
	 * FIND PROGRAM GUIDE LIST COUNT
	 * @param workMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception;
}
