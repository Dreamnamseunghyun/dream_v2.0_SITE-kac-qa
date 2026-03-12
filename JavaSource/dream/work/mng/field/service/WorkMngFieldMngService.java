package dream.work.mng.field.service;

import java.util.List;

import common.bean.User;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
/**
 * WorkMng Page - List Service
 * @author hyosung
 * @version $Id: WorkMngFieldMngService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 */
public interface WorkMngFieldMngService {
	/**
	 * FIND PROGRAM GUIDE LIST
	 * @param workMngFieldMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public List findWorkMngFieldMng(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception;
	/**
	 * FIND PROGRAM GUIDE LIST COUNT
	 * @param workMngFieldMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception;
}
