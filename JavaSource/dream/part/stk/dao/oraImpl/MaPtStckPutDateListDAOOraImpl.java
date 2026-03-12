package dream.part.stk.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.stk.dao.MaPtStckPutDateListDAO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.MaPtStckPutDateListDTO;

/**
 * 예비품현재고 - 부품세부목록 dao
 * @author  euna0207
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtStckPutDateListDAOTarget"
 * @spring.txbn id="maPtStckPutDateListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtStckPutDateListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtStckPutDateListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtStckPutDateListDTO
     * @return List
     */
    public List findRecList(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
       
        query.append("SELECT                                                                                    	");
        query.append(" ''                      											AS isDelCheck        		");
        query.append(", ''                                                          	AS seqNo            		");
        query.append(", x.comp_no                                                    	AS compNo            		");
        query.append(", x.wcode_id  													AS wcodeId              	");
        query.append(", x.part_id      													AS partId            		");
//        query.append(", x.part_grade													AS ptissGrade    ");
        query.append(", SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','ko')		AS ptissGrade 				");
        query.append(", x.stock_qty 													AS stockQty               	");
        query.append(", x.unit_price  													AS unitPrice       			");
        query.append(", x.charg      													AS charg                    ");
        query.append(", x.rec_date 														AS recDate                  ");
        query.append("FROM TAPTSTOCK x																				");
        query.append("WHERE  1=1                                                                                	");
        query.append(this.getWhere(maPtStckPutDateListDTO,maPtStckDetailDTO, user));
        query.getOrderByQuery("x.rec_date ASC", maPtStckPutDateListDTO.getOrderBy(), maPtStckPutDateListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPtStckPutDateListDTO.getIsLoadMaxCount(), maPtStckPutDateListDTO.getFirstRow()));
    }
    
    public String  findTotalCount(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo = maPtStckPutDateListDTO.getCompNo();
        
        query.append("SELECT                                    ");
        query.append("      COUNT(1)                            ");
        query.append("FROM  TAPTSTOCK x							");
    	query.append("WHERE 1=1									");
        query.append(this.getWhere(maPtStckPutDateListDTO,maPtStckDetailDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
   
    
    private String getWhere(MaPtStckPutDateListDTO maPtStckPutDateListDTO, MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getAndNumKeyQuery("x.wcode_id", maPtStckDetailDTO.getWcodeId());
        query.getAndNumKeyQuery("x.part_id", maPtStckDetailDTO.getPartId());
        if(!"".equals(maPtStckPutDateListDTO.getWcodeId())){
        	query.getAndQuery("x.wcode_id", maPtStckPutDateListDTO.getWcodeId());
        	return query.toString();
        }
        return query.toString();
    }
}