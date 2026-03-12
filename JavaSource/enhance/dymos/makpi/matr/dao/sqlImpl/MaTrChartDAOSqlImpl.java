package enhance.dymos.makpi.matr.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.matr.dao.MaTrChartDAO;
import enhance.dymos.makpi.matr.dto.MaTrChartDTO;

/**
 * 교육지표 DAO
 * @author  kim21017
 * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maTrChartDAOTarget"
 * @spring.txbn id="maTrChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaTrChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaTrChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maTrChartDTO
     * @return List
     */
    public List findList(MaTrChartDTO maTrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyy=maTrChartDTO.getFilterWrkDate().substring(0,4);
        String lang = maTrChartDTO.getUserLang();
        query.append("SELECT 													");
        query.append("       ISNULL((SELECT aa.key_name							");
        query.append("            FROM TALANG aa								");
        query.append("            WHERE  lang = '"+maTrChartDTO.getUserLang()+"'");
        query.append("            AND x.key_type = aa.key_type					");
        query.append("            AND x.key_no = aa.key_no), x.description)		");
        query.append("       TRTYPE,											");
        query.append("		y.keyName GUBUN										");
        for (int i = 1; i <= 12; i++) {
        	String mm = "";
        	if(i<10) mm = "0"+i;
        	else mm = i+"";
        	
        	query.append(",ISNULL((SELECT CASE y.keyNo WHEN 'target' THEN a.m_plan WHEN 'result' THEN a.m_actual END	");
            query.append("FROM TAKPIMEDU a							");
            query.append("WHERE 1=1									");
            query.append(this.getWhere(maTrChartDTO));
            query.getAndQuery("a.yyyymm", yyyy+mm);
            query.append("AND a.tr_type = x.cdsysd_no),0) mon"+i);
            query.append("");
		}
        
        query.append("FROM TACDSYSD x, (select key_name keyName		");
        query.append(",key_no keyNo									");
        query.append("FROM TALANG 									");
        query.append("WHERE key_no in ('target','result')			");
        query.append("AND lang = '"+lang+"') y						");
        query.append("where list_Type='TR_TYPE'						");
        query.append("order by x.cdsysd_no, y.keyNo   				");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * detail grid find
     * @author  kim21017
     * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maTrChartDTO
     * @return List
     */
    public List findDetailList(MaTrChartDTO maTrChartDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maTrChartDTO.getCompNo();
        
        query.append("SELECT																		");
        query.append("		dbo.SFACODE_TO_DESC(a.pm_type,'TR_TYPE','SYS','','"+user.getLangId()+"')			trType,				");
        query.getDate("a.wkor_date", "woDate,");
        query.append("		a.description woDesc,													");
        query.append("		(SELECT count(1)														");
        query.append("		FROM TAWOCRAFT b														");
        query.append("		WHERE b.comp_no = a.comp_no												");
        query.append("		  AND b.wkor_id = a.wkor_id ) woCnt,									");
        query.append("		a.perform remark														");
        query.append("FROM TAWORKORDER a, TAPMLST b															");
        query.append("WHERE a.comp_no = b.comp_no																	");
        query.append("AND  a.pm_id = b.pm_id																	");
        query.getAndQuery("a.comp_no", compNo);
        query.getAndQuery("a.wo_type", "TR");
        query.append("AND a.wkor_date like '"+maTrChartDTO.getFilterWrkDate()+"__'					");
        query.append("AND a.wkor_id IN (															");
        query.append("		SELECT wkor_id															");
        query.append("		FROM tAWOEQUIP															");
        query.append("		WHERE comp_no = '"+compNo+"' AND equip_id IN (select equip_id FROM tAEQUIPMENT						");
        query.append("			WHERE comp_no = '"+compNo+"' AND eqloc_id in (select eqloc_id FROM TAEQLOC						");
        query.append("				WHERE comp_no = '"+compNo+"'																");
        query.getPlantCdQuery("plant", maTrChartDTO.getFilterPlantId(), maTrChartDTO.getFilterPlantDesc(), maTrChartDTO.getCompNo());
        query.append(")))																			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건1
     * @author  kim21017
     * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maTrChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaTrChartDTO maTrChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("a.comp_no", maTrChartDTO.getCompNo());
       // 공장 
        query.getPlantCdQuery("a.plant", maTrChartDTO.getFilterPlantId(), maTrChartDTO.getFilterPlantDesc(), maTrChartDTO.getCompNo());
        return query.toString();
    }
}