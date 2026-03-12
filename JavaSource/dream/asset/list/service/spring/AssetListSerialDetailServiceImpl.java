package dream.asset.list.service.spring;

import common.bean.User;
import common.util.CommonUtil;
import dream.asset.list.dao.AssetListSerialDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialDetailDTO;
import dream.asset.list.service.AssetListSerialDetailService;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dao.WorkPmListEquipDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import dream.work.pm.list.dto.WorkPmListEquipDetailDTO;

/**
 * 교정주기 상세
 * @author kim2107
 * @version $Id: AssetListSerialDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetListSerialDetailServiceTarget"
 * @spring.txbn id="assetListSerialDetailService"
 * @spring.property name="assetListSerialDetailDAO" ref="assetListSerialDetailDAO"
 */
public class AssetListSerialDetailServiceImpl implements AssetListSerialDetailService
{
    private AssetListSerialDetailDAO assetListSerialDetailDAO = null;

	public AssetListSerialDetailDAO getAssetListSerialDetailDAO() {
		return assetListSerialDetailDAO;
	}

	public void setAssetListSerialDetailDAO(AssetListSerialDetailDAO assetListSerialDetailDAO) {
		this.assetListSerialDetailDAO = assetListSerialDetailDAO;
	}

	public AssetListSerialDetailDTO findDetail(String equipId, String eqPmCycleId, User user) throws Exception {
		// TODO Auto-generated method stub
		return assetListSerialDetailDAO.findDetail(equipId, eqPmCycleId, user);
	}

	public int updateDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO,
			User user) throws Exception {
		// TODO Auto-generated method stub
		
		if(!"".equals(assetListSerialDetailDTO.getWoSerialId()))
		{
			assetListSerialDetailDAO.updateWopartSerial(assetListSerialDetailDTO,maEqMstrCommonDTO,user);
		}
		
		return assetListSerialDetailDAO.updateDetail(assetListSerialDetailDTO, maEqMstrCommonDTO, user);
	}

	public int insertDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO,
			User user) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}
    
    
}
