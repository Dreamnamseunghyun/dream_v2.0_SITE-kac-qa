package enhance.kac.edu.trainrecord.service.spring;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCertDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertDetailDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCertDetailService;

/**
 * 교육훈련기록부 - 자격 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordCertDetailServiceTarget"
 * @spring.txbn id="eduTrainRecordCertDetailService"
 * @spring.property name="eduTrainRecordCertDetailDAO" ref="eduTrainRecordCertDetailDAO"
 * 
 */
public class EduTrainRecordCertDetailServiceImpl implements EduTrainRecordCertDetailService
{
    private EduTrainRecordCertDetailDAO eduTrainRecordCertDetailDAO=null;
    
    public EduTrainRecordCertDetailDAO getEduTrainRecordCertDetailDAO()
    {
        return eduTrainRecordCertDetailDAO;
    }

    public void setEduTrainRecordCertDetailDAO(EduTrainRecordCertDetailDAO eduTrainRecordCertDetailDAO)
    {
        this.eduTrainRecordCertDetailDAO = eduTrainRecordCertDetailDAO;
    }

    public EduTrainRecordCertDetailDTO findDetail(EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user) throws Exception
    {
        return eduTrainRecordCertDetailDAO.findDetail(eduTrainRecordCertCommonDTO, user);
    }
}
