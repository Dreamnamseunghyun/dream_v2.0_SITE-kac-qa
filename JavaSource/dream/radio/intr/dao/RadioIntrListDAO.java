package dream.radio.intr.dao;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;

/**
 *  dao
 * @author  kim21017
 * @version $Id: RadioIntrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface RadioIntrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RadioIntrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrCommonDTO
     * @param user 
     * @return List
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, User user);

    public int deleteRadioIntrList(String id, User loginUser);
	
	public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user);
}