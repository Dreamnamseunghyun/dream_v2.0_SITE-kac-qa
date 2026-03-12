package enhance.ottogi.maeq.mamstr.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqMstrVendorListDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;

/**
 * 설비거래처 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrVendorListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrVendorListDAOTarget"
 * @spring.txbn id="maEqMstrVendorListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrVendorListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrVendorListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrVendorListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrVendorListDTO
     * @param loginUser
     * @return List
     */
    public List findVendorList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrVendorListDTO maEqMstrVendorListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' seqNo,										");
        query.append("       '' isDelCheck,									");
        query.append("       x.equip_id 			equipId,				");
        query.append("       x.eqvendor_id 			eqVendorId,				");
        query.append("       y.vendor_no 			vendorNo,				");
        query.append("       y.description 			vendorDesc,				");
        query.append("       y.address 				address,				");
        query.append("       y.repname 				repName,				");
        query.append("       y.person 				person,					");
        query.append("       y.office 				office,					");
        query.append("       y.mobile 				mobile,					");
        query.append("       y.email 				email					");
        query.append("FROM   TAEQVENDOR x, TAVENDOR y						");
        query.append("WHERE  x.comp_no  = y.comp_no							");
        query.append("  AND  x.vendor_id = y.vendor_id						");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqMstrVendorListDTO,loginUser));
        query.append("ORDER BY y.description								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrVendorListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteVendorList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQVENDOR					");
    	query.append("WHERE  eqvendor_id 	= '"+id+"'			");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrVendorListDTO maEqMstrVendorListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqMstrVendorListDTO.getEqVendorId()))
        {
            query.getAndQuery("x.eqvendor_id", maEqMstrVendorListDTO.getEqVendorId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}