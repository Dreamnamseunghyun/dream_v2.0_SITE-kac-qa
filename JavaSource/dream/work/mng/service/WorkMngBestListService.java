package dream.work.mng.service;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례 목록
 * @author  kim21017
 * @version $Id: WorkMngBestListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngBestListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkMngBestListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngBestListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: WorkMngBestListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
