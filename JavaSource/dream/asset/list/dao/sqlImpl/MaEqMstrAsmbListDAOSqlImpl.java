package dream.asset.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.MaEqMstrAsmbListDAO;
import dream.asset.list.dto.MaEqMstrAsmbListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 설비부위 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrAsmbListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrAsmbListDAOTarget"
 * @spring.txbn id="maEqMstrAsmbListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrAsmbListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrAsmbListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrAsmbListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrAsmbListDTO
     * @param loginUser
     * @return List
     */
    public List findAsmbList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrAsmbListDTO maEqMstrAsmbListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											");
        query.append("       ''						 seqNo,				");
        query.append("       '' isDelCheck,								");
        query.append("       x.equip_id 			equipId,			");
        query.append("       x.eqasmb_id 			eqAsmbId,			");
        query.append("       x.description 			eqAsmbDesc,			");
        query.append("       x.is_use 				isUse,				");
        query.append("       x.ord_no 				ordNo				");
        query.append("FROM   TAEQASMB x									");
        query.append("WHERE 1=1											");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqMstrAsmbListDTO,loginUser));
        query.append("ORDER BY x.ord_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrAsmbListDTO maEqMstrAsmbListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqMstrAsmbListDTO.getEqAsmbId()))
        {
            query.getAndQuery("x.eqasmb_id", maEqMstrAsmbListDTO.getEqAsmbId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrAsmbListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteAsmbList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQASMB						");
    	query.append("WHERE  eqasmb_id 		= '"+id+"'			");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}