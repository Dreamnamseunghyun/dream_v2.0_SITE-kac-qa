package dream.asset.list.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.LovEqToolAcListDAO;
import dream.asset.list.dto.LovEqToolAcListDTO;

/**
 * LOV - List DAO implements
 * @author youngjoo38
 * @version $Id: LovEqToolAcListDAOSqlImpl.java,v 1.0 2015/12/02 09:12:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="lovEqToolAcListDAOTarget"
 * @spring.txbn id="lovEqToolAcListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEqToolAcListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovEqToolAcListDAO
{
	public List findList(LovEqToolAcListDTO lovEqToolAcListDTO, User user, Map<String, String> columnMap,
			Map<String, String> conditionMap) throws Exception
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                 ");
        query.append("x.equip_id                             ");
        query.append(",y.description                         ");
        query.append("FROM   TAEQTOOL x, TAEQUIPMENT y       ");
        query.append("WHERE  1=1                             ");
        query.append("AND     x.comp_no = y.comp_no          ");
        query.append("AND     x.equip_id = y.equip_id        ");
    	query.append(this.getWhere(lovEqToolAcListDTO, user, columnMap, conditionMap));
        query.getOrderByQuery("y.description", lovEqToolAcListDTO.getOrderBy(), lovEqToolAcListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(lovEqToolAcListDTO.getIsLoadMaxCount(), lovEqToolAcListDTO.getFirstRow()));
    } 

	private String getWhere(LovEqToolAcListDTO lovEqToolAcListDTO, User user, Map<String, String> columnMap,
			Map<String, String> conditionMap)
    {        
	    QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("x.is_standard_eq", "Y");
		query.getStringEqualQuery("y.is_last_version", "Y");
        //설비코드명
        query.getLikeQuery("y.description", lovEqToolAcListDTO.getEquipDesc());
        //설비코드
        query.getLikeQuery("x.equip_id", lovEqToolAcListDTO.getEquipId());

    	return query.toString();
    }

    public String findTotalCount(LovEqToolAcListDTO lovEqToolAcListDTO, User user, Map<String, String> columnMap,
			Map<String, String> conditionMap) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT					             ");
        query.append("		COUNT(1)			             ");
        query.append("FROM TAEQTOOL x , TAEQUIPMENT y  		 ");
    	query.append("WHERE  1=1				             ");
        query.append("AND     x.comp_no = y.comp_no          ");
        query.append("AND     x.equip_id = y.equip_id        ");
    	query.append(this.getWhere(lovEqToolAcListDTO, user, columnMap, conditionMap));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}