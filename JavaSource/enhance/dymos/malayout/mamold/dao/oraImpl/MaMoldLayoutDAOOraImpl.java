package enhance.dymos.malayout.mamold.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaMoldLayoutDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMoldLayoutDAO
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
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT no, TO_CHAR(WM_CONCAT(equipDesc))	");
		query.append("FROM	(									");
		query.append("	SELECT y.eqstrloc_no AS no				");
		query.append("		   ,x.description||' '||x.old_eq_no AS equipDesc	");
		query.append("	FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	");
		query.append("	WHERE 1=1								");
		query.getStringEqualQuery("x.comp_no", maMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("	AND  y.eqstrloc_no not in ('STOCK','IR','ER') ");
		query.append("UNION ALL									");
		query.append("	SELECT '33' AS no						");
		query.append("		   ,TO_CHAR(count(*))				");
		query.append("	FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	");
		query.append("	WHERE 1=1								");
		query.getStringEqualQuery("x.comp_no", maMoldLayoutCommonDTO.getCompNo());
		query.getStringEqualQuery("x.eqctg_type", "MD");
		query.append("	AND  y.eqstrloc_no in ('STOCK','IR','ER') ");
		query.append(") 										");
		query.append("GROUP BY NO								");
		query.append("ORDER BY TO_NUMBER(NO)					");

		List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }
	
}