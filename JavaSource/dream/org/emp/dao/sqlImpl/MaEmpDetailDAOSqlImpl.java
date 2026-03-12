package dream.org.emp.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.org.emp.dao.MaEmpDetailDAO;
import dream.org.emp.dto.MaEmpDetailDTO;

/**
 * 사원 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maEmpDetailDAOTarget"
 * @spring.txbn id="maEmpDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEmpDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEmpDetailDAO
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
    public MaEmpDetailDTO findDetail(User user, String empId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT								                    ");
        query.append("       x.comp_no                               compNo,	");
        query.append("       x.emp_id		                         empId,	    ");
        query.append("       x.emp_no		                         empNo,	    ");
        query.append("       x.dept_id                               deptId,	");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)      deptDesc,  ");
        query.append("       x.emp_name	                             empName,   ");
        query.append("       x.wkctr_id	                             wkCtrId,   ");
        query.append("		 (SELECT description								");
        query.append("		  FROM TAWKCTR										");
        query.append("		  WHERE comp_no = x.comp_no							");
        query.append("		  AND wkctr_id = x.wkctr_id) 			 wkCtrDesc,	");
        query.append("       x.grade   	                             grade,	    ");
        query.append("       x.m_phone                               mphone,	");
        query.append("       x.e_mail  	                             email,     ");
        query.append("       x.join_date                             joinDate,  ");
        query.append("       x.retire_date 	                         retireDate,");
        query.append("       x.is_join                               isJoin,	");
        query.append("       dbo.SFACODE_TO_DESC(x.is_join, 'IS_JOIN', 'SYS', x.comp_no,'"+user.getLangId()+"') isJoinDesc, ");
        query.append("		 x.plant          						 plantId,	");
        query.append("		 dbo.SFAPLANTTODESC(x.comp_no, x.plant) plantDesc  ");
        query.append("FROM   TAEMP x						                    ");
        query.append("WHERE  x.comp_no = '"+user.getCompNo()+"'	");
        query.append("  AND  x.emp_id  = '"+empId+"'	");
    
        MaEmpDetailDTO maEmpDetailDTO = 
        		(MaEmpDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEmpDetailDTO()));
        
        return maEmpDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public int insertDetail(MaEmpDetailDTO maEmpDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEMP(					                    ");
    	query.append("   comp_no,   emp_id,     emp_no,      dept_id,	        ");
    	query.append("	 emp_name,  grade,		m_phone,     e_mail,            ");
    	query.append("	 join_date, retire_date,is_join,	 plant,             ");
    	query.append("	 wkctr_id									            ");
    	query.append(")VALUES(							                        ");
    	query.append("	 ?,			?,			?,	         ?,                 ");
    	query.append("	 ?,			?,			?,	         ?,                 ");
    	query.append("	 ?,			?,           ?,          ?,                 ");
    	query.append("	 ?										                ");
    	query.append(")													        ");
    	
    	Object[] objects = new Object[] {
    			maEmpDetailDTO.getCompNo(),
    			maEmpDetailDTO.getEmpId(),
    			maEmpDetailDTO.getEmpNo(),
    			maEmpDetailDTO.getDeptId(),
    			maEmpDetailDTO.getEmpName(),
    			maEmpDetailDTO.getGrade(),
    			maEmpDetailDTO.getMphone(),
    			maEmpDetailDTO.getEmail(),
    			maEmpDetailDTO.getJoinDate(),
    			maEmpDetailDTO.getRetireDate(),
    			maEmpDetailDTO.getIsJoin(),
    			maEmpDetailDTO.getPlantId(),
    			maEmpDetailDTO.getWkCtrId()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public int insertWrkspcDetail(MaEmpDetailDTO maEmpDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAEMPWRKSPC(                                          ");
        query.append("      comp_no             ,empwrkspc_id           ,emp_id         ");
        query.append("      ,wrkspc_type        ,wrkspc_grade           ,eqctg_id       ");
        query.append("      ,career_num)                                                ");
        query.append("SELECT ?  ,sqaempwrkspc_id.NEXTVAL    ,?  ,cdsysd_no  ,5  ,?  ,?  ");
        query.append("FROM TACDSYSD                                                     ");
        query.append("WHERE list_type='WRKSPC_TYPE'                                     ");

        Object[] objects = new Object[] {
                maEmpDetailDTO.getCompNo()
                ,maEmpDetailDTO.getEmpId()
                ,null  //eqctg_id
                ,null  //경력 
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public int updateDetail(MaEmpDetailDTO maEmpDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEMP SET	        ");
    	query.append("	     dept_id	  = ?,	");
    	query.append("	     emp_name	  = ?,	");
    	query.append("	     grade	      = ?,	");
    	query.append("	     m_phone	  = ?,	");
    	query.append("	     e_mail	      = ?,	");
    	query.append("	     join_date	  = ?,	");
    	query.append("	     retire_date  = ?,	");
    	query.append("	     plant   	  = ?,  ");
    	query.append("	     is_join	  = ?,  ");
    	query.append("	     wkctr_id	  = ?   ");
    	query.append("WHERE  comp_no      = ?	");
    	query.append("  AND  emp_id       = ?	");
    	
    	Object[] objects = new Object[] {
    			maEmpDetailDTO.getDeptId(),
    			maEmpDetailDTO.getEmpName(),
    			maEmpDetailDTO.getGrade(),
    			maEmpDetailDTO.getMphone(),
    			maEmpDetailDTO.getEmail(),
    			maEmpDetailDTO.getJoinDate(),
    			maEmpDetailDTO.getRetireDate(),
    			maEmpDetailDTO.getPlantId(),
    			maEmpDetailDTO.getIsJoin(),
    			maEmpDetailDTO.getWkCtrId(),
    			maEmpDetailDTO.getCompNo(),
    			maEmpDetailDTO.getEmpId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * valid empId
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public String validEmpNo(MaEmpDetailDTO maEmpDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)                        ");
        query.append("FROM   TAEMP x                         ");
        query.append("WHERE  x.comp_no = '" + maEmpDetailDTO.getCompNo() + "'");
        query.append("  AND  UPPER(x.emp_no)  = UPPER('" + maEmpDetailDTO.getEmpNo() + "')");
     
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }
}