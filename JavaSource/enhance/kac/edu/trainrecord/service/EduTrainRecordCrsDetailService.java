package enhance.kac.edu.trainrecord.service;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsDetailDTO;

/**
 * 교육훈련기록부 - 교육과정 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrainRecordCrsDetailService
{    
    public EduTrainRecordCrsDetailDTO findDetail(EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user)throws Exception;
}
