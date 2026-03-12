package enhance.kac.bd.safety.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.bd.safety.dao.KacBdSafetyListDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;

/**
 * 안전컨설팅 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacBdSafetyListDAOTarget"
 * @spring.txbn id="kacBdSafetyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdSafetyListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdSafetyListDAO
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
    public List findSafetyList(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        query.append("SELECT                                                                             ");
        query.append("        ''                                       isDelCheck                        ");
        query.append("       ,''                                       seqNo                             ");
        query.append("       ,x.safeconslt_id                          safeConsltId                      ");
        query.append("       ,x.safeconslt_id                          safeConsltNo                      ");
        query.append("       ,x.description                            description                       ");
        query.append("       ,x.start_date                             startDate                         ");
        query.append("       ,x.start_time                             startTime                         ");
        query.append("       ,x.end_date                               endDate                           ");
        query.append("       ,x.end_time                               endTime                           ");
        query.append("       ,x.remark                                 remark                            ");
        query.append("FROM    TASAFECONSLT x                                                             ");
        query.append("WHERE  1=1    ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(kacBdSafetyCommonDTO, user)); 
      
        query.getOrderByQuery("x.safeconslt_id", kacBdSafetyCommonDTO.getOrderBy(), kacBdSafetyCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacBdSafetyCommonDTO.getIsLoadMaxCount(),kacBdSafetyCommonDTO.getFirstRow()));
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
    	
    	query.append("DELETE FROM TASAFECONSLT		  	           ");
    	query.append("WHERE  comp_no             =  '"+compNo+"'   ");
    	query.append("  AND  safeconslt_id       =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteUsr(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TASAFECONSLTUSR                       ");
        query.append("WHERE  comp_no             =  '"+compNo+"'        ");
        query.append("  AND  safeconslt_id       = '"+id+"'             ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
        
    }
    
    
    
    /**
     * Filter 조건
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        //safeconslt_id
        query.getAndQuery("x.safeconslt_id", kacBdSafetyCommonDTO.getSafeConsltId());
        //제목
        query.getLikeQuery("x.description", kacBdSafetyCommonDTO.getFilterDescription());
        //부서
        query.getCodeLikeQuery("x.dept_id", "(SELECT z.description FROM TADEPT z WHERE x.dept_id=z.dept_id)", kacBdSafetyCommonDTO.getFilterDeptId(), kacBdSafetyCommonDTO.getFilterDeptName());
        //수행자
        
        if((!"".equals(kacBdSafetyCommonDTO.getFilterAttempName())&&kacBdSafetyCommonDTO.getFilterAttempName()!=null)||(!"".equals(kacBdSafetyCommonDTO.getFilterAttempId())&&kacBdSafetyCommonDTO.getFilterAttempId()!=null))
        {
            if(!"".equals(kacBdSafetyCommonDTO.getFilterAttempId())&&kacBdSafetyCommonDTO.getFilterAttempId()!=null)
            {
                query.append("AND EXISTS (SELECT y.safeconslt_id FROM TASAFECONSLTUSR y                                  ");
                query.append("                        WHERE x.safeconslt_id=y.safeconslt_id                              ");
                query.append("                        AND y.comp_no    = '"+kacBdSafetyCommonDTO.getCompNo()+"'          ");
                query.append("                        AND y.attemp_id  = '"+kacBdSafetyCommonDTO.getFilterAttempId()+"') ");
                
            }
            else
            {
                query.append("AND EXISTS (SELECT y.safeconslt_id FROM TASAFECONSLTUSR y                                      ");
                query.append("                        WHERE x.safeconslt_id=y.safeconslt_id                                  ");
                query.append("                        AND   y.comp_no    = '"+kacBdSafetyCommonDTO.getCompNo()+"'            ");
                query.append("                        AND   y.attemp_id IN (SELECT a.emp_id                                    ");
                query.append("                                              FROM TAEMP a  ");
                query.append("                                              WHERE   a.comp_no    = '"+kacBdSafetyCommonDTO.getCompNo()+"'                  ");
                query.append("                                              AND     a.emp_name LIKE '%"+kacBdSafetyCommonDTO.getFilterAttempName()+"%'   ))");
            }
        }
        
        //일자
        query.getAndDateQuery("x.start_date", kacBdSafetyCommonDTO.getFilterStartDate(), kacBdSafetyCommonDTO.getFilterEndDate());
        
        return query.toString();
    }

    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = kacBdSafetyCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      count(1)                                ");
        query.append("FROM   TASAFECONSLT x                                 ");
        query.append("WHERE  1 = 1                                      ");
        query.getAndQuery("x.comp_no", kacBdSafetyCommonDTO.getCompNo());
        query.getAndQuery("x.safeconslt_id", kacBdSafetyCommonDTO.getSafeConsltId());

        query.append(this.getWhere(kacBdSafetyCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
   
}