package dream.cert.rpt.emplist.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;

import dream.cert.rpt.emplist.dao.CertRptEmpListDAO;
import dream.cert.rpt.emplist.dto.CertRptEmpCommonDTO;

/**
 * 자격증분류 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="certRptEmpListDAOTarget"
 * @spring.txbn id="certRptEmpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class CertRptEmpListDAOSqlImpl extends BaseJdbcDaoSupportOra implements CertRptEmpListDAO
{
	/**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     *
     * @param certRptEmpCommonDTO
     * @return List
     */
    public List findList(CertRptEmpCommonDTO certRptEmpCommonDTO    ,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = certRptEmpCommonDTO.getCompNo();

        query.append("SELECT		");
        query.append("       '' seqNo,		");
        query.append("       '' isDelCheck,		");
        query.append("       x.cert_no certNo,		");
        query.append("       x.cert_name certName,		");
        query.append("       dbo.SFACODE_TO_DESC(x.cert_type, 'CERT_TYPE', 'SYS', x.comp_no,'"+user.getLangId()+"') certType,		");
        query.append("       x.cert_agency certAgency,		");
        query.append("       x.is_use isUse,		");
        query.append("       x.description description,		");
        query.append("       x.comp_no compNo,		");
        query.append("       x.certlist_id certListId		");
        query.append("FROM TACERTLIST x		");
        query.append("  WHERE x.comp_no = '"+compNo+"'                            ");
        query.append(this.getWhere(certRptEmpCommonDTO, user));
        query.append("ORDER BY x.certlist_id                                   ");

        return getJdbcTemplate().queryForList(query.toString());
    }


    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     *
     * @param certRptEmpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(CertRptEmpCommonDTO certRptEmpCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();


        //상태
        query.getCodeLikeQuery("c.cert_type", "dbo.SFACODE_TO_DESC(c.cert_type, 'CERT_TYPE', 'SYS', a.comp_no,'"+user.getLangId()+"')", 
                certRptEmpCommonDTO.getFilterCertType(), certRptEmpCommonDTO.getFilterCertTypeDesc());

        query.getLikeQuery("x.cert_name", certRptEmpCommonDTO.getFilterCertName());
        return query.toString();
    }
    
    
}