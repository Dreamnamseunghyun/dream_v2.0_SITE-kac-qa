package dream.mgr.usrdata.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.usrdata.dao.McDataSelectPopupDAO;
import dream.mgr.usrdata.dto.McDataSelectCommonDTO;
import dream.mgr.usrdata.dto.McDataSelectDetailDTO;


/**
 * 메뉴 - 목록 dao
 * @author  kim21017
 * @version $Id: McDataSelectListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="mcDataSelectPopupDAOTarget"
 * @spring.txbn id="mcDataSelectPopupDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class McDataSelectPopupDAOOraImpl extends BaseJdbcDaoSupportOra implements McDataSelectPopupDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: McDataSelectListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param mcDataSelectCommonDTO
     * @return List
     */
    public List findList(McDataSelectCommonDTO mcDataSelectCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append(mcDataSelectCommonDTO.getScript());
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	public void makeLogForScript(McDataSelectCommonDTO mcDataSelectCommonDTO,McDataSelectDetailDTO detailDTO, String errMsg) 
	{
		
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUSRDATALOG(                                      			");
		query.append("   comp_no,     usrdatalog_id,   usrdata_id,    dept_id,    			");
		query.append("   cre_id,      cre_date,       script,       rtn_value           	");
		query.append(")VALUES(                                                    			");
		query.append("   ?,          SQAUSRDATALOG_ID.nextval,      ?,            ?,       	");
		query.append("   ?,          to_char(sysdate,'yyyymmdd'),  ?,            ?			");
		query.append(")                                                            			");

    	
    	Object[] objects = new Object[] {
    			detailDTO.getCompNo(),
    			detailDTO.getUsrrptId(),
    			detailDTO.getCreDept(),
    			detailDTO.getCreBy(),
    			mcDataSelectCommonDTO.getScript(),
    			errMsg
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
}