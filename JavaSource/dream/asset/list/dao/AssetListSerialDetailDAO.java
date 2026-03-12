package dream.asset.list.dao;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialDetailDTO;

/**
 * 장착품 상세 dao
 * @author  kim21017
 * @version $Id: AssetListSerialDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface AssetListSerialDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetListSerialDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     */
    public AssetListSerialDetailDTO findDetail(String equipId, String eqPmCycleId, User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetListSerialDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListSerialDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);

	/**
	 * Update Detail
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param assetListSerialDetailDTO
	 * @param maEqMstrCommonDTO
	 * @param user
	 * @return
	 */
	public int updateDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO,User user);

	/**
	 * 부위및 Serial Update
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param assetListSerialDetailDTO
	 * @param maEqMstrCommonDTO
	 * @param user
	 * @return 
	 */
	public int updateWopartSerial(AssetListSerialDetailDTO assetListSerialDetailDTO,MaEqMstrCommonDTO maEqMstrCommonDTO, User user);
}