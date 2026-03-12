package enhance.kac.work.rpt.rinseditrptsub.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.work.rpt.rinseditrptsub.dao.KacRptRinsEditRptSubDAO;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacRptRinsEditRptSubDAOTarget"
 * @spring.txbn id="kacRptRinsEditRptSubDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacRptRinsEditRptSubDAOOraImpl extends BaseJdbcDaoSupportOra implements KacRptRinsEditRptSubDAO
{
	
	@Override
    public List find(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
                   
        query.append("SELECT ''                                                                  SEQNO           ");
		query.append("      ,''                                                                  ISDELCHECK      ");
		query.append("      ,y.zinsupdrpt_id                                                    zinsupdrptId  ");
		query.append("      ,y.zinsupdrptpm_id                                                    zinsupdrptpmId  ");
		query.append("      ,SFACODE_TO_DESC(z.pm_kind,'PM_KIND','SYS','','"+kacRptRinsEditRptSubDTO.getUserLang()+"')                  pmKindDesc      ");
		query.append("      ,(SELECT description FROM taequipment WHERE equip_id = z.equip_id)   equipDesc       ");
		query.append("      ,z.REMARK                                                            remark          ");
		query.append("      ,z.content                                                           contents        ");
		query.append("      ,(                                                                                   ");
		query.append("        SELECT EMP_NAME                                                                    ");
		query.append("        FROM   TAEMP                                                                       ");
		query.append("        WHERE  COMP_NO = z.comp_no                                                         ");
		query.append("        AND    emp_id  = z.upd_by                                                          ");
		query.append("       )                                                                   updBy           ");
		query.append("      ,z.upd_date                                                          updDate         ");
		query.append("      ,y.zpmlinslist_id                                                     zpmlinslistId   ");
		query.append("      ,z.description 														 description 	 ");
	    query.append("FROM   TZINSUPDRPT x INNER JOIN TZINSUPDRPTPM y ON ( x.zinsupdrpt_id = y.zinsupdrpt_id)    ");
		query.append(" 		               INNER JOIN TZPMINSLIST z   ON ( y.zpmlinslist_id = z.zpminslist_id)   ");
        query.append("WHERE  1 = 1                                                                               ");
        query.append(this.getWhere(kacRptRinsEditRptSubDTO, user));
        query.getOrderByQuery("y.zpmlinslist_id", kacRptRinsEditRptSubDTO.getOrderBy(), kacRptRinsEditRptSubDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacRptRinsEditRptSubDTO.getIsLoadMaxCount(), kacRptRinsEditRptSubDTO.getFirstRow()));

    }
    
    private String getWhere(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.ZINSUPDRPT_ID", kacRptRinsEditRptSubDTO.getZinsupdrptId());
        
        if(!"".equals(kacRptRinsEditRptSubDTO.getZinsupdrptpmId()))
        {
            query.getAndQuery("y.zpmlinslist_id", kacRptRinsEditRptSubDTO.getZinsupdrptpmId());
            return query.toString();
        }
        
        
        return query.toString();
    }

    @Override
	public String findTotalCount(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT COUNT(1)                  				");
		query.append("FROM   TZINSUPDRPT x INNER JOIN TZINSUPDRPTPM y ON ( x.zinsupdrpt_id = y.zinsupdrpt_id)    ");
		query.append(" 		               INNER JOIN TZPMINSLIST z   ON ( y.zpmlinslist_id = z.zpminslist_id)   ");
        query.append("WHERE  1=1 									");
        query.append(this.getWhere(kacRptRinsEditRptSubDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
	
    @Override
    public int delete(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TZINSUPDRPTPM    		");
        query.append("WHERE  zinsupdrptpm_Id   	= ?    	");
        query.append("AND    comp_no          	= ?    	");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}