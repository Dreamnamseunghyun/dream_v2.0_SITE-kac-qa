package dream.work.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.list.dao.WorkListRecListDAO;
import dream.work.list.dto.WorkListRecListDTO;

/**
 * 유지보수-투입부품-재활용 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="workListRecListDAOTarget"
 * @spring.txbn id="workListRecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkListRecListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkListRecListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param workListRecListDTO
     * @return List
     */
    public List findPtIssList(WorkListRecListDTO workListRecListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        
        query.append("SELECT  														");
        query.append("        z_seqno 							seqNo				");
        query.append("        ,'' 								isDelCheck			");
        query.append("        ,comp_no							compNo      		");
        query.append("        ,recwoparts_id 					recwopartsId		");
        query.append("        ,recptstock_id 					recptstockId		");
        query.append("        ,wopart_id 						wopartId			");
        query.append("        ,part_id 							partId			    ");
        query.append("        ,(SELECT a.description FROM TAPLANT a WHERE a.plant = WERKS) 	plantDesc	");
        query.append("        ,(SELECT b.wname FROM TAWAREHOUSE b  WHERE b.wcode = LGORT) 	wcodeDesc	");
        query.append("        ,lgort 							wcode				");
        query.append("        ,matnr 							partNo			    ");
        query.append("        ,maktx 							partDesc		    ");
        query.append("        ,werks												");
        query.append("        ,lgort												");
        query.append("        ,z_spdat 												");
        query.append("        ,z_seqno              								");
        query.append("FROM TARECWOPARTS												");
        query.append("WHERE 1 = 1       											");
        query.getAndQuery("comp_no", workListRecListDTO.getCompNo());
        query.getAndQuery("wopart_id", workListRecListDTO.getWopartId());  
        if(!"".equals(workListRecListDTO.getRecwopartsId()))
        {
        	query.getAndQuery("recwoparts_id", workListRecListDTO.getRecwopartsId());
        }
        
        query.getOrderByQuery("recwoparts_id DESC", workListRecListDTO.getOrderBy(), workListRecListDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(workListRecListDTO.getIsLoadMaxCount(), workListRecListDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(WorkListRecListDTO workListRecListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workListRecListDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TARECWOPARTS										");
        query.append("WHERE  1 = 1                                              ");
        query.getAndQuery("comp_no", workListRecListDTO.getCompNo());
        query.getAndQuery("wopart_id", workListRecListDTO.getWopartId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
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
    public int deletePtIss(String compNo, String recwopartsId)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TARECWOPARTS			          ");
    	query.append("WHERE  comp_no       = '"+compNo+"'		  ");
    	query.append("  AND  recwoparts_id = '"+recwopartsId+"'		  ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

/*
    public int deletePtIss(String ptisslistSerialId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TARECPTISSLIST                		");
        query.append("WHERE recptisslist_id = '"+ptisslistSerialId+"'   ");
        
        return this.getJdbcTemplate().update(query.toString());
    }*/

	@Override
	public int insertList(String recstockId, String wopartId) {
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TARECWOPARTS a                  		");
		query.append("USING(    SELECT       							");
		query.append("                  y.part_id partId,                      		");
		query.append("                  y.part_no MATNR,                           		");
		query.append("                  (SELECT b.plant FROM TAWAREHOUSE b WHERE b.wcode_id = x.wcode_id) WERKS,                           		");
		query.append("                  (SELECT A.wcode FROM TAWAREHOUSE A WHERE A.wcode_id = x.wcode_id) LGORT,                           		");
		query.append("                  y.description MAKTX,                           		");
		query.append("                  x.spdate Z_SPDAT,                           		");
		query.append("                  x.seqno Z_SEQNO,                        		");
		query.append("                  ? wopartId,                        		");
		query.append("                  x.recptstock_id recptstockId,        		");
		query.append("                  x.comp_no compNo                  		");
		query.append("          FROM TARECPTSTOCK  x INNER JOIN TAPARTS y ON x.part_id = y.part_id AND y.is_use= 'Y'      		");
		query.append("          WHERE recptstock_id = ? ) b             ");
		query.append("ON(   a.recwoparts_id = b.recptstockId        	");
		query.append("    AND a.wopart_id =  b.wopartId          	");
		query.append("   )                                        		");
		query.append("WHEN MATCHED THEN                        			");
		query.append("  UPDATE SET                             			");
		query.append("         a.MAKTX = b.MAKTX               			");
		query.append("WHEN NOT MATCHED THEN                    			");
		query.append("  INSERT (                               			");
		query.append("          a.comp_no		,a.recwoparts_id        ");
		query.append("         ,a.wopart_id  	,a.part_id 			,a.werks    		");
		query.append("         ,a.lgort  		,a.matnr  			,a.maktx    		");
		query.append("         ,a.z_spdat  		,a.z_seqno	   		,a.recptstock_id	");
		query.append("         )                               							");
		query.append("  VALUES (         												");
		query.append("          b.compNo     	,SQARECWOPARTS_ID.nextval           	");
		query.append("         ,b.wopartId		,b.partId			,b.WERKS      		");
		query.append("         ,b.LGORT         ,b.MATNR            ,b.MAKTX  			");
		query.append("         ,b.Z_SPDAT  		,b.Z_SEQNO    	   	,b.recptstockId		");
		query.append("         )                               							");

		Object[] objects = new Object[] {
                
				wopartId,
				recstockId
                
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateStatus(String stockId, String status) 
	{
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TXRECPTSTOCK SET	                	");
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