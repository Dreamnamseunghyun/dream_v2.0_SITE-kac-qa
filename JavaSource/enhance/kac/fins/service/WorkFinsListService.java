package enhance.kac.fins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.fins.dto.WorkFinsCommonDTO;

/**
 * 비행검사 - 목록 service
 * @author  kim21017
 * @version $Id: WorkFinsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkFinsListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkFinsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workFinsCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findBuyList(WorkFinsCommonDTO workFinsCommonDTO, User user);    
    public String findTotalCount(WorkFinsCommonDTO workFinsCommonDTO, User user);
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkFinsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDTOList
     * @return
     * @throws Exception
     */
    public int deleteBuy(String[] deleteRows, User user) throws Exception;

}
