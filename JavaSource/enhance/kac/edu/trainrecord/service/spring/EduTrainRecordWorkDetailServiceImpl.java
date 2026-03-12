package enhance.kac.edu.trainrecord.service.spring;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordWorkDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkDetailDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordWorkDetailService;

/**
 * 교육훈련기록부 - 업무이력 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordWorkDetailServiceTarget"
 * @spring.txbn id="eduTrainRecordWorkDetailService"
 * @spring.property name="eduTrainRecordWorkDetailDAO" ref="eduTrainRecordWorkDetailDAO"
 * 
 */
public class EduTrainRecordWorkDetailServiceImpl implements EduTrainRecordWorkDetailService
{
    private EduTrainRecordWorkDetailDAO eduTrainRecordWorkDetailDAO=null;
    
    public EduTrainRecordWorkDetailDAO getEduTrainRecordWorkDetailDAO()
    {
        return eduTrainRecordWorkDetailDAO;
    }

    public void setEduTrainRecordWorkDetailDAO(EduTrainRecordWorkDetailDAO eduTrainRecordWorkDetailDAO)
    {
        this.eduTrainRecordWorkDetailDAO = eduTrainRecordWorkDetailDAO;
    }

    public EduTrainRecordWorkDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user) throws Exception
    {
        return eduTrainRecordWorkDetailDAO.findDetail(eduTrainRecordCommonDTO, eduTrainRecordWorkCommonDTO, user);
    }
}
