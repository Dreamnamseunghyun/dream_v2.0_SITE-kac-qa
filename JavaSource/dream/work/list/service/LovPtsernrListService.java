package dream.work.list.service;

import java.util.List;

import common.bean.User;
import dream.work.list.dto.LovPtsernrListDTO;
import dream.work.list.form.LovPtsernrListForm;

/**
 * 투입부품시리얼 팝업 Service
 * @author  hyosung
 * @version $Id: LovPtsernrListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovPtsernrListService
{

    /**
     * 투입부품시리얼
     * @author  hyosung
     * @version $Id: LovPtsernrListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovPtsernrListDTO
     * @param loginUser
     * @param lovPtsernrListForm
     * @return
     */
    List findList(LovPtsernrListDTO lovPtsernrListDTO, User loginUser, LovPtsernrListForm lovPtsernrListForm);
}