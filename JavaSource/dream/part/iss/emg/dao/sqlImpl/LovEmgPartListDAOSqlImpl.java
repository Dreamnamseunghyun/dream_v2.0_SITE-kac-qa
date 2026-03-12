package dream.part.iss.emg.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.part.iss.emg.dao.LovEmgPartListDAO;
import dream.part.iss.emg.dto.LovEmgPartListDTO;

/**
 * 긴급출고 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovEmgPartListDAOTarget"
 * @spring.txbn id="lovEmgPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEmgPartListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovEmgPartListDAO
{
    /**
     * 항목 검색
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEmgPartListDTO
     * @param loginUser
     * @return
     */
    public List findEmgPartList(LovEmgPartListDTO lovEmgPartListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT																			");
        query.append("        '' seqNo     																");
        query.append("        ,'' isDelCheck     														");
        query.append("        ,ptemgisslist_id ptemgisslistId     										");
        query.append("        ,(SELECT a.description     												");
        query.append("          FROM   TADEPT a     													");
        query.append("          WHERE  a.dept_id = x.issue_dept) issueDept,     						");
        query.getDate("issue_date", "issueDate,");
//        query.append("        ,issue_date issueDate     ");
        query.append("        y.part_no partNo     														");
        query.append("        ,y.full_desc partDesc     												");
        query.append("        ,x.part_grade partGrade     												");
        query.append("        ,dbo.SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+loginUser.getLangId()+"') partGradeDesc  ");
        query.append("        ,x.issue_qty issueQty     												");
        query.append("        ,(SELECT emp_name     													");
        query.append("          FROM   TAEMP a     														");
        query.append("          WHERE  a.emp_id = rec_by) recByName     								");
        query.append("        ,ptemgiss_status ptemgissStatus     										");
        query.append("        ,dbo.SFACODE_TO_DESC(x.ptemgiss_status,'PTEMGISS_STATUS','SYS','','"+loginUser.getLangId()+"') ptemgissStatusDesc     ");
        query.append("        ,ptemg_task_status ptemgTaskStatus     									");
        query.append("        ,dbo.SFACODE_TO_DESC(x.ptemg_task_status,'PTEMG_TASK_STATUS','SYS','','"+loginUser.getLangId()+"') ptemgTaskStatusDesc     ");
        query.append("        ,(SELECT a.wo_no     														");
        query.append("          FROM   TAWORKORDER a     												");
        query.append("          WHERE  a.wkor_id = x.wkor_id) woNo     									");
        query.append("        ,(SELECT a.description     												");
        query.append("          FROM   TAWORKORDER a     												");
        query.append("          WHERE  a.wkor_id = x.wkor_id) woDesc     								");
        query.append("        ,x.remark     															");
        query.append("FROM TAPTEMGISSLIST x, TAPARTS y     												");
        query.append("WHERE x.part_id = y.part_id     													");
        query.append(this.getWhere(lovEmgPartListDTO, loginUser));
        query.append("ORDER BY ptemgisslist_id DESC                          							");
        
        return getJdbcTemplate().queryForList(query.toString());

    }

	public void inputEmgPart(LovEmgPartListDTO lovEmgPartListDTO, String wopartId, User user) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAWOPARTS ( comp_no, wopart_id, wkor_id, wcode_id, part_id, part_grade, use_qty, remark, unit_price, tot_price ) 		");
		query.append("SELECT comp_no                                       		");
		query.append("       ,?         					   	        		");
		query.append("       ,?                                            		");
		query.append("       ,wcode_id                                    		");
		query.append("       ,part_id                                    		");
		query.append("       ,part_grade                                		");
		query.append("       ,issue_qty                        	        		");
		query.append("       ,'Emg. Issued S/Part'                              ");
		query.append("       ,(SELECT unit_price     		   	        		");
		query.append("         FROM   TAPTSTOCK a     		   	        		");
		query.append("         WHERE  a.comp_no =  x.comp_no               		");
		query.append("           AND  a.wcode_id = x.wcode_id              		");
		query.append("           AND  a.part_id = x.part_id                		");
		query.append("           AND  a.part_grade = x.part_grade)              ");
		query.append("       ,(SELECT unit_price     							");
		query.append("         FROM   TAPTSTOCK a     							");
		query.append("         WHERE  a.comp_no =  x.comp_no     				");
		query.append("           AND  a.wcode_id = x.wcode_id     				");
		query.append("           AND  a.part_id = x.part_id     				");
		query.append("           AND  a.part_grade = x.part_grade) * issue_qty  ");
		query.append("FROM   TAPTEMGISSLIST x                      				");
		query.append("WHERE  ptemgisslist_id = ?                 				");
		query.append("  AND  comp_no = ?                     					");
		query.append("  AND  ptemg_task_status = ?                     	    	");

		
		Object[] objects = new Object[] {
				wopartId,
				lovEmgPartListDTO.getWkorId(),
				lovEmgPartListDTO.getPtemgisslistId(),
				user.getCompNo(),
				"W"
    	};
		
    	this.getJdbcTemplate().update(query.toString(), objects);
	}
	
	private String getWhere(LovEmgPartListDTO lovEmgPartListDTO, User loginUser)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("AND ptemgiss_status = 'C'");
        query.append("AND ptemg_task_status = 'W'");
        
        query.getAndDateQuery("issue_date", lovEmgPartListDTO.getIssueDateFrom(), lovEmgPartListDTO.getIssueDateTo());
        query.getCodeLikeQuery("x.ptemgiss_status", "dbo.SFACODE_TO_DESC(x.ptemgiss_status,'PTEMGISS_STATUS','SYS','','"+loginUser.getLangId()+"')", lovEmgPartListDTO.getPtemgissStatus(), lovEmgPartListDTO.getPtemgissStatusDesc());
        query.getCodeLikeQuery("x.issue_dept", "(SELECT a.description FROM TADEPT a WHERE a.dpet_id = x.issue_dept) ", lovEmgPartListDTO.getIssueDept(), lovEmgPartListDTO.getIssueDeptDesc());
        query.getCodeLikeQuery("x.ptemg_task_status", "dbo.SFACODE_TO_DESC(x.ptemg_task_status,'PTEMG_TASK_STATUS','SYS','','"+loginUser.getLangId()+"')", lovEmgPartListDTO.getPtemgTaskStatus(), lovEmgPartListDTO.getPtemgTaskStatusDesc());
        query.getAndNumKeyQuery("x.ptemgisslist_id", lovEmgPartListDTO.getFilterPtemgisslistId());
        query.getLikeQuery("y.full_desc", lovEmgPartListDTO.getPartDesc());
        query.getCodeLikeQuery("x.rec_by", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.rec_by)", lovEmgPartListDTO.getRecBy(), lovEmgPartListDTO.getRecByName());
        
        return query.toString();
    }

	public int updateEmgPart(LovEmgPartListDTO lovEmgPartListDTO, String wopartId, User user) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("UPDATE TAPTEMGISSLIST SET            			");
		query.append("       ptemg_task_status      = ?,         	");
		query.append("       wopart_id      		= ?,         	");
		query.append("       wkor_id          		= ?     		");
		query.append("WHERE  comp_no      			= ?         	");
		query.append("  AND  ptemgisslist_id       	= ?         	");

    	
    	Object[] objects = new Object[] {
    			"C",
    			wopartId,
    			lovEmgPartListDTO.getWkorId(),
    			user.getCompNo(),
    			lovEmgPartListDTO.getPtemgisslistId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

}