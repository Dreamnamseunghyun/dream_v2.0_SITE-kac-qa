package enhance.kac.edu.trainrecord.service;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertDetailDTO;

/**
 * 교육훈련기록부 - 자격 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrainRecordCertDetailService
{    
    public EduTrainRecordCertDetailDTO findDetail(EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user)throws Exception;
}
