package enhance.kac.asset.synt.saftyeq.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.asset.synt.saftyeq.dao.KacAssetSyntSaftyeqDAO;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;

/**
 * 항행안전시설관리 DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacAssetSyntSaftyeqDAOTarget"
 * @spring.txbn id="kacAssetSyntSaftyeqDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacAssetSyntSaftyeqDAOOraImpl extends BaseJdbcDaoSupportOra implements KacAssetSyntSaftyeqDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacAssetSyntSaftyeqDTO
     * @return List
     */
    public List findFuncInfoList(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT  										    ");
        query.append("    ''                                seqNo       ");
        query.append("    ,(SELECT b.description						");
        query.append("    FROM TAEQUIPMENT b							");
        query.append("    where b.comp_no = x.comp_no					");
        query.append("    and b.equip_id = (SELECT MAX(a.equip_id)      ");
        query.append("           FROM TAPMEQUIP a                       ");
        query.append("           WHERE a.comp_no = x.comp_no            ");
        query.append("             AND a.pm_id = x.pm_id))  equipDesc	");
        query.append("    , x.description                   funcInfo    ");
        query.append("    , y.wrk_date                      wrkDate     ");
        query.append("    , y.rev_no                        revNo       ");
        query.append("    , (SELECT a.emp_name FROM taemp a WHERE a.comp_no = x.comp_no AND a.emp_id = y.wrk_id) wrkEmp     ");
        query.append("    , (SELECT b.description FROM taemp a INNER JOIN tadept b ON a.comp_no = b.comp_no and a.dept_id = b.dept_id WHERE a.emp_id = y.wrk_id) wrkDept        ");
        query.append("    , y.rev_desc                      revDesc     ");
        query.append("    , 'click^javascript:goPmPointListByOneRpt('||x.pm_id||','||x.eqloc_id||');^'      		funcInfoPersonal    ");
        query.append("    , 'click^javascript:goPmPointListTotalRpt('||x.pm_no||','||    (SELECT MAX(a.equip_id)                  		");
        query.append("       															FROM TAPMEQUIP a             					");
        query.append("       															WHERE a.comp_no = x.comp_no                		");
        query.append("         															AND a.pm_id = x.pm_id)||');^' funcInfoTotal     ");
        query.append("FROM TAPMLST x inner join TAREVISIONHIST y         ");
        query.append("on x.comp_no = y.comp_no and x.revisionhist_id = y.revisionhist_id        ");
        query.append("WHERE 1=1 									    ");
        query.append(this.getWhere(kacAssetSyntSaftyeqDTO, user));
        query.getOrderByQuery("y.wrk_date desc, y.rev_no desc", kacAssetSyntSaftyeqDTO.getOrderBy(), kacAssetSyntSaftyeqDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacAssetSyntSaftyeqDTO.getIsLoadMaxCount(), kacAssetSyntSaftyeqDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacAssetSyntSaftyeqDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        query.getAndQuery("x.wo_type", "PMI");
        query.append(" AND x.pm_type  <> 'DINS'  ");
        query.getAndQuery("x.is_last_version", "Y");
        query.getAndQuery("x.work_kind", "FUNCINFO");

        //위치
        query.getEqLocLevelQuery("x.eqloc_id", kacAssetSyntSaftyeqDTO.getFilterEqLocId(), kacAssetSyntSaftyeqDTO.getFilterEqLocDesc(), user.getCompNo());
        
        return query.toString();
    }

	public String findFuncInfoTotalCount(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                           				");
        query.append("       COUNT(1)                  				");
        query.append("FROM TAPMLST x inner join TAREVISIONHIST y    ");
        query.append("on x.comp_no = y.comp_no and x.revisionhist_id = y.revisionhist_id        ");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacAssetSyntSaftyeqDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}