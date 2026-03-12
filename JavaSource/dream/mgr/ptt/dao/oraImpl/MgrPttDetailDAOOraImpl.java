package dream.mgr.ptt.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.mgr.ptt.dao.MgrPttDetailDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttDetailDTO;

/**
 * 파티션관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="mgrPttDetailDAOTarget"
 * @spring.txbn id="mgrPttDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrPttDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrPttDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param empId
     * @return
     */
    public MgrPttDetailDTO findDetail(User user, String id)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT								                    		");
        query.append("       x.table_name                              	tableName		");
        query.append("       ,x.description		                    		    		");
        query.append("       ,y.tableptt_type		                    tablePttType	");
        query.append("       ,SFACODE_TO_DESC(y.tableptt_type, 'TABLEPTT_TYPE', 'SYS', ?, ?)   tablePttTypeDesc    ");
        query.append(" 		 ,(SELECT TO_NUMBER( 										");
        query.append("                DBMS_XMLGEN.GETXMLTYPE('SELECT COUNT(*) c FROM ' || table_name).Extract('//text()') ");
        query.append("                ) 												");
        query.append("          FROM  USER_TABLES  										");
        query.append("          WHERE table_name = x.table_name)        rowCount 		");
        query.append("       ,y.remark                   								");
        query.append("       ,x.table_id                      			tableId			");
        query.append("       ,y.tableptt_id                      		tablePttId		");
        query.append("FROM   TATABLE x LEFT OUTER JOIN TATABLEPTT y                		");
        query.append("			ON x.table_id = y.table_id                        		");
        query.append("		LEFT OUTER JOIN TATABLEPTTSUB z 			            	");
        query.append("			ON y.comp_no = z.comp_no                        		");
        query.append("			AND y.tableptt_id = z.tableptt_id                 		");
        query.append("WHERE  x.table_id  = ?											");
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getLangId()
        		,id
                };
    
        MgrPttDetailDTO mgrPttDetailDTO = 
        		(MgrPttDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MgrPttDetailDTO()));
        
        return mgrPttDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int updateDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TATABLEPTT a																				");
    	query.append("USING(	SELECT 	? compNo,																			");
    	query.append("					? tableId,																			");
    	query.append("					? tablePttId,																		");
    	query.append("					? tablePttType,																		");
    	query.append("					? remark																			");
    	query.append("			FROM DUAL) b																				");
    	query.append("ON(	a.comp_no = b.compNo																			");
    	query.append("	AND a.table_id = b.tableId	)																		");
    	query.append("WHEN MATCHED THEN																						");
    	query.append("	UPDATE SET 	a.tableptt_type = b.tablePttType,														");
    	query.append("				a.remark = b.remark																		");
    	query.append("WHEN NOT MATCHED THEN																					");
	    query.append("	INSERT (a.comp_no,		a.table_id,		a.tableptt_id,			a.tableptt_type,	a.remark	)	");
    	query.append("	VALUES (b.compNo,		b.tableId,		b.tablePttId,			b.tablePttType,		b.remark	)	");
    	
    	Object[] objects = new Object[] {
    			mgrPttCommonDTO.getCompNo()
    			,mgrPttCommonDTO.getTableId()
    			,mgrPttDetailDTO.getTablePttId()
    			,mgrPttDetailDTO.getTablePttType()
    			,mgrPttDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail apply
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int applyDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TATABLEPTTSUB SET	");
    	query.append("	is_partitoned 	= ?		");
    	query.append("WHERE comp_no		= ?		");
    	query.append("AND 	tableptt_id = ?		");
    	query.append("AND 	is_use 		= 'Y'	");
    	
    	Object[] objects = new Object[] {
    			"Y"
    			,mgrPttCommonDTO.getCompNo()
    			,mgrPttDetailDTO.getTablePttId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}