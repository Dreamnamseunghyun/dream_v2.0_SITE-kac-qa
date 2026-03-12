package dream.part.iss.emg.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.iss.emg.dao.MaPtIssEmgListDAO;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;

/**
 * 자재출고확정 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtIssEmgListDAOTarget"
 * @spring.txbn id="maPtIssEmgListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtIssEmgListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtIssEmgListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgCommonDTO
     * @return List
     */
    public List findPtIssEmgList(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtIssEmgCommonDTO.getCompNo();
        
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
        query.append("        ,SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc     		");
        query.append("        ,x.issue_qty issueQty     												");
        query.append("        ,(SELECT emp_name     													");
        query.append("          FROM   TAEMP a     														");
        query.append("          WHERE  a.emp_id = rec_by) recByName     								");
        query.append("        ,ptemgiss_status ptemgissStatus     										");
        query.append("        ,SFACODE_TO_DESC(x.ptemgiss_status,'PTEMGISS_STATUS','SYS','','"+user.getLangId()+"') ptemgissStatusDesc     ");
        query.append("        ,ptemg_task_status ptemgTaskStatus     									");
        query.append("        ,SFACODE_TO_DESC(x.ptemg_task_status,'PTEMG_TASK_STATUS','SYS','','"+user.getLangId()+"') ptemgTaskStatusDesc     ");
        query.append("        ,(SELECT a.wo_no     														");
        query.append("          FROM   TAWORKORDER a     												");
        query.append("          WHERE  a.wkor_id = x.wkor_id) woNo     									");
        query.append("        ,(SELECT a.description     												");
        query.append("          FROM   TAWORKORDER a     												");
        query.append("          WHERE  a.wkor_id = x.wkor_id) woDesc     								");
        query.append("        ,x.remark     															");
        query.append("FROM TAPTEMGISSLIST x, TAPARTS y     												");
        query.append("WHERE x.part_id = y.part_id     													");
        query.append(this.getWhere(maPtIssEmgCommonDTO, user));
        
        
        query.getOrderByQuery("ptemgisslist_id DESC", maPtIssEmgCommonDTO.getOrderBy(), maPtIssEmgCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPtIssEmgCommonDTO.getIsLoadMaxCount(),maPtIssEmgCommonDTO.getFirstRow()));
    }
    
    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtIssEmgCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM TAPTEMGISSLIST x, TAPARTS y                      ");
        query.append("WHERE x.part_id = y.part_id                           ");
        query.append(this.getWhere(maPtIssEmgCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
      
        if (!"".equals(maPtIssEmgCommonDTO.getPtemgisslistId()))
        {
            query.getAndQuery("x.ptemgisslist_id", maPtIssEmgCommonDTO.getPtemgisslistId());
            return query.toString();
        }
        
        query.getAndDateQuery("issue_date", maPtIssEmgCommonDTO.getIssueDateFrom(), maPtIssEmgCommonDTO.getIssueDateTo());
        query.getCodeLikeQuery("x.ptemgiss_status", "SFACODE_TO_DESC(x.ptemgiss_status,'PTEMGISS_STATUS','SYS','','"+user.getLangId()+"')", maPtIssEmgCommonDTO.getPtemgissStatus(), maPtIssEmgCommonDTO.getPtemgissStatusDesc());
        query.getCodeLikeQuery("x.issue_dept", "(SELECT a.description FROM TADEPT a WHERE a.dpet_id = x.issue_dept) ", maPtIssEmgCommonDTO.getIssueDept(), maPtIssEmgCommonDTO.getIssueDeptDesc());
        query.getCodeLikeQuery("x.ptemg_task_status", "SFACODE_TO_DESC(x.ptemg_task_status,'PTEMG_TASK_STATUS','SYS','','"+user.getLangId()+"')", maPtIssEmgCommonDTO.getPtemgTaskStatus(), maPtIssEmgCommonDTO.getPtemgTaskStatusDesc());
        query.getAndNumKeyQuery("x.ptemgisslist_id", maPtIssEmgCommonDTO.getFilterPtemgisslistId());
        query.getLikeQuery("y.full_desc", maPtIssEmgCommonDTO.getPartDesc());
        query.getCodeLikeQuery("x.rec_by", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.rec_by)", maPtIssEmgCommonDTO.getRecBy(), maPtIssEmgCommonDTO.getRecByName());
        
        return query.toString();
    }

    public int deletePtIssEmg(String ptemgisslist_id)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAPTEMGISSLIST                 	 ");
        query.append("WHERE ptemgisslist_id = '"+ptemgisslist_id+"'  ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
}