package dream.work.pmi.func.service;

import java.util.List;

import common.bean.User;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
/**
 * WorkPmiFuncUser Page - List Service
 * @author hyosung
 * @version $Id: WorkPmiFuncUserListService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 */
public interface WorkPmiFuncUserListService {
	/**
	 * FIND PROGRAM GUIDE LIST
	 * @param workPmiFuncUserCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public List findWorkPmiFuncUserList(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception;
	/**
	 * DELETE PROGRAM GUIDE LIST
	 * @param deleteRows
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public int deleteWorkPmiFuncUserList(String[] deleteRows, User user) throws Exception;
	/**
	 * FIND PROGRAM GUIDE LIST COUNT
	 * @param workPmiFuncUserCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception;
}
