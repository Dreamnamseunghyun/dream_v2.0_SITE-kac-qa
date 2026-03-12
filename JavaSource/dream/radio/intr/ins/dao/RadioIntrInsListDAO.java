package dream.radio.intr.ins.dao;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 목록 dao
 * @author  kim21017
 * @version $Id: RadioIntrInsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface RadioIntrInsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RadioIntrInsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param radioIntrInsListDTO
     * @param loginUser
     * @return List
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RadioIntrInsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
    public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user);
}