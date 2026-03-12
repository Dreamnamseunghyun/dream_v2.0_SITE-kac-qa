package dream.asset.loc.time.dao;

import common.bean.User;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowDetailDTO;

/**
 * 요일별 설정 상세 dao
 * @author  kim21017
 * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaLineTimeDowDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param eqLocDowRunId
     * @param compNo
     * @return
     */
    public MaLineTimeDowDetailDTO findDetail(String eqLocId, String eqLocDowRunId, User user);

    /**
     * detail update
     * @author kim21017
     * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDowDetailDTO
     * @param maLineTimeCommonDTO
     * @return
     */
    public int updateDetail(MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, MaLineTimeCommonDTO maLineTimeCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDowDetailDTO
     * @param maLineTimeCommonDTO
     * @return
     */
    public int insertDetail(MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, MaLineTimeCommonDTO maLineTimeCommonDTO);

    /**
     * 요일 중복 검사
     */
    public String validDay(MaLineTimeCommonDTO maLineTimeCommonDTO, MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, User user);
    public int deleteWrkTime(MaLineTimeCommonDTO maLineTimeCommonDTO, User user);
    public int execRunTime(User user);
}