package enhance.dymos.malayout.mamtlmold.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.malayout.mamtlmold.dao.MaMtlMoldLayoutDAO;
import enhance.dymos.malayout.mamtlmold.dto.MaMtlMoldLayoutCommonDTO;

/**
 * 금형 layout DAO
 * @author  kim21017
 * @version $Id: MaMtlMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMtlMoldLayoutDAOTarget"
 * @spring.txbn id="maMtlMoldLayoutDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMtlMoldLayoutDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMtlMoldLayoutDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMtlMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param loginId
     * @return maMtlMoldLayoutCommonDTO
     */
	public String[][] findEquip(MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO)
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("WITH FINDEQ AS( 								");
		query.append("     SELECT y.eqstrloc_no AS no                 ");
		query.append("           ,ISNULL(x.description,'')+' '+ISNULL(x.old_eq_no,'') AS equipDesc	");
		query.append("       FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	                       ");
		query.append("      WHERE 1=1                               ");
		query.getStringEqualQuery("x.comp_no", maMtlMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("        AND isnumeric(y.eqstrloc_no) = 1		");
		query.append("  UNION ALL                                   ");
		query.append("     SELECT '41' AS no                        ");
		query.append("           ,CONVERT(VARCHAR,count(*))         ");
		query.append("       FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	                       ");
		query.append("      WHERE 1=1                               ");
		query.getStringEqualQuery("x.comp_no", maMtlMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("        AND y.eqstrloc_no='STOCK'               ");
		query.append("  UNION ALL                                   ");
		query.append("     SELECT '42' AS no                        ");
		query.append("            ,CONVERT(VARCHAR,count(*))        ");
		query.append("       FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	                       ");
		query.append("      WHERE 1=1                               ");
		query.getStringEqualQuery("x.comp_no", maMtlMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("        AND y.eqstrloc_no='IR'                  ");
		query.append("  UNION ALL                                   ");
		query.append("     SELECT '43' AS no                        ");
		query.append("            ,CONVERT(VARCHAR,count(*))        ");
		query.append("       FROM TAEQUIPMENT  x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	                      ");
		query.append("      WHERE 1=1                               ");
		query.getStringEqualQuery("x.comp_no", maMtlMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("        AND y.eqstrloc_no='ER' 					");
		query.append(") 											");
		query.append(" 												");
		query.append("SELECT no,  									");
		query.append("    	 STUFF((SELECT ',' + equipDesc 			");
		query.append("                FROM findEq 					");
		query.append("               WHERE no = a.no 				");
		query.append("                 FOR XML PATH('') 			");
		query.append("             ), 1, 1, '') equipDesc      		");
		query.append("  FROM findEq a                               ");
		query.append(" GROUP BY a.NO                                ");
		query.append(" ORDER BY CONVERT(INT, a.NO) 					");

		List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.toStringArray(resultList);
    }
	
}