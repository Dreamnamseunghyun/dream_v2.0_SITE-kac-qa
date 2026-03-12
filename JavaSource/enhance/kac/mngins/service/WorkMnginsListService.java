package enhance.kac.mngins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;

/**
 * 관리검사 - 목록 service
 * @author  kim21017
 * @version $Id: WorkMnginsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMnginsListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkMnginsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workMnginsCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findBuyList(WorkMnginsCommonDTO workMnginsCommonDTO, User user);    

    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMnginsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDTOList
     * @return
     * @throws Exception
     */
    public int deleteBuy(String[] deleteRows, User user) throws Exception;
    public String findTotalCount(WorkMnginsCommonDTO workMnginsCommonDTO,User user);

}
