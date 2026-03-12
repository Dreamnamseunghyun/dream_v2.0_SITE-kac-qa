package enhance.kac.edu.trainrecord.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;

/**
 * 교육훈련기록부 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrainRecordListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user);
    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user);
}
