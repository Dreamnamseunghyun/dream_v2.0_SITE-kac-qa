package dream.mgr.ptt.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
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
public class MgrPttDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MgrPttDetailDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT								                    		");
        query.append("       x.emp_id                              		empId			");
        query.append("       ,x.emp_name		                    	empName	    	");
        query.append("       ,SFAIDTODESC(x.dept_id, '', 'DEPT' , ?)	deptDesc   		");
        query.append("       ,''                          				empPosiDesc		");
        query.append("       ,x.grade                       			empGradeDesc	");
        query.append("       ,''                       					hireDate		");
        query.append("       ,x.is_join                      			isJoin			");
        query.append("FROM   TAEMP x						                    		");
        query.append("WHERE  x.comp_no = ?												");
        query.append("  AND  x.emp_id  = ?												");
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getCompNo()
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("MERGE INTO TATABLEPTT a																				");
    	query.append("USING(	SELECT 	? compNo,																			");
    	query.append("					? tableId,																			");
    	query.append("					? tablePttType,																		");
    	query.append("					? remark																			");
    	query.append("			FROM DUAL) b																				");
    	query.append("ON(	a.comp_no = b.compNo																			");
    	query.append("	AND a.table_id = b.tableId	)																		");
    	query.append("WHEN MATCHED THEN																						");
    	query.append("	UPDATE SET 	a.tableptt_type = b.tablePttType,														");
    	query.append("				a.remark = b.remark																		");
    	query.append("WHEN NOT MATCHED THEN																					");
	    query.append("	INSERT (a.comp_no,		a.table_id,		a.tablepttId,			a.tableptt_type,	a.remark	)	");
    	query.append("	VALUES (b.compNo,		b.tableId,		SQATABLEPTT_ID.NEXTVAL,	b.tablePttType,		b.remark	)	");
    	
    	Object[] objects = new Object[] {
    			mgrPttCommonDTO.getCompNo()
    			,mgrPttCommonDTO.getTableId()
    			,mgrPttDetailDTO.getTablePttType()
    			,mgrPttDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public int applyDetail(MgrPttDetailDTO mgrPttDetailDTO,
			MgrPttCommonDTO mgrPttCommonDTO) {
		// TODO Auto-generated method stub
		return 0;
	}
}