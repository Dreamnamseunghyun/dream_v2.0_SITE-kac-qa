package dream.radio.intr.service;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.dto.RadioIntrDetailDTO;

/**
 * 상세 service
 * 
 * @author kim21017
 * @version $Id: RadioIntrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface RadioIntrDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: RadioIntrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrCommonDTO
     * @return
     * @throws Exception
     */
    public RadioIntrDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, User user)throws Exception;

    /**
     * detail insert
     * @author kim21017
     * @version $Id: RadioIntrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(RadioIntrDetailDTO radioIntrDetailDTO, User user) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: RadioIntrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(RadioIntrDetailDTO radioIntrDetailDTO, User user) throws Exception;
}
