package dream.part.iss.wo.service;

import java.util.List;

import common.bean.User;
import dream.part.iss.wo.dto.LovRecPartListDTO;
import dream.part.iss.wo.form.LovRecPartListForm;

/**
 * 질의 팝업 Service
 * @author  hyosung
 * @version $Id: LovRecPartListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovRecPartListService
{

    /**
     * 질의검색
     * @author  hyosung
     * @version $Id: LovRecPartListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovRecPartListDTO
     * @param loginUser
     * @param lovRecPartListForm
     * @return
     */
    List findRecPartList(LovRecPartListDTO lovRecPartListDTO, User loginUser, LovRecPartListForm lovRecPartListForm);
}