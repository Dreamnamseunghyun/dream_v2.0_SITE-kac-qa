package intf.dream.android.online.finder.equip.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.finder.equip.dao.AnOnFinderEquipListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnFinderEquipListDAOTarget"
 * @spring.txbn id="anOnFinderEquipListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnFinderEquipListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnFinderEquipListDAO
{
	public List findEquipList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String equipDesc = String.valueOf(map.get("equipDesc"));
		String eqctgType = String.valueOf(map.get("eqctgType"));
		String itemNo = String.valueOf(map.get("itemNo"));
		String deptId = String.valueOf(map.get("deptId"));
		String eqLocId = String.valueOf(map.get("eqLocId"));   	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT									");
        query.append("         x.equip_id		AS equipId		");
        query.append("         ,x.item_no		AS itemNo		");
        query.append("         ,x.description	AS equipDesc	");
        query.append("         ,x.eqloc_id		AS eqLocId		");
        query.append("         ,y.full_desc		AS eqLocDesc	");
        query.append("FROM TAEQUIPMENT x INNER JOIN TAEQLOC y	");
        query.append("ON x.comp_no = y.comp_no					");
        query.append("AND x.eqloc_id = y.eqloc_id				");
        query.append("WHERE 1=1									");
        query.append("AND x.is_last_version='Y'					");
        query.getAndQuery("x.comp_no",compNo);
        query.getLikeQuery("x.item_no+x.description", equipDesc);
        query.getAndQuery("x.eqctg_type",eqctgType);
        query.getAndQuery("x.item_no", itemNo);
        
        query.getEqLocLevelQuery("x.eqloc_id", eqLocId, "", compNo);
        query.getDeptLevelQuery("x.dept_id", deptId, "", compNo);
        
        query.append("ORDER BY x.item_no	");
        return getJdbcTemplate().queryForList(query.toString());
    } 

}