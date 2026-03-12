package enhance.kac.edu.hist.dao;

import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;

/**
 * 교육훈련기록 자격 상세 dao
 * @author  kim21017
 * @version $Id: EduHistUsrcertDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrcertDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrcertDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduHistUsrcertDetailDTO findDetail(String eduUsrcertId, String compNo);
}