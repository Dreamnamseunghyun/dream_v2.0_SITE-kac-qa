package dream.rcm.fmea.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.fmea.dao.RcmFmeaCdListDAO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * 목록 dao
 * @author  kim21017
 * @version $Id: RcmFmeaCdListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmFmeaCdListDAOTarget"
 * @spring.txbn id="rcmFmeaCdListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmFmeaCdListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmFmeaCdListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmFmeaCdListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCommonDTO
     * @param rcmFmeaCdListDTO
     * @return List
     */
    public List findList(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCdListDTO rcmFmeaCdListDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 									");
        query.append("       '' 				seqNo			");
        query.append("       ,'' 				isDelCheck		");
        query.append("       ,x.mofail_desc 	moFailDesc      ");
        query.append("       ,x.cafail_desc 	caFailDesc 		");
        query.append("       ,x.effail_desc 	efFailDesc      ");
        query.append("       ,x.remark							");
        query.append("       ,x.rcmfmeacd_id 	rcmFmeaCdId		");
        query.append("FROM   TARCMFMEACD x 					    ");
        query.append("WHERE  x.comp_no = '"+rcmFmeaCommonDTO.getCompNo()+"'	");
        query.append(this.getWhere(rcmFmeaCommonDTO,rcmFmeaCdListDTO));
        query.append("ORDER BY rcmfmeacd_id DESC				");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmFmeaCdListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @return
     */
    public int deleteList(String deleteRow)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TARCMFMEACD					");
    	query.append("WHERE rcmfmeacd_id 	= '"+deleteRow+"'	");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCdListDTO rcmFmeaCdListDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	if (!"".equals(rcmFmeaCdListDTO.getRcmfmeaCdId()))
        {
            query.getAndQuery("rcmfmeacd_id", rcmFmeaCdListDTO.getRcmfmeaCdId());
            return query.toString();
        }
    	query.getAndQuery("rcmfmea_id", rcmFmeaCommonDTO.getRcmfmeaId());
    	
    	return query.toString();
    }
}