package enhance.kac.fins.rslt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.fins.rslt.dao.KacFInsRsltInputListDAO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputListDTO;

/**
 * 비행검사결과입력 - 목록 dao
 * @author  gnhan
 * @version $Id: KacFInsRsltInputListDAO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 * @spring.bean id="kacFInsRsltInputListDAOTarget"
 * @spring.txbn id="kacFInsRsltInputListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacFInsRsltInputListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacFInsRsltInputListDAO
{
    public String getColumns(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                                                                                     ");
        query.append("    ''                                                                                                   seqNo             ");
        query.append("    ,''                                                                                                  isDelCheck        ");
        query.append("    ,x.comp_no                                                                                           compNo            ");
        query.append("    ,x.flyinshdr_id                                                                                      flyinshdrid       ");
        query.append("    ,x.ins_date                                                                                          insDate           ");
        query.append("    ,x.flyins_type                                                                                       flyinsYypeId      ");
        query.append("    ,SFACODE_TO_DESC(x.flyins_type,'FLYINS_TYPE','USR','"+user.getCompNo()+"','"+user.getLangId()+"')    flyinsTypeDesc    ");
        query.append("    ,y.item_no || '/' || y.description                                                                   itemNoDesc        ");
        query.append("    ,(SELECT a.full_desc FROM taeqloc a where a.comp_no = y.comp_no AND a.eqloc_id = y.eqloc_id)         eqlocDesc         ");
        query.append("    ,x.remark                                                                                            remark            ");
        query.append("    ,(SELECT emp_name FROM taemp a where a.comp_no = x.comp_no AND a.emp_id = x.crt_by)                  crtByDesc         ");
        query.append("    ,x.crt_date                                                                                          crtDate           ");
        query.append("    ,(SELECT emp_name FROM taemp a where a.comp_no = x.comp_no AND a.emp_id = x.upd_by)                  updByDesc         ");
        query.append("    ,x.upd_date                                                                                          updDate           ");
        
        
        return query.toString();
    }
    
    public String getTables(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("FROM tzflyinshdr x                      ");
        query.append("LEFT OUTER JOIN taequipment y on 1=1    ");
        query.append("  AND x.comp_no = y.comp_no             ");
        query.append("  AND x.equip_id = y.equip_id           ");
        
        return query.toString();
    }
    
    public String getWhere(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("WHERE  1=1    ");
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        if (!CommonUtil.isNullCheck(kacFInsRsltInputListDTO.getFlyinshdrId()))
        {
            query.getAndQuery("x.flyinshdr_id", kacFInsRsltInputListDTO.getFlyinshdrId());
            return query.toString();
        }

        query.getAndDateQuery("x.INS_DATE", kacFInsRsltInputListDTO.getFilterStartDate(), kacFInsRsltInputListDTO.getFilterEndDate());

        query.getUsrCdQuery("x.Flyins_Type", kacFInsRsltInputListDTO.getFilterFlyinsTypeId(), kacFInsRsltInputListDTO.getFilterFlyinsTypeDesc(), "FLYINS_TYPE", user.getCompNo(), user.getLangId());
        
        query.getAndQuery("x.equip_id", kacFInsRsltInputListDTO.getFilterEquipId());
        
        return query.toString();
    }
    
    public String getOrderBy(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.getOrderByQuery("x.flyinshdr_id DESC",  kacFInsRsltInputListDTO.getOrderBy(), kacFInsRsltInputListDTO.getDirection());
        
        return query.toString();
    }
    
    
    @Override
    public List findList(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();

        query.append(getColumns(kacFInsRsltInputListDTO, user));
        query.append(getTables(kacFInsRsltInputListDTO, user));
        query.append(this.getWhere(kacFInsRsltInputListDTO, user));
        query.append(getOrderBy(kacFInsRsltInputListDTO, user));

        return getJdbcTemplate().queryForList(query.toString(kacFInsRsltInputListDTO.getIsLoadMaxCount(), kacFInsRsltInputListDTO.getFirstRow()));
    }
    
    @Override
    public String findTotalCount(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("       COUNT(1)           ");
        query.append(getTables(kacFInsRsltInputListDTO, user));
        query.append(this.getWhere(kacFInsRsltInputListDTO, user));

        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TZFLYINSHDR                ");
        query.append("WHERE  FLYINSHDR_ID    = "+id+"        ");
        query.append("  AND  comp_no         = "+compNo+"    ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    public int deleteDtlList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TZFLYINSDTL                ");
        query.append("WHERE  FLYINSHDR_ID    = "+id+"        ");
        query.append("  AND  comp_no         = "+compNo+"    ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
}