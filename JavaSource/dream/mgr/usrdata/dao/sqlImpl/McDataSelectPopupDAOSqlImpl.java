package dream.mgr.usrdata.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class McDataSelectPopupDAOSqlImpl extends BaseJdbcDaoSupportSql implements McDataSelectPopupDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append(mcDataSelectCommonDTO.getScript());
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	@Override
	public void makeLogForScript(McDataSelectCommonDTO mcDataSelectCommonDTO, McDataSelectDetailDTO detailDTO,String errMsg) {
		// TODO Auto-generated method stub
		
	}
}