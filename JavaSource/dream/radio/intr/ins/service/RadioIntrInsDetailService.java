package dream.radio.intr.ins.service;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsDetailDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 상세
 * @author  kim210117
 * @version $Id: RadioIntrInsDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface RadioIntrInsDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: RadioIntrInsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public RadioIntrInsDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: RadioIntrInsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO,RadioIntrCommonDTO radioIntrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RadioIntrInsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO, RadioIntrCommonDTO radioIntrCommonDTO) throws Exception;
}
