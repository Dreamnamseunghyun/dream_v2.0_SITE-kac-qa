package dream.radio.intr.ins.dao;


import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsDetailDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 상세 dao
 * @author  kim21017
 * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface RadioIntrInsDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public RadioIntrInsDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO, RadioIntrCommonDTO radioIntrCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO, RadioIntrCommonDTO radioIntrCommonDTO);
}