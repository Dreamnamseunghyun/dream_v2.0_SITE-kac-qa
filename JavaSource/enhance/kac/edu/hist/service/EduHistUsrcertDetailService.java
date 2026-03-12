package enhance.kac.edu.hist.service;

import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;

/**
 * 교육훈련기록 자격 상세
 * @author  kim21017
 * @version $Id: EduHistUsrcertDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrcertDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrcertDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmPartId
     * @param compNo
     * @return
     * @throws Exception
     */
    public EduHistUsrcertDetailDTO findDetail(String eduUsrcertId, String compNo)throws Exception;
}
