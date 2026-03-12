package dream.part.iss.emg.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.part.iss.emg.dao.MaPtIssEmgDetailDAO;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;
import dream.part.iss.emg.dto.MaPtIssEmgDetailDTO;

/**
 * 긴급출고 - 상세 dao
 * 
 * @author ssong
 * @version $Id: MaPtIssEmgDetailDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 * @spring.bean id="maPtIssEmgDetailDAOTarget"
 * @spring.txbn id="maPtIssEmgDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtIssEmgDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtIssEmgDetailDAO
{
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgCommonDTO
     * @return
     */
    public MaPtIssEmgDetailDTO findDetail(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																				");
        query.append("        '' seqNo     																	");
        query.append("        ,'' isDelCheck     															");
        query.append("        ,ptemgisslist_id ptemgisslistId     											");
        query.append("        ,(SELECT a.description     													");
        query.append("          FROM   TADEPT a     														");
        query.append("          WHERE  a.dept_id = x.issue_dept) issueDeptDesc    							");
        query.append("        ,ptiss_type ptissType                              							");
        query.append("        ,issue_dept issueDept                              							");
        query.append("        ,issue_by issueBy                                  							");
        query.append("        ,(SELECT emp_name     														");
        query.append("          FROM   TAEMP a     															");
        query.append("          WHERE  a.emp_id = issue_by) issueByName     									");
//        query.getDate("issue_date", "issueDate,");
        query.append("        ,issue_date issueDate     													");
        query.append("        ,y.part_no partNo     														");
        query.append("        ,y.part_id partId     														");
        query.append("        ,x.wcode_id wcodeId															");
        query.append("        ,(SELECT wname     															");
        query.append("          FROM   TAWAREHOUSE a     													");
        query.append("          WHERE  a.wcode_id = x.wcode_id) wname     									");
        query.append("        ,y.full_desc partDesc     													");
        query.append("        ,x.part_grade partGrade     													");
        query.append("        ,SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc     			");
        query.append("        ,x.issue_qty issueQty     													");
        query.append("        ,x.rec_by recBy     													        ");
        query.append("        ,(SELECT emp_name     														");
        query.append("          FROM   TAEMP a     															");
        query.append("          WHERE  a.emp_id = rec_by) recByName     									");
        query.append("        ,ptemgiss_status ptemgissStatus     											");
        query.append("        ,SFACODE_TO_DESC(x.ptemgiss_status,'PTEMGISS_STATUS','SYS','','"+user.getLangId()+"') ptemgissStatusDesc		");
        query.append("        ,ptemg_task_status ptemgTaskStatus     										");
        query.append("        ,SFACODE_TO_DESC(x.ptemg_task_status,'PTEMG_TASK_STATUS','SYS','','"+user.getLangId()+"') ptemgTaskStatusDesc  ");
        query.append("        ,(SELECT a.wo_no     															");
        query.append("          FROM   TAWORKORDER a     													");
        query.append("          WHERE  a.wkor_id = x.wkor_id) woNo     										");
        query.append("        ,(SELECT a.description     ");
        query.append("          FROM   TAWORKORDER a     ");
        query.append("          WHERE a.wkor_id = x.wkor_id) woDesc     ");
        query.append("        ,x.remark     ");
        query.append("FROM TAPTEMGISSLIST x, TAPARTS y     ");
        query.append("WHERE x.part_id = y.part_id     ");
        query.append("  AND ptemgisslist_id = ?");
        query.append("ORDER BY ptemgisslist_id DESC                          ");
    
        Object[] objects  = new Object[] {
        		maPtIssEmgCommonDTO.getPtemgisslistId()
        };
        
        MaPtIssEmgDetailDTO maPtIssEmgDetailDTO = 
        		(MaPtIssEmgDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaPtIssEmgDetailDTO()));
        
        return maPtIssEmgDetailDTO;
    }
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailDTO
     * @return
     */
    public int insertPtIssEmgList(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TAPTEMGISSLIST                           		");
        query.append("  (comp_no,       	ptemgisslist_id,                    ");
        query.append("   ptemgiss_status,   ptiss_type,                         ");
        query.append("   ptemg_task_status, wopart_id,                          ");
        query.append("   wkor_id,    		wcode_id,                           ");
        query.append("   issue_date,     	issue_dept,                         ");
        query.append("   issue_by,     		rec_by,                             ");
        query.append("   part_id,    		part_grade,                         ");
        query.append("   issue_qty,        	remark                              ");
        query.append("  )   VALUES                                              ");
        query.append("  (?,             	?,             						");
        query.append("   ?,             	?,                                  ");
        query.append("   ?,             	?,             						");
        query.append("   ?,             	?,                        			");
        query.append("   ?,             	?,                   				");
        query.append("   ?,             	?,     								");
        query.append("   ?,             	?,     								");
        query.append("   ?,             	?                                   ");
        query.append("  )                                                    	");

        
        objects = new Object[] {
                loginUser.getCompNo(),
                maPtIssEmgDetailDTO.getPtemgisslistId(),
                maPtIssEmgDetailDTO.getPtemgissStatus(),
                "WOISS",
                "W",
                maPtIssEmgDetailDTO.getWopartId(),
                maPtIssEmgDetailDTO.getWkorId(),
                maPtIssEmgDetailDTO.getWcodeId(),
                maPtIssEmgDetailDTO.getIssueDate(),
                maPtIssEmgDetailDTO.getIssueDept(),
                maPtIssEmgDetailDTO.getIssueBy(),
                maPtIssEmgDetailDTO.getRecBy(),
                maPtIssEmgDetailDTO.getPartId(),
                maPtIssEmgDetailDTO.getPartGrade(),
                maPtIssEmgDetailDTO.getIssueQty(),
                maPtIssEmgDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updatePtIssEmgList(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAPTEMGISSLIST SET                        		");
        query.append("  issue_date                	= ?,       				");
        query.append("  part_id              		= ?,                   	");
        query.append("  wcode_id                	= ?,                   	");
        query.append("  part_grade                  = ?,                   	");
        query.append("  issue_qty                	= ?,                   	");
        query.append("  rec_by                  	= ?,                   	");
        query.append("  remark                      = ?                   	");
        query.append("WHERE ptemgisslist_id         = ?          			");

        
        Object[] objects = new Object[] {
        		maPtIssEmgDetailDTO.getIssueDate(),
        		maPtIssEmgDetailDTO.getPartId(),
        		maPtIssEmgDetailDTO.getWcodeId(),
        		maPtIssEmgDetailDTO.getPartGrade(),
        		maPtIssEmgDetailDTO.getIssueQty(),
        		maPtIssEmgDetailDTO.getRecBy(),
        		maPtIssEmgDetailDTO.getRemark(),
        		maPtIssEmgDetailDTO.getPtemgisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

	public int issueComp(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO) {
		
		QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAPTEMGISSLIST SET                        	   ");
        query.append("  ptemgiss_status            	= ?                    ");
        query.append("WHERE ptemgisslist_id         = ?                    ");


        
        Object[] objects = new Object[] {
        		"C",
        		maPtIssEmgDetailDTO.getPtemgisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
	}

}