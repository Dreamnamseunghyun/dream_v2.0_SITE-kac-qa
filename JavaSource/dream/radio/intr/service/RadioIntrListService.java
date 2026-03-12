package dream.radio.intr.service;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;

/**
 * 목록 service
 * @author  kim21017
 * @version $Id: RadioIntrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface RadioIntrListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: RadioIntrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param radioIntrCommonDTO
     * @param user 
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, User user);

	/**
	 * Delete List
	 * @param deleteRows
	 * @param user
	 * @return 
	 */
	public int deleteList(String[] deleteRows, User user);    

	
	public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO,User user);
}
