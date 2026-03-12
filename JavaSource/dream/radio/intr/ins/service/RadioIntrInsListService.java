package dream.radio.intr.ins.service;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 목록
 * @author  kim21017
 * @version $Id: RadioIntrInsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface RadioIntrInsListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: RadioIntrInsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param radioIntrInsListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: RadioIntrInsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;
    public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO,User user);
}
