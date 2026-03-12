package dream.work.mng.service;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngDetailDTO;
/**
 * WorkMng Page - Detail Service
 * @author hyosung
 * @version $Id: WorkMngDetailService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 */
public interface WorkMngDetailService
{    
	/**
	 * FIND PROGRAM GUIDE DETAIL
	 * @param workMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public WorkMngDetailDTO findWorkMngDetail(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception;
	/**
	 * INSERT PROGRAM GUIDE
	 * @param workMngDetailDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public int insertWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;
    /**
     * UPDATE PROGRAM GUIDE
     * @param workMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception;
    
    /**
     * INSERT FIELD CREATE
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
}
