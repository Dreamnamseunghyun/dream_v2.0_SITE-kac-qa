package dream.rcm.fmea.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.fail.code.dto.MaFailureDetailDTO;
import dream.rcm.fmea.dao.RcmFmeaCdDetailDAO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * 상세 dao
 * @author  kim21017
 * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmFmeaCdDetailDAOTarget"
 * @spring.txbn id="rcmFmeaCdDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmFmeaCdDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements RcmFmeaCdDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdListDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public RcmFmeaCdDetailDTO findDetail(RcmFmeaCdListDTO rcmFmeaCdListDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = rcmFmeaCommonDTO.getCompNo();
        
        query.append("SELECT 									");
        query.append("       x.rcmfmeacd_id 	rcmfmeaCdId		");
        query.append("       ,x.mofail_id 		mofailId        ");
        query.append("       ,x.mofcd    		mofcd           ");
        query.append("       ,x.mofail_desc 	mofailDesc      ");
        query.append("       ,x.cafail_id 		cafailId        ");
        query.append("       ,x.cafcd 			cafcd           ");
        query.append("       ,x.cafail_desc 	cafailDesc      ");
        query.append("       ,x.effail_id 		effailId        ");
        query.append("       ,x.effcd 			effcd           ");
        query.append("       ,x.effail_desc 	effailDesc      ");
        query.append("       ,x.remark							");
        query.append("FROM   TARCMFMEACD x  					");
        query.append("WHERE  x.comp_no 		= ?					");
        query.append("  AND  x.rcmfmea_id 	= ?					");
        
        Object[] objects = new Object[] {
        	rcmFmeaCommonDTO.getCompNo()
        	,rcmFmeaCommonDTO.getRcmfmeaId()
        };
    
        RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO1 = 
        		(RcmFmeaCdDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new RcmFmeaCdDetailDTO()));
        
        return rcmFmeaCdDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public int updateDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TARCMFMEACD SET            ");
    	query.append("      cafail_id           = ?		");
    	query.append("      ,cafcd           	= ?		");
    	query.append("      ,cafail_desc        = ?		");
    	query.append("      ,effail_id         	= ?		");
    	query.append("      ,effcd        		= ?		");
    	query.append("      ,effail_desc       	= ?    	");
    	query.append("      ,remark          	= ?		");
    	query.append("WHERE rcmfmeacd_id        = ?     ");
    	query.append("  AND comp_no             = ?     ");

    	
    	Object[] objects = new Object[] {
    			rcmFmeaCdDetailDTO.getCafailId()
    			,rcmFmeaCdDetailDTO.getCafcd()
    			,rcmFmeaCdDetailDTO.getCafailDesc()
    			,rcmFmeaCdDetailDTO.getEffailId()
    			,rcmFmeaCdDetailDTO.getEffcd()
    			,rcmFmeaCdDetailDTO.getEffailDesc()
    			,rcmFmeaCdDetailDTO.getRemark()
    			,rcmFmeaCdDetailDTO.getRcmfmeaCdId()
    			,rcmFmeaCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public int insertDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TARCMFMEACD (                         ");
    	query.append("	comp_no,        rcmfmea_id,		rcmfmeacd_id,	");
    	query.append("	mofail_id,	    mofcd,			mofail_desc,	");
    	query.append("	cafail_id,	    cafcd,			cafail_desc,	");
    	query.append("	effail_id,		effcd,			effail_desc,	");
    	query.append("	remark          								");
    	query.append(") VALUES (                      					");
    	query.append("  ?,              ?,                ?,            ");
    	query.append("  ?,              ?,                ?,     		");
    	query.append("  ?,              ?,                ?,            ");
    	query.append("  ?,              ?,                ?,           	");
    	query.append("  ?                   							");
    	query.append("    )                                          	");

    	
    	Object[] objects = new Object[] {
    			rcmFmeaCommonDTO.getCompNo()
    			,rcmFmeaCommonDTO.getRcmfmeaId()
    			,rcmFmeaCdDetailDTO.getRcmfmeaCdId()
    			,rcmFmeaCdDetailDTO.getMofailId()
    			,rcmFmeaCdDetailDTO.getMofcd()
    			,rcmFmeaCdDetailDTO.getMofailDesc()
    			,rcmFmeaCdDetailDTO.getCafailId()
    			,rcmFmeaCdDetailDTO.getCafcd()
    			,rcmFmeaCdDetailDTO.getCafailDesc()
    			,rcmFmeaCdDetailDTO.getEffailId()
    			,rcmFmeaCdDetailDTO.getEffcd()
    			,rcmFmeaCdDetailDTO.getEffailDesc()
    			,rcmFmeaCdDetailDTO.getRemark()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}