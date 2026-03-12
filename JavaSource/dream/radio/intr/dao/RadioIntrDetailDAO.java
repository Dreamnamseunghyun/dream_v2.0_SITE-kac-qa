package dream.radio.intr.dao;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.dto.RadioIntrDetailDTO;

/**
 * 상세 dao
 * 
 * @author kim21017
 * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface RadioIntrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrCommonDTO
     * @return
     */
    public RadioIntrDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, User use);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailDTO
     * @return
     */
    public int insertDetail(RadioIntrDetailDTO radioIntrDetailDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailDTO
     * @return
     */
    public int updateDetail(RadioIntrDetailDTO radioIntrDetailDTO);
}