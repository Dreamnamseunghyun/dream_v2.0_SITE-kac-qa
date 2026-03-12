package dream.mgr.usrcd.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.usrcd.dao.MaCdUsrCdListDAO;
import dream.mgr.usrcd.dto.MaCdUsrCommonDTO;

/**
 * 사용자코드관리 상세 목록
 * @author 
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="maCdUsrCdListDAOTarget"
 * @spring.txbn id="maCdUsrCdListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaCdUsrCdListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaCdUsrCdListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maCdUsrCommonDTO
     * @return 
     */
    public List findSheet(MaCdUsrCommonDTO maCdUsrCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT ''                                   seqNo,        ");
        query.append("       ''                                   isDelCheck,   ");
        query.append("       comp_no                              compNo,       ");
        query.append("       cdusrd_id                            cdUsrdId,     ");
        query.append("       cdusrm_id                            cdUsrmId,     ");
        query.append("       SFAIDTODESC(x.p_cdusrd_id, '', 'USR', x.comp_no) pcdUsrdDesc,  ");         
        query.append("       cdusrd_no                            cdUsrdNo,     ");
        query.append("       description,                                       ");
        query.append("       remark,                                            ");
        query.append("       ord_no                               ordNo,        ");
        query.append("       SFACODE_TO_DESC(x.is_use, 'IS_USE', 'SYS', x.comp_no,'"+user.getLangId()+"') isUseDesc  ");
        query.append("FROM   TACDUSRD x                                         ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(maCdUsrCommonDTO));
        query.append("ORDER BY ord_no                                           ");
                
        return getJdbcTemplate().queryForList(query.toString());
	}
	
    /**
     * 선택된 하위 데이터 삭제 
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maCdUsrCdGridDTO
     * @return
     */
    public int deleteCdUsrCdList(String compNo, String cdUsrdId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TACDUSRD                           ");
        query.append("WHERE  comp_no   = ?                      ");
        query.append("  AND  cdusrd_id = ?                      ");                   
        
        Object[] objects = new Object[] {   
                compNo,
                cdUsrdId
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    private String getWhere(MaCdUsrCommonDTO maCdUsrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.comp_no", maCdUsrCommonDTO.getCompNo());
    	query.getAndQuery("x.cdusrm_id", maCdUsrCommonDTO.getCdUsrmId());
    	if (!"".equals(maCdUsrCommonDTO.getCdUsrdId()))
        {
            query.getAndQuery("x.cdusrd_id", maCdUsrCommonDTO.getCdUsrdId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}