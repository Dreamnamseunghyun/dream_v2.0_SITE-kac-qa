package enhance.kac.edu.trainrecord.service;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkDetailDTO;

/**
 * 교육훈련기록부 - 업무이력 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrainRecordWorkDetailService
{    
    public EduTrainRecordWorkDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user)throws Exception;
}
