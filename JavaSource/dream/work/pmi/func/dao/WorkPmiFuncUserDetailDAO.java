package dream.work.pmi.func.dao;

import common.bean.User;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserDetailDTO;
import dream.work.pmi.func.form.WorkPmiFuncUserDetailForm;

/**
 * WorkPmiFuncUser Page - Detail DAO
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkPmiFuncUserDetailDAO
{
    /**
     * FIND DETAIL
     * @param workPmiFuncUserCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public WorkPmiFuncUserDetailDTO findWorkPmiFuncUserDetail(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception;
    
    /**
     * INSERT DETAIL
     * @param workPmiFuncUserDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int insertWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception;
    
    /**
     * UPDATE DETAIL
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
    public String[][] valEqloc(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception;
}