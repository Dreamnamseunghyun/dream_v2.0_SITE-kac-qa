package enhance.kac.edu.hist.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrcertDetailDAO;
import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 자격 상세 dao
 * @author  kim21017
 * @version $Id: EduHistUsrcertDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrcertDetailDAOTarget"
 * @spring.txbn id="eduHistUsrcertDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrcertDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduHistUsrcertDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrcertDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduHistUsrcertDetailDTO findDetail(String eduUsrcertId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT											");
        query.append("       y.description 								");
        query.append("       ,x.eduusrcert_id 	eduUsrcertId			");
        query.append("       ,x.educrscert_id 	eduCrscertId			");
        query.append("FROM  TAEDUUSRCERT x INNER JOIN TAEDUCRSCERT	y	");
        query.append("		ON  x.comp_no = y.comp_no					");
        query.append("		AND x.educrscert_id	= y.educrscert_id		");
        query.append("WHERE	 x.comp_no 			= '"+compNo+"'			");
        query.append("  AND  x.eduusrcert_id	= '"+eduUsrcertId+"'	");
    
        EduHistUsrcertDetailDTO eduHistUsrcertDetailDTO = 
        		(EduHistUsrcertDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduHistUsrcertDetailDTO()));
        
        return eduHistUsrcertDetailDTO;
    }
}