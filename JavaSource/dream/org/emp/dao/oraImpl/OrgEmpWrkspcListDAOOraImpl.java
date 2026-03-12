package dream.org.emp.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.org.emp.dao.OrgEmpWrkspcListDAO;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야 item 목록 dao
 * @author  hyosung
 * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
 * @since   1.0
 * @spring.bean id="orgEmpWrkspcListDAOTarget"
 * @spring.txbn id="orgEmpWrkspcListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class OrgEmpWrkspcListDAOOraImpl extends BaseJdbcDaoSupportOra implements OrgEmpWrkspcListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEmpCommonDTO
     * @param orgEmpWrkspcListDTO
     * @return List
     */
    public List findList(MaEmpCommonDTO maEmpCommonDTO,OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEmpCommonDTO.getCompNo();
 
        query.append("SELECT                                                                                    ");
        query.append("        ''  isDelCheck                                                                    ");
        query.append("       ,'' seqNo                                                                          ");
        query.append("       ,x.comp_no                                                     compNo              ");
        query.append("       ,x.empwrkspc_id                                                empwrkspcId         ");
        query.append("       ,x.emp_id                                                      empId               ");
        query.append("       ,x.wrkspc_type                                                 wrkspcType          ");
        query.append("       ,SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')    wrkspcTypeDesc      ");
        query.append("       ,x.wrkspc_grade                                                wrkpscGrade         ");
        query.append("       ,SFACODE_TO_DESC(x.wrkspc_grade,'WRKSPC_GRADE','SYS','','ko')  wrkspcGradeDesc     ");
        query.append("       ,x.eqctg_id                                                    eqctgId             ");
        query.append("       ,x.career_num                                                  careerNum           ");
        query.append("FROM TAEMPWRKSPC x                                                                        ");
        query.append("WHERE 1=1                                                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", maEmpCommonDTO.getEmpId());
        query.append(this.getWhere(maEmpCommonDTO,orgEmpWrkspcListDTO,user));
            
        
        query.getOrderByQuery("x.EMPWRKSPC_ID DESC", maEmpCommonDTO.getOrderBy(), maEmpCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(maEmpCommonDTO.getIsLoadMaxCount(), maEmpCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(MaEmpCommonDTO maEmpCommonDTO,OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEmpCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAEMPWRKSPC                                        ");
        query.append("WHERE  1 = 1                                              ");
        query.getAndQuery("comp_no", compNo);
        query.getAndQuery("emp_id", maEmpCommonDTO.getEmpId());
        query.append(this.getWhere(maEmpCommonDTO,orgEmpWrkspcListDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    
    /**
     * delete
     * @author hyosung
     * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteList(String deleteRow, String deleteRowsExt)
    {
    	QueryBuffer query = new QueryBuffer();

    	String empwrkspcId =deleteRow;
    	
    	query.append("DELETE FROM TAEMPWRKSPC						");
    	query.append("WHERE empwrkspc_id 	= '"+empwrkspcId+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEmpCommonDTO maEmpCommonDTO,OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	if (!"".equals(orgEmpWrkspcListDTO.getEmpWrkspcId()))
        {
            query.getAndQuery("empwrkspc_id", orgEmpWrkspcListDTO.getEmpWrkspcId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}
