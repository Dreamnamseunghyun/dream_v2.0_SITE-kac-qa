package dream.asset.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.MaEqMstrSpecListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrSpecListDTO;

/**
 * 설비제원(스펙) 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrSpecListDAOTarget"
 * @spring.txbn id="maEqMstrSpecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrSpecListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrSpecListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrSpecListDTO
     * @param loginUser
     * @return List
     */
    public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrSpecListDTO maEqMstrSpecListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											");
        query.append("       ''						seqNo,				");
        query.append("       '' isDelCheck,								");
        query.append("       x.equip_id 			equipId,			");
        query.append("       x.eqspec_id 			eqSpecId,			");
        query.append("       x.categ 				categ,				");
        query.append("       x.prompt 				prompt,				");
        query.append("       x.response 			response,			");
        query.append("       x.uom 					uom					");
        query.append("FROM   TAEQSPEC x									");
        query.append("WHERE 1=1											");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqMstrSpecListDTO,loginUser));
        query.append("ORDER BY x.ord_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQSPEC						");
    	query.append("WHERE  eqspec_id 		= '"+id+"'			");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrSpecListDTO maEqMstrSpecListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqMstrSpecListDTO.getEqSpecId()))
        {
            query.getAndQuery("x.eqspec_id", maEqMstrSpecListDTO.getEqSpecId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}