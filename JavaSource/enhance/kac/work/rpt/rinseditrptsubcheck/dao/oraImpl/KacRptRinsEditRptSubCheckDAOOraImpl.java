package enhance.kac.work.rpt.rinseditrptsubcheck.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.work.rpt.rinseditrptsubcheck.dao.KacRptRinsEditRptSubCheckDAO;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacRptRinsEditRptSubCheckDAOTarget"
 * @spring.txbn id="kacRptRinsEditRptSubCheckDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacRptRinsEditRptSubCheckDAOOraImpl extends BaseJdbcDaoSupportOra implements KacRptRinsEditRptSubCheckDAO
{
	
	@Override
    public List find(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
                        
        
        query.append("SELECT ''                                                                   SEQNO                              ");
		query.append("       ,''                                                                  ISDELCHECK                         ");
		query.append("       ,y.check_point                                                       checkPoint                         ");
		query.append("       ,SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+kacRptRinsEditRptSubCheckDTO.getUserLang()+"')            checkTypeDesc                      ");
		query.append("       ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+kacRptRinsEditRptSubCheckDTO.getUserLang()+"')   pmPointRsltStatusDesc   ");
		query.append("       ,x.result_value                                                      resultValue                        ");
		query.append("       ,y.check_min                                                         checkMin                           ");
		query.append("       ,y.check_basis_val                                                   checkBasisVal                      ");
		query.append("       ,y.check_max                                                         checkMax                           ");
		query.append("       ,y.uom                                                               uom                                ");
		query.append("       ,x.remark                                                            remark                             ");
		query.append("       ,x.ZPMINSLIST_ID                                                    zpmlinslistId                             ");
		query.append("       ,y.pm_point_id                                                       pmPointId                             ");
        query.append("       ,x.pm_point_rslt_status											  pmPointRsltStatus					 ");
        query.append("FROM   TZPMINSPOINT  x                       ");
		query.append("INNER JOIN TAPMPOINT y ON ( x.pm_point_id = y.pm_point_id)                           ");
        query.append("WHERE  1 = 1                                                                                                   ");
        query.append(this.getWhere(kacRptRinsEditRptSubCheckDTO, user));
        query.getOrderByQuery("x.ZPMINSLIST_ID", kacRptRinsEditRptSubCheckDTO.getOrderBy(), kacRptRinsEditRptSubCheckDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacRptRinsEditRptSubCheckDTO.getIsLoadMaxCount(), kacRptRinsEditRptSubCheckDTO.getFirstRow()));

    }
    
    private String getWhere(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        if(!"".equals(kacRptRinsEditRptSubCheckDTO.getPmPointId()))
        {
            query.getAndQuery("y.pm_point_id", kacRptRinsEditRptSubCheckDTO.getPmPointId());
        }
        if(!"".equals(kacRptRinsEditRptSubCheckDTO.getZpmlinslistId()))
        {
        	query.getAndQuery("x.zpminslist_id", kacRptRinsEditRptSubCheckDTO.getZpmlinslistId());
        }
        
        
        return query.toString();
    }

    @Override
	public String findTotalCount(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT COUNT(1)                  				");
		query.append("FROM   TZPMINSPOINT  x                       ");
		query.append("INNER JOIN TAPMPOINT y ON ( x.pm_point_id = y.pm_point_id)                           ");
        query.append("WHERE  1 = 1                                                                                                   ");
        query.append(this.getWhere(kacRptRinsEditRptSubCheckDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
	
}