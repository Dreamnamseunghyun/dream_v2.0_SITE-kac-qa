package dream.radio.intr.req.dao;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;

/**
 * 전파혼신관리-긴급출동 목록 dao
 * @author  kim21017
 * @version $Id: RadioIntrReqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface RadioIntrReqListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RadioIntrReqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param radioIntrReqListDTO
     * @param loginUser
     * @return List
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrReqListDTO radioIntrReqListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RadioIntrReqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
    public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user);
}