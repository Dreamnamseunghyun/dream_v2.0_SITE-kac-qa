package enhance.kac.edu.trainrecord.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertDetailDTO;

/**
 * 교육훈련기록부  - 자격 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordCertDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrainRecordCertDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduTrainRecordCertDetailDTO findDetail(EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTo, User user) throws Exception;
}
