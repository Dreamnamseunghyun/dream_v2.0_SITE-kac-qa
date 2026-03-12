package dream.work.mng.field.service;

import common.bean.User;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
/**
 * WorkMng Page - Detail Service
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 */
public interface WorkMngFieldMngDetailService
{    
	/**
	 * FIND PROGRAM GUIDE DETAIL
	 * @param workMngFieldMngCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public WorkMngFieldDetailDTO findWorkMngFieldMngDetail(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception;
	
    /**
     * UPDATE PROGRAM GUIDE
     * @param workMngFieldMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateWorkMngFieldMngDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, User user) throws Exception;
    
}
