package dream.invt.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.invt.list.dao.InvtListDAO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * dao
 * @author  kim21017
 * @version $Id: InvtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtListDAOTarget"
 * @spring.txbn id="invtListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtListDAOSqlImpl extends BaseJdbcDaoSupportSql implements InvtListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT													");
        query.append("       '' seqNo											");
        query.append("       ,'' isDelCheck										");
        query.append("       ,invtlist_no invtlistNo							");
        query.append("       ,x.description										");
        query.append("       ,invt_categ invtCateg								");
        query.append("       ,dbo.SFACODE_TO_DESC(invt_categ,'INVT_CATEG','SYS','','"+user.getLangId()+"') invtCategDesc	");
        query.append("       ,invt_Type invtTypeId								");
        query.append("       ,dbo.SFACODE_TO_DESC(invt_Type,'INVT_TYPE','SYS','','"+user.getLangId()+"') invtTypeDesc	");
        query.append("       ,(SELECT full_desc                                 ");
        query.append("         FROM   TAEQCTG                                   ");
        query.append("         WHERE  comp_no = x.comp_no                       ");
        query.append("           AND  eqctg_id = x.eqctg_id) eqCtgDesc			");
        query.append("       ,(SELECT full_desc                                 ");
        query.append("          FROM  TAEQLOC                                   ");
        query.append("          WHERE comp_no = x.comp_no                       ");
        query.append("            AND eqloc_id = x.eqloc_id) eqLocDesc			");
        query.append("       ,x.eqloc_id eqlocId								");
        query.append("       ,x.eqctg_id eqctgId								");
        query.append("       ,x.equip_id equipId								");
        query.append("       ,y.description equipDesc							");
        query.append("       ,x.dept_id deptId									");
        query.append("       ,(SELECT a.description								");
        query.append("         FROM   TADEPT a									");
        query.append("         WHERE  a.dept_id = x.dept_id) deptDesc			");
        query.append("       ,emp_id empId										");
        query.append("       ,(SELECT a.emp_name								");
        query.append("         FROM   TAEMP a									");
        query.append("         WHERE  a.emp_id = x.emp_id) empDesc				");
        query.append("       ,plan_amt planAmt									");
        query.append("       ,plan_sdate planSdate								");
        query.append("       ,plan_edate planEdate								");
        query.append("       ,dbo.SFACODE_TO_DESC(invtlist_status,'INVTLIST_STATUS','SYS','','"+user.getLangId()+"') invtStatusDesc	");
        query.append("       ,invtlist_id invtlistId							");
        query.append("       ,end_date endDate									");
        query.append("       ,x.remark            								");
        query.append("FROM   TAINVTLIST x LEFT OUTER JOIN TAEQUIPMENT y 				");
        query.append("                  ON x.equip_id = y.equip_id				");
        query.append("WHERE  1=1               									");
        query.append(this.getWhere(invtCommonDTO, user));
        query.append("ORDER by x.invtlist_id desc								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String  findTotalCount(InvtCommonDTO invtCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = invtCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAINVTLIST x LEFT OUTER JOIN TAEQUIPMENT y         ");
        query.append("                  ON x.equip_id = y.equip_id              ");
        query.append("WHERE  1 = 1                                              ");
        query.append(this.getWhere(invtCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: InvtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(InvtCommonDTO invtCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        if (!"".equals(invtCommonDTO.getInvtlistId()))
        {
        	query.getAndNumKeyQuery("x.invtlist_id", invtCommonDTO.getInvtlistId());
            return query.toString();
        }

        query.getLikeQuery("x.description", invtCommonDTO.getDescription());
        query.getCodeLikeQuery("x.invtlist_status", "SFACODE_TO_DESC(invtlist_status,'INVTLIST_STATUS','SYS','','"+user.getLangId()+"')", invtCommonDTO.getInvtlistStatus(), invtCommonDTO.getInvtlistStatusDesc());
        query.getCodeLikeQuery("x.dept_id", "(SELECT a.description FROM TADEPT a WHERE a.dept_id = x.dept_id)",invtCommonDTO.getDeptId(), invtCommonDTO.getDeptDesc());
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.emp_id)",invtCommonDTO.getEmpId(), invtCommonDTO.getEmpDesc());
        query.getCodeLikeQuery("x.invt_categ", "dbo.SFACODE_TO_DESC(invt_categ,'INVT_CATEG','SYS','','"+user.getLangId()+"')",invtCommonDTO.getInvtCateg(), invtCommonDTO.getInvtCategDesc());
        query.getEqLocLevelQuery("x.eqloc_id", invtCommonDTO.getEqlocId(), invtCommonDTO.getEqlocDesc(), user.getCompNo());
        query.getEqCtgLevelQuery("x.eqctg_id", invtCommonDTO.getEqctgId(), invtCommonDTO.getEqctgDesc(), user.getCompNo());
        query.getCodeLikeQuery("x.equip_id", "y.description", invtCommonDTO.getEquipId(), invtCommonDTO.getEquipDesc());
        query.getLikeQuery("(SELECT a.description FROM TAINVTPRCTP a WHERE a.invtprctp_id = x.invtprctp_id)", invtCommonDTO.getInvtprctpDesc());

        return query.toString();
    }

	@Override
	public int deletePhase(String invtlist_id, User loginUser) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAINVTPHASE                                            ");
        query.append("WHERE  comp_no  = ?                                       	");
        query.append("  AND  invtlist_id  = ?                                       ");      
        
        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                invtlist_id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public int deleteInvtList(String invtlist_id, User loginUser) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAINVTLIST                                             ");
        query.append("WHERE  comp_no  = ?                                       	");
        query.append("  AND  invtlist_id  = ?                                       ");      
        
        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                invtlist_id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
	}
  
}