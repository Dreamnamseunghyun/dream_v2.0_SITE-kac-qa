package enhance.ottogi.maeq.mamstr.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqMstrVendorDetailDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorDetailDTO;

/**
 * 설비거래처 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrVendorDetailDAOTarget"
 * @spring.txbn id="maEqMstrVendorDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrVendorDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrVendorDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqVendorId
     * @param compNo
     * @return
     */
    public MaEqMstrVendorDetailDTO findDetail(String equipId, String eqVendorId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT												");
        query.append("       x.equip_id 			equipId,				");
        query.append("       x.eqvendor_id 			eqVendorId,				");
        query.append("       y.vendor_id 			vendorId,				");
        query.append("       y.description 			vendorDesc,				");
        query.append("       ISNULL(y.address,'')+', '+ISNULL(y.repname,'') addressRep,		");
        query.append("       y.person 				person,					");
        query.append("       y.office 				office,					");
        query.append("       y.mobile 				mobile,					");
        query.append("       y.email 				email					");
        query.append("FROM   TAEQVENDOR x, TAVENDOR y						");
        query.append("WHERE  x.comp_no  = y.comp_no							");
        query.append("  AND  x.vendor_id = y.vendor_id						");
        query.append("  AND	 x.eqvendor_id 		= '"+eqVendorId+"'			");
        query.append("  AND  x.comp_no			= '"+compNo+"'				");
    
        MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO = 
        		(MaEqMstrVendorDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEqMstrVendorDetailDTO()));
        
        return maEqMstrVendorDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query.append("UPDATE TAEQVENDOR SET			");
    	query.append("	vendor_id			= ?		");
    	query.append("WHERE eqvendor_id		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqMstrVendorDetailDTO.getVendorId(),
    			maEqMstrVendorDetailDTO.getEqVendorId(),
    			maEqMstrCommonDTO.getCompNo()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), getObject(objects));
    	
    	query = new QuerySqlBuffer();

    	query.append("UPDATE TAVENDOR SET		");
    	query.append("	person 		= ?,		");
    	query.append("	office 		= ?,		");
    	query.append("	mobile 		= ?,		");
    	query.append("	email		= ?			");
    	query.append("WHERE vendor_id = ?		");
    	query.append("  AND comp_no   = ?		");
    	
    	Object[] objects1 = new Object[] {
    			maEqMstrVendorDetailDTO.getPerson(),
    			maEqMstrVendorDetailDTO.getOffice(),
    			maEqMstrVendorDetailDTO.getMobile(),
    			maEqMstrVendorDetailDTO.getEmail(),
    			maEqMstrVendorDetailDTO.getVendorId(),
    			maEqMstrCommonDTO.getCompNo()
    	};

    	rtnValue =  getJdbcTemplate().update(query.toString(), getObject(objects1));
    	
    	return rtnValue;
    	
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAEQVENDOR						");
    	query.append("	(comp_no,				eqvendor_id,		");
    	query.append("	 vendor_id,				equip_id			");
    	query.append("	)	VALUES									");
    	query.append("	(?,						?,					");
    	query.append("	 ?,						?					");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			maEqMstrVendorDetailDTO.getEqVendorId(),
    			maEqMstrVendorDetailDTO.getVendorId(),
    			maEqMstrCommonDTO.getEquipId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), getObject(objects));
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAVENDOR SET		");
    	query.append("	person 		= ?,		");
    	query.append("	office 		= ?,		");
    	query.append("	mobile 		= ?,		");
    	query.append("	email		= ?			");
    	query.append("WHERE vendor_id = ?		");
    	query.append("  AND comp_no   = ?		");
    	
    	Object[] objects1 = new Object[] {
    			maEqMstrVendorDetailDTO.getPerson(),
    			maEqMstrVendorDetailDTO.getOffice(),
    			maEqMstrVendorDetailDTO.getMobile(),
    			maEqMstrVendorDetailDTO.getEmail(),
    			maEqMstrVendorDetailDTO.getVendorId(),
    			maEqMstrCommonDTO.getCompNo()
    	};

    	rtnValue =  getJdbcTemplate().update(query.toString(), getObject(objects1));
    	
    	return rtnValue;
    }
}