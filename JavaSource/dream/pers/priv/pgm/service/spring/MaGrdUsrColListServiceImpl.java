package dream.pers.priv.pgm.service.spring;

import java.util.List;

import common.bean.User;
import dream.pers.priv.pgm.dao.MaGrdUsrColListDAO;
import dream.pers.priv.pgm.dto.MaGrdUsrCommonDTO;
import dream.pers.priv.pgm.dto.MaGrdUsrDetailDTO;
import dream.pers.priv.pgm.service.MaGrdUsrColListService;

/**
 * 칼럼 목록
 * @author jung7126
 * @version $Id: MaGrdUsrColListServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maGrdUsrColListServiceTarget"
 * @spring.txbn id="maGrdUsrColListService"
 * @spring.property name="maGrdUsrColListDAO" ref="maGrdUsrColListDAO"
 */
public class MaGrdUsrColListServiceImpl implements MaGrdUsrColListService
{
    private MaGrdUsrColListDAO maGrdUsrColListDAO = null;

	public MaGrdUsrColListDAO getMaGrdUsrColListDAO() {
		return maGrdUsrColListDAO;
	}

	public void setMaGrdUsrColListDAO(MaGrdUsrColListDAO maGrdUsrColListDAO) {
		this.maGrdUsrColListDAO = maGrdUsrColListDAO;
	}

    public List findColList(MaGrdUsrCommonDTO maGrdUsrCommonDTO,MaGrdUsrDetailDTO maGrdUsrDetailDTO, User user)
    {
        List resultList = null;
        resultList = maGrdUsrColListDAO.findUserColList(maGrdUsrDetailDTO, user);

        if(resultList.size() == 0) resultList= maGrdUsrColListDAO.findColList(maGrdUsrDetailDTO, maGrdUsrCommonDTO, user);
        
        return resultList;
    }
	

}

