package dream.rcm.system.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.rcm.system.dao.RcmSysListDAO;
import dream.rcm.system.dto.RcmSysCommonDTO;

/**
 * 사원 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="rcmSysListDAOTarget"
 * @spring.txbn id="rcmSysListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmSysListDAOOraImpl extends BaseJdbcDaoSupportOra implements RcmSysListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmSysCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(RcmSysCommonDTO rcmSysCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck,	");
        query.append("       x.rcmlist_no                           rcmListNo,  ");
        query.append("       x.description                          description,"); 
        query.append("       SFACODE_TO_DESC(x.rcmlist_status, 'RCMLIST_STATUS', 'SYS', x.comp_no,'"+user.getLangId()+"') rcmListStatus,");
        query.append("       x.reg_date                             regDate,    "); 
        query.append("		 (SELECT full_desc									");
        query.append("		  FROM 	 TAEQCTG									");
        query.append("		  WHERE  comp_no = x.comp_no						");
        query.append("		  AND 	 eqctg_id = x.eqctg_id)			eqCtgDesc,	");
        query.append("       x.remark                               remark,     ");
        query.append("       x.rcmlist_id                           rcmListId  	");
        query.append("FROM   TARCMLIST x                                        ");
        query.append("WHERE  1=1                                                "); 
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(rcmSysCommonDTO, user));
        query.append("ORDER by rcmlist_id                                       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmSysCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(RcmSysCommonDTO rcmSysCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(rcmSysCommonDTO.getRcmListId()))
        {
            query.getAndQuery("x.rcmlist_id", rcmSysCommonDTO.getRcmListId());
            return query.toString();
        }
        
        // System 분석명 
        query.getLikeQuery("x.description", rcmSysCommonDTO.getFilterRcmDesc());
        // 등록일자
        query.getAndDateQuery("x.reg_date", rcmSysCommonDTO.getFilterStartDate(), rcmSysCommonDTO.getFilterEndDate());
        
        return query.toString();
    }

    /**
     * 삭제
     * @author ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param empId
     * @return
     */
    public int deleteList(String compNo, String Id)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TARCMLIST                           ");
        query.append("WHERE  comp_no  	= ?                      ");
        query.append("  AND  rcmlist_id	= ?                      ");

        Object[] objects = new Object[] {   
                compNo,
                Id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}