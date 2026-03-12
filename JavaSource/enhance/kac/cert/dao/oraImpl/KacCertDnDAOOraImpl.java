package enhance.kac.cert.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.cert.dao.KacCertDnDAO;
import enhance.kac.cert.dto.KacCertDnDTO;

/**
 * 자격인증훈련고시 DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacCertDnDAOTarget"
 * @spring.txbn id="kacCertDnDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacCertDnDAOOraImpl extends BaseJdbcDaoSupportOra implements KacCertDnDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacCertDnDTO
     * @return List
     */
    public List findList(KacCertDnDTO kacCertDnDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("select                                ");
        query.append("     ''               seqNo           ");
        query.append("   , ''               isDelCheck      ");
        query.append("   , x.certdnlist_id  CERTDNID        ");
        query.append("   , x.certdnlist_no  certDnNo        ");
        query.append("   , x.description    certDnDesc      ");
        query.append("   , x.start_date     revisionDate    ");
        query.append("   , x.end_date       expireDate      ");
        query.append("   , x.clauses        clauses         ");
        query.append("   , x.remark         remark          ");
        query.append("from TACERTDNLIST x                   ");
        query.append("WHERE 1=1		                        ");
        query.append(this.getWhere(kacCertDnDTO, user));
        query.getOrderByQuery("x.certdnlist_id desc", kacCertDnDTO.getOrderBy(), kacCertDnDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacCertDnDTO.getIsLoadMaxCount(), kacCertDnDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacCertDnDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacCertDnDTO kacCertDnDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        query.getAndQuery("x.certdnlist_id", kacCertDnDTO.getCertDnId());
        
        //고지번호
        query.getLikeQuery("x.certdnlist_no", kacCertDnDTO.getFilterCertDnNo());
        
        //고지명
        query.getLikeQuery("x.description", kacCertDnDTO.getFilterCertDnDesc());
        
        if (CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate()) != null && !"".equals(CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate())) && !"null".equals(CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate())))
            query.getDateToDateQuery("x.end_date", "x.end_date", CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate()),"99991231");
        
//        query.getAndDateQuery("x.start_date", CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate()), CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate()));
        if (CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate()) != null && !"".equals(CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate())) && !"null".equals(CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate())))
            query.getDateToDateQuery("x.start_date", "x.start_date", CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate()),"99991231");
        
        return query.toString();
    }

	public String findTotalCount(KacCertDnDTO kacCertDnDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT				  ");
		query.append("     COUNT(1)			  ");
		query.append("FROM TACERTDNLIST x     ");
        query.append("WHERE 1=1     ");
        query.append(this.getWhere(kacCertDnDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}

    @Override
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TACERTDNLIST                  ");
        query.append("WHERE 1=1                                 ");
        query.append("AND comp_no  = '"+user.getCompNo()+"'     ");
        query.append("AND CERTDNLIST_ID = '"+id+"'              ");

        return this.getJdbcTemplate().update(query.toString());
    }

    @Override
    public int insertDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TACERTDNLIST (                                    ");
        query.append("    COMP_NO           , CERTDNLIST_ID     , CERTDNLIST_NO     ");
        query.append("  , DESCRIPTION       , START_DATE        , END_DATE          ");
        query.append("  , CLAUSES           , REMARK                                ");
        query.append(" ) VALUES (                                                   ");
        query.append("    ?                 , ?                 , ?                 ");
        query.append("  , ?                 , ?                 , ?                 ");
        query.append("  , ?                 , ?                                     ");
        query.append(" )                                                            ");


        Object[] objects = new Object[] {
                user.getCompNo()
                , kacCertDnDTO.getCertDnId()
                , kacCertDnDTO.getCertDnNo()
                , kacCertDnDTO.getCertDnDesc()
                , CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate())
                , CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate())
                , kacCertDnDTO.getClauses()
                , kacCertDnDTO.getRemark()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    @Override
    public int updateDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TACERTDNLIST SET   ");
        query.append("  CERTDNLIST_NO       = ? ");
        query.append("  , DESCRIPTION       = ? ");
        query.append("  , START_DATE        = ? ");
        query.append("  , END_DATE          = ? ");
        query.append("  , CLAUSES           = ? ");
        query.append("  , REMARK            = ? ");
        query.append("WHERE comp_no         = ? ");
        query.append("  and CERTDNLIST_ID   = ? ");

        Object[] objects = new Object[] {
                  kacCertDnDTO.getCertDnNo()
                , kacCertDnDTO.getCertDnDesc()
                , CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate())
                , CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate())
                , kacCertDnDTO.getClauses()
                , kacCertDnDTO.getRemark()
                , user.getCompNo()
                , kacCertDnDTO.getCertDnId()
        };

        return getJdbcTemplate().update(query.toString(), objects);   
    }
}