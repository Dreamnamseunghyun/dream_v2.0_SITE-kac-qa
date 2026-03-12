package dream.work.mng.field.dao;

import common.bean.User;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;

/**
 * WorkMng Page - Detail DAO
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailDAO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public interface WorkMngFieldMngDetailDAO
{
    /**
     * FIND DETAIL
     * @param workMngFieldMngCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public WorkMngFieldDetailDTO findWorkMngFieldMngDetail(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception;
   
    /**
     * UPDATE DETAIL
     * @param workMngFieldMngDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateWorkMngFieldMngDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, User user) throws Exception;
    
}