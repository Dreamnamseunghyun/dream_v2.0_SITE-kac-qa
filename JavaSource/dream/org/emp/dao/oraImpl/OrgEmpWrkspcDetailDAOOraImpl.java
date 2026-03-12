package dream.org.emp.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.org.emp.dao.OrgEmpWrkspcDetailDAO;
import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야 item 상세 dao
 * @author  hyosung
 * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 2015/12/04 08:10:27 hyosung Exp $
 * @since   1.0
 * @spring.bean id="orgEmpWrkspcDetailDAOTarget"
 * @spring.txbn id="orgEmpWrkspcDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class OrgEmpWrkspcDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements OrgEmpWrkspcDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcListDTO
     * @param maEmpCommonDTO
     * @return
     */
    public OrgEmpWrkspcDetailDTO findDetail(OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, MaEmpCommonDTO maEmpCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEmpCommonDTO.getCompNo();
        
        query.append("SELECT                                                                                    ");
        query.append("        x.comp_no                                                     compNo              ");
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
        query.getAndQuery("x.empwrkspc_id", orgEmpWrkspcListDTO.getEmpWrkspcId());
    
        OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO1 = 
        		(OrgEmpWrkspcDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new OrgEmpWrkspcDetailDTO()));
        
        return orgEmpWrkspcDetailDTO1;
    }
    /**
     * detail update
     * @author hyosung
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcDetailDTO
     * @param maEmpCommonDTO
     * @return
     */
    public int updateDetail(OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO, MaEmpCommonDTO maEmpCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEMPWRKSPC SET                    ");
    	query.append("         wrkspc_grade        =      ?     ");
    	query.append("WHERE 1=1                                 ");
    	query.append("AND      comp_no             =      ?     ");
    	query.append("AND      empwrkspc_id        =      ?     ");

    	
    	Object[] objects = new Object[] {
    	        orgEmpWrkspcDetailDTO.getWrkspcGrade()
    	        ,maEmpCommonDTO.getCompNo()
    	        ,orgEmpWrkspcDetailDTO.getEmpWrkspcId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    
    
}