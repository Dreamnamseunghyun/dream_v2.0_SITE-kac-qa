package enhance.kac.edu.hist.service.spring;

import enhance.kac.edu.hist.dao.EduHistUsrcertDetailDAO;
import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;
import enhance.kac.edu.hist.service.EduHistUsrcertDetailService;

/**
 * 교육훈련기록 자격
 * @author kim21017
 * @version $Id: EduHistUsrcertDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrcertDetailServiceTarget"
 * @spring.txbn id="eduHistUsrcertDetailService"
 * @spring.property name="eduHistUsrcertDetailDAO" ref="eduHistUsrcertDetailDAO"
 */
public class EduHistUsrcertDetailServiceImpl implements EduHistUsrcertDetailService
{
    private EduHistUsrcertDetailDAO eduHistUsrcertDetailDAO = null;
    
    public EduHistUsrcertDetailDAO getEduHistUsrcertDetailDAO() {
		return eduHistUsrcertDetailDAO;
	}

	public void setEduHistUsrcertDetailDAO(EduHistUsrcertDetailDAO eduHistUsrcertDetailDAO) {
		this.eduHistUsrcertDetailDAO = eduHistUsrcertDetailDAO;
	}

	public EduHistUsrcertDetailDTO findDetail(String eduUsrcertId, String compNo)throws Exception
    {
        return eduHistUsrcertDetailDAO.findDetail(eduUsrcertId, compNo);
    }
}
