package dream.part.iss.wo.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.iss.wo.dao.PartIssWoRecListDAO;
import dream.part.iss.wo.dto.PartIssWoRecListDTO;

/**
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="partIssWoRecListDAOTarget"
 * @spring.txbn id="partIssWoRecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PartIssWoRecListDAOOraImpl extends BaseJdbcDaoSupportOra implements PartIssWoRecListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param partIssWoRecListDTO
     * @return List
     */
    public List findPtIssList(PartIssWoRecListDTO partIssWoRecListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        
        query.append("SELECT  												");
        query.append("        z_seqno seqNo									");
        query.append("        ,'' isDelCheck								");
        query.append("        ,recptisslist_id recptisslistId   			");
        query.append("        ,ptisslist_id ptisslistId						");
        query.append("        ,recptstock_id recptstockId					");
        query.append("        ,part_id partId								");
        query.append("        ,(SELECT a.description FROM TAPLANT a WHERE a.plant = WERKS) plantDesc	");
        query.append("        ,(SELECT b.wname FROM TAWAREHOUSE b  WHERE b.wcode = LGORT) wname	");
        query.append("        ,lgort wcode									");
        query.append("        ,matnr partNo									");
        query.append("        ,maktx partDesc								");
        query.append("       ,(SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = c.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = c.part_id)      ");
        query.append("       )              AS parentPart                            ");
        query.append("        ,werks										");
        query.append("        ,lgort										");
        query.append("        ,z_spdat 										");
        query.append("        ,z_seqno              						");
        query.append("        ,iss_status issStatus    						");
        query.append("FROM TARECPTISSLIST	c								");
        query.append("WHERE 1 = 1       									");
        query.getAndQuery("ptisslist_id", partIssWoRecListDTO.getPtisslistId());       
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePtIss(String compNo, String wcodeId, String partId, String partGrade)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TARECPTISSLIST			              ");
    	query.append("WHERE  comp_no       = '"+compNo+"'		  ");
    	query.append("  AND  wcode_id      = '"+wcodeId+"'		  ");
    	query.append("  AND  part_id       = '"+partId+"'		  ");
    	query.append("  AND  part_grade    = '"+partGrade+"'	  ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }


    public int deletePtIss(String ptisslistSerialId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TARECPTISSLIST                		");
        query.append("WHERE recptisslist_id = '"+ptisslistSerialId+"'   ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

	@Override
	public int insertList(String recStockId, String ptisslistId) {
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TARECPTISSLIST a                  		");
		query.append("USING(    SELECT       							");
		query.append("                  y.part_id partId,               ");
		query.append("                  y.part_no MATNR,               	");
		query.append("                  z.plant WERKS,               	");
		query.append("                  z.wcode LGORT,               	");
		query.append("                  y.description MAKTX,            ");
		query.append("                  spdate Z_SPDAT,               	");
		query.append("                  seqno Z_SEQNO,					");
		query.append("                  ? ptisslistId,					");
		query.append("                  recptstock_id recptstockId,		");
		query.append("                  x.comp_no compNo                ");
		query.append("          FROM TARECPTSTOCK x inner join taparts y on x.part_id = y.part_id inner join tawarehouse z on z.wcode_id = x.wcode_id ");
		query.append("          WHERE recptstock_id = ? ) b             ");
		query.append("ON(   a.recptstock_Id = b.recptstockId        	");
		query.append("    AND a.ptisslist_Id =  b.ptisslistId          	");
		query.append("   )                                        		");
		query.append("WHEN MATCHED THEN                        			");
		query.append("  UPDATE SET                             			");
		query.append("         a.MAKTX = b.MAKTX               			");
		query.append("WHEN NOT MATCHED THEN                    			");
		query.append("  INSERT (                               			");
		query.append("          a.comp_no,   	 a.RECPTISSLIST_ID                  ");
		query.append("         ,a.MATNR  		,a.WERKS  			,a.LGORT    	");
		query.append("         ,a.MAKTX  		,a.Z_SPDAT  		,a.Z_SEQNO    	");
		query.append("         ,a.ptisslist_id  ,a.recptstock_id	,a.part_id   	");
		query.append("         )                               						");
		query.append("  VALUES (         											");
		query.append("          b.compNo     	,SQARECPTISSLIST_ID.nextval         ");
		query.append("         ,b.MATNR  		,b.WERKS  			,b.LGORT    	");
		query.append("         ,b.MAKTX  		,b.Z_SPDAT  		,b.Z_SEQNO    	");
		query.append("         ,b.ptisslistId  	,b.recptstockId   	,b.partId 		");
		query.append("         )                               						");

		Object[] objects = new Object[] {
                
				ptisslistId,
				recStockId
                
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateStatus(String stockId, String status) 
	{
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TARECPTSTOCK SET	                	");
    	query.append("	     recptstock_status = ?     				");
    	query.append("WHERE  1 = 1            						");
    	query.append("  AND  recptstock_id        = ?	            ");
    	
    	Object[] objects = new Object[] {
    			status,
    			stockId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

    
}