package enhance.kac.edu.trainrecord.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordDetailDTO;

/**
 * 교육훈련기록부  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrainRecordDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduTrainRecordDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTo, User user) throws Exception;
    public String findUserId(EduTrainRecordCommonDTO eduTrainRecordCommonDTo, User user) throws Exception;
}
