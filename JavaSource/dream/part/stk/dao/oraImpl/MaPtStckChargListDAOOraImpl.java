package dream.part.stk.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.stk.dao.MaPtStckChargListDAO;
import dream.part.stk.dto.MaPtStckCommonDTO;

/**
 * 예비품현재고 - 부품세부목록 dao
 * @author  kim21017
 * @version $Id: MaPtStckChargListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPtStckChargListDAOTarget"
 * @spring.txbn id="maPtStckChargListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtStckChargListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtStckChargListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPtStckChargListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtStckChargCommonDTO
     * @return List
     */
    public List findChargList(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT  ");
        query.append("       ''  														AS isDelCheck	");
        query.append("       ,''  														AS seqNo 		");
        query.append("       ,(SELECT wname  															");
        query.append("         FROM   TAWAREHOUSE                       								");
        query.append("         WHERE  comp_no  = x.comp_no                         						");
        query.append("         AND    wcode_id = x.wcode_id 											");
        query.append("       )															AS wname 		");
        query.append("       ,y.part_no 												AS partNo 		");
        query.append("       ,x.charg 																	");
        query.append("       ,x.rec_date 												AS recDate 		");
        query.append("       ,SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','ko')	AS partGrade 	");
        query.append("       ,x.stock_qty 												AS stockQty    	");
        query.append("FROM    TAPTSTOCK x  																");
        query.append("    INNER JOIN TAPARTS y ON x.comp_no = y.comp_no AND x.part_id = y.part_id 		");
        query.append("WHERE  1=1  																		");
        query.append(this.getWhere(maPtStckCommonDTO, loginUser));
        query.append("ORDER by x.rec_date desc															");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPtStckChargListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtStckChargCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.part_id", maPtStckCommonDTO.getPartId());
        query.getAndQuery("x.wcode_id", maPtStckCommonDTO.getWcodeId());
        
        return query.toString();
    }
    
    /**
     * find Total Count
     * @author  kim21017
     * @version $Id: MaPtStckChargListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtStckChargCommonDTO
     * @return List
     */
    public String findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append(" SELECT								");
        query.append("        count(1)        				");
        query.append("FROM    TAPTSTOCK x  																");
        query.append("    INNER JOIN TAPARTS y ON x.comp_no = y.comp_no AND x.part_id = y.part_id 		");
        query.append("WHERE   1=1  																		");
        query.append(this.getWhere(maPtStckCommonDTO, loginUser));
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
}