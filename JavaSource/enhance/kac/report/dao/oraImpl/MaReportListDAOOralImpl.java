package enhance.kac.report.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.report.dao.MaReportListDAO;
import enhance.kac.report.dto.MaReportListDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="maReportListDAOTarget"
 * @spring.txbn id="maReportListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaReportListDAOOralImpl extends BaseJdbcDaoSupportOra implements MaReportListDAO
{
    public List findList(MaReportListDTO maReportListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS seqNo          ");
        query.append("      ,x.description            AS description    ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.param1                 AS param1         ");
        query.append("      ,x.param2                 AS param2         ");
        query.append("      ,x.param3                 AS param3         ");
        query.append("      ,x.report_file            AS reportFile     ");
        query.append("      ,x.report_id              AS reportId       ");
        query.append("FROM  TAREPORT x                                  ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(maReportListDTO, user)); 
        query.getOrderByQuery("x.report_id", maReportListDTO.getOrderBy(), maReportListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maReportListDTO.getIsLoadMaxCount(),maReportListDTO.getFirstRow()));
    }
    
    private String getWhere(MaReportListDTO maReportListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.getAndQuery("x.report_id", maReportListDTO.getFilterReportId());
        query.getLikeQuery("x.description", maReportListDTO.getFilterReportDesc());
        return query.toString();
    }

    public String  findTotalCount(MaReportListDTO maReportListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maReportListDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAREPORT x          ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(maReportListDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
