package dream.work.mng.service;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항 목록
 * @author  kim21017
 * @version $Id: WorkMngErListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngErListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkMngErListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngErListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: WorkMngErListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
