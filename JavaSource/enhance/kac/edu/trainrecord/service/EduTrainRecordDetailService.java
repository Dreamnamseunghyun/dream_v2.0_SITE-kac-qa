package enhance.kac.edu.trainrecord.service;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordDetailDTO;

/**
 * 교육훈련기록부 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrainRecordDetailService
{    
    public EduTrainRecordDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user) throws Exception;
    public String imgFileCopy(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user) throws Exception;
}
