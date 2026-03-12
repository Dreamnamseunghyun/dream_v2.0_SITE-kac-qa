package enhance.kac.edu.hist.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;
import enhance.kac.edu.hist.form.EduHistUsrworkListForm;

/**
 * 교육훈련기록 업무이력 목록
 * @author  kim21017
 * @version $Id: EduHistUsrworkListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrworkListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: EduHistUsrworkListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrworkListDTO eduHistUsrworkListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: EduHistUsrworkListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkListForm
     * @param loginUser
     * @throws Exception
     */
    public int deleteList(EduHistUsrworkListForm eduHistUsrworkListForm, User loginUser) throws Exception;
}
