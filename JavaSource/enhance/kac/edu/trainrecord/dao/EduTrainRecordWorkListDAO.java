package enhance.kac.edu.trainrecord.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;

/**
 * 교육훈련기록부 - 업무이력 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrainRecordWorkListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user);
    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user);
}
