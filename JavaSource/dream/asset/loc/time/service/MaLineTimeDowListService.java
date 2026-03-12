package dream.asset.loc.time.service;

import java.util.List;

import common.bean.User;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowListDTO;

/**
 * 요일별 설정  목록
 * @author  kim21017
 * @version $Id: MaLineTimeDowListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaLineTimeDowListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaLineTimeDowListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeCommonDTO
     * @param maLineTimeDowListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findDowList(MaLineTimeCommonDTO maLineTimeCommonDTO, MaLineTimeDowListDTO maLineTimeDowListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaLineTimeDowListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteDowList(String[] deleteRows, String compNo) throws Exception;

}
