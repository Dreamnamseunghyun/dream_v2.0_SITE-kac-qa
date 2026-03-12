package dream.work.mng.service;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngPerListDTO;

/**
 * 성능검사 목록
 * @author  kim21017
 * @version $Id: WorkMngPerListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngPerListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkMngPerListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngPerListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngPerListDTO workMngPerListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: WorkMngPerListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
