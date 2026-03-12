package dream.rcm.ffail.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.rcm.ffail.dao.RcmFfailItemListDAO;
import dream.rcm.ffail.dto.RcmFfailItemListDTO;
import dream.rcm.ffail.dto.RcmFfailCommonDTO;

/**
 * 답변 목록 dao
 * @author  kim21017
 * @version $Id: RcmFfailItemListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmFfailItemListDAOTarget"
 * @spring.txbn id="rcmFfailItemListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmFfailItemListDAOSqlImpl extends BaseJdbcDaoSupportOra implements RcmFfailItemListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmFfailItemListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFfailCommonDTO
     * @param rcmFfailItemListDTO
     * @return List
     */
    public List findItemList(RcmFfailCommonDTO rcmFfailCommonDTO, RcmFfailItemListDTO rcmFfailItemListDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = rcmFfailCommonDTO.getCompNo();
        
        query.append("SELECT 		");
        query.append("       '' seqNo,                                        		");
        query.append("       '' isDelCheck,               		");
        query.append("       x.rcmffail_no rcmFfailNo,		");
        query.append("       x.description description,		");
        query.append("       x.remark remark,		");
        query.append("       x.rcmffail_id rcmFfailId                       		");
        query.append("FROM TARCMFFAIL x		");

        query.append("WHERE x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(rcmFfailCommonDTO,rcmFfailItemListDTO));
        query.append("ORDER BY x.rcmffail_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmFfailItemListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	String rcmffail_id=deleteRow;
    	
    	query.append("DELETE FROM TARCMFFAIL						");
    	query.append("WHERE rcmffail_id 	= '"+rcmffail_id+"'	");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(RcmFfailCommonDTO rcmFfailCommonDTO, RcmFfailItemListDTO rcmFfailItemListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.rcmfunc_id", rcmFfailCommonDTO.getRcmFuncId());
    	if (!"".equals(rcmFfailItemListDTO.getRcmFfailId()))
        {
            query.getAndQuery("x.rcmffail_id", rcmFfailItemListDTO.getRcmFfailId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}