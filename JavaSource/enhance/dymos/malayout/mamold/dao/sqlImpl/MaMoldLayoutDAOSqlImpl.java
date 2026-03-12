package enhance.dymos.malayout.mamold.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.malayout.mamold.dao.MaMoldLayoutDAO;
import enhance.dymos.malayout.mamold.dto.MaMoldLayoutCommonDTO;

/**
 * 금형 layout DAO
 * @author  kim21017
 * @version $Id: MaMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMoldLayoutDAOTarget"
 * @spring.txbn id="maMoldLayoutDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMoldLayoutDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMoldLayoutDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param loginId
     * @return maMoldLayoutCommonDTO
     */
	public String[][] findEquip(MaMoldLayoutCommonDTO maMoldLayoutCommonDTO)
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("WITH findEq AS( 									");
		query.append("    SELECT y.eqstrloc_no AS no                 		");
		query.append("           ,ISNULL(x.description,'')+' '+ISNULL(x.old_eq_no, '') AS equipDesc	");
		query.append("      FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	                         	");
		query.append("     WHERE 1=1                                 	");
		query.getStringEqualQuery("x.comp_no", maMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("       AND y.eqstrloc_no NOT IN ('STOCK','IR','ER')	");
		query.append("	UNION ALL                                     	");
		query.append("    SELECT '33' AS no                         	");
		query.append("           ,CONVERT(VARCHAR,count(*))             ");
		query.append("      FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	                         	");
		query.append("     WHERE 1=1                                 	");
		query.getStringEqualQuery("x.comp_no", maMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("       AND y.eqstrloc_no IN ('STOCK','IR','ER')  	");
		query.append(") 												");
		query.append(" 													");
		query.append("SELECT no,  										");
		query.append("    	 STUFF((SELECT ',' + equipDesc 				");
		query.append("             	  FROM findEq 						");
		query.append("            	 WHERE no = a.no 					");
		query.append("                 FOR XML PATH('') 				");
		query.append("             ), 1, 1, '') equipDesc      			");
		query.append("  FROM findEq a                                   ");
		query.append(" GROUP BY a.NO                                 	");
		query.append(" ORDER BY CONVERT(INT, a.NO) 						");

		List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.toStringArray(resultList);
    }
	
}