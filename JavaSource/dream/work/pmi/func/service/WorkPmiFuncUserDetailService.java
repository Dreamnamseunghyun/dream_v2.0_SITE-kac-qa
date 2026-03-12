package dream.work.pmi.func.service;

import common.bean.User;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserDetailDTO;
import dream.work.pmi.func.form.WorkPmiFuncUserDetailForm;
/**
 * WorkPmiFuncUser Page - Detail Service
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 */
public interface WorkPmiFuncUserDetailService
{    
	/**
	 * FIND PROGRAM GUIDE DETAIL
	 * @param workPmiFuncUserCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
	public WorkPmiFuncUserDetailDTO findWorkPmiFuncUserDetail(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception;
	/**
	 * INSERT PROGRAM GUIDE
	 * @param workPmiFuncUserDetailDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public int insertWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception;
    /**
     * UPDATE PROGRAM GUIDE
     * @param workPmiFuncUserDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception;
    /**
     * EQLOC SEARCH
     * @param workPmiFuncUserDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String[][] valEqloc(WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm, User user) throws Exception;
    
}
