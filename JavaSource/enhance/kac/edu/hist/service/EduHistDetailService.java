package enhance.kac.edu.hist.service;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistDetailDTO;
import enhance.kac.edu.hist.form.EduHistDetailForm;

/**
 * 교육훈련기록 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface EduHistDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param empId
     * @return
     * @throws Exception
     */
    public EduHistDetailDTO findDetail(EduHistDetailForm eduHistDetailForm, User user)throws Exception;
}
