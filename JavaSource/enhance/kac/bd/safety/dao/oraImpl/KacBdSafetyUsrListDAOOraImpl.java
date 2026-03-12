package enhance.kac.bd.safety.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.bd.safety.dao.KacBdSafetyUsrListDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;

/**
 * 수행자 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacBdSafetyUsrListDAOTarget"
 * @spring.txbn id="kacBdSafetyUsrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdSafetyUsrListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdSafetyUsrListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyCommonDTO
     * @return List
     */
    public List findSafetyList(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        query.append("SELECT                                                                             ");
        query.append("        ''                                       isDelCheck                        ");
        query.append("       ,''                                       seqNo                             ");
        query.append("       ,x.safeconslt_id                          safeConsltId                      ");
        query.append("       ,x.safeconsltusr_id                       safeConsltUsrId                   ");
        query.append("       ,x.attemp_id                              attempId                          ");
        query.append("       ,(SELECT a.emp_name                                                         ");
        query.append("         FROM TAEMP a                                                              ");
        query.append("         WHERE x.comp_no=a.comp_no                                                 ");
        query.append("         AND   x.attemp_id=a.emp_id)             attempDesc                        ");
        query.append("       ,(SELECT a.description                                                      ");
        query.append("         FROM TADEPT a                                                             ");
        query.append("         WHERE a.dept_id=(SELECT b.dept_id                                         ");
        query.append("                          FROM TAEMP b                                             ");
        query.append("                          WHERE b.emp_id=x.attemp_id)) deptName                    ");
        query.append("       ,x.remark                                 remark                            ");
        query.append("FROM   TASAFECONSLTUSR x                   ");
        query.append("WHERE  1=1                        ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.safeconslt_id", kacBdSafetyUsrCommonDTO.getSafeConsltId());
        query.getAndQuery("x.safeconsltusr_id", kacBdSafetyUsrCommonDTO.getSafeConsltUsrId());
        
      
        query.getOrderByQuery("x.safeconsltusr_id", kacBdSafetyUsrCommonDTO.getOrderBy(), kacBdSafetyUsrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacBdSafetyUsrCommonDTO.getIsLoadMaxCount(),kacBdSafetyUsrCommonDTO.getFirstRow()));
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
    public int deleteBd(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TASAFECONSLTUSR		  	              ");
    	query.append("WHERE  comp_no                =  '"+compNo+"'		  ");
    	query.append("  AND  safeconsltUsr_id       =  '"+id+"'           ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    

    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrCommonDTO
     * @param user
     * @return
     */
    public String  findTotalCount(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = kacBdSafetyUsrCommonDTO.getCompNo();
        
        query.append("SELECT                                                 ");
        query.append("      count(1)                                         ");
        query.append("FROM   TASAFECONSLTUSR x                               ");
        query.append("WHERE  1 = 1                                           ");
        query.getAndQuery("x.comp_no", kacBdSafetyUsrCommonDTO.getCompNo());
        query.getAndQuery("x.safeconslt_id", kacBdSafetyUsrCommonDTO.getSafeConsltId());

        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
   
    
}