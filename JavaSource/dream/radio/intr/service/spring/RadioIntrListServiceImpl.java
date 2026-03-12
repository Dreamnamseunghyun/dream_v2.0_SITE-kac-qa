package dream.radio.intr.service.spring;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dao.RadioIntrListDAO;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.service.RadioIntrListService;

/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id: RadioIntrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="radioIntrListServiceTarget"
 * @spring.txbn id="radioIntrListService"
 * @spring.property name="radioIntrListDAO" ref="radioIntrListDAO"
 */
public class RadioIntrListServiceImpl implements RadioIntrListService
{
    private RadioIntrListDAO radioIntrListDAO = null;

    public RadioIntrListDAO getRadioIntrListDAO() {
		return radioIntrListDAO;
	}

	public void setRadioIntrListDAO(RadioIntrListDAO radioIntrListDAO) {
		this.radioIntrListDAO = radioIntrListDAO;
	}

	public List findList(RadioIntrCommonDTO radioIntrCommonDTO, User user) {
		// TODO Auto-generated method stub
		return radioIntrListDAO.findList(radioIntrCommonDTO, user);
	}
	public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        return radioIntrListDAO.findTotalCount(radioIntrCommonDTO, user);
    }
	@Override
	public int deleteList(String[] deleteRows, User loginUser) {
		int result = 0;

        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                 
                result = result + radioIntrListDAO.deleteRadioIntrList(id, loginUser);
            }
        }
        return result;
	}
	
}

