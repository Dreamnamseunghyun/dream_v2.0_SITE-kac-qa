package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.AssetListFuncinsHistListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.service.AssetListFuncinsHistListService;

/**
 * 항행안전시설 - 성능확인점검이력 목록 serviceimpl
 * @author kim21017
 * @version $Id: AssetListFuncinsHistListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetListFuncinsHistListServiceTarget"
 * @spring.txbn id="assetListFuncinsHistListService"
 * @spring.property name="assetListFuncinsHistListDAO" ref="assetListFuncinsHistListDAO"
 */
public class AssetListFuncinsHistListServiceImpl implements AssetListFuncinsHistListService
{
    private AssetListFuncinsHistListDAO assetListFuncinsHistListDAO = null;

    public AssetListFuncinsHistListDAO getAssetListFuncinsHistListDAO() {
		return assetListFuncinsHistListDAO;
	}

	public void setAssetListFuncinsHistListDAO(AssetListFuncinsHistListDAO assetListFuncinsHistListDAO) {
		this.assetListFuncinsHistListDAO = assetListFuncinsHistListDAO;
	}

	public List findFuncinsHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser)
    {      
        return assetListFuncinsHistListDAO.findFuncinsHistList(maEqMstrCommonDTO, loginUser);
    }
	
	public String findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser)
    {      
        return assetListFuncinsHistListDAO.findTotalCount(maEqMstrCommonDTO, loginUser);
    }
}

