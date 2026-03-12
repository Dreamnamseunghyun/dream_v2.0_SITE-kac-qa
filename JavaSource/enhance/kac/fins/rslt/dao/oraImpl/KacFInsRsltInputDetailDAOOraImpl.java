package enhance.kac.fins.rslt.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.DateUtil;
import common.util.QueryBuffer;
import enhance.kac.fins.rslt.dao.KacFInsRsltInputDetailDAO;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputDetailDTO;

/**
 * 비행검사결과입력 - 상세 dao
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDetailDAO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 * @spring.bean id="kacFInsRsltInputDetailDAOTarget"
 * @spring.txbn id="kacFInsRsltInputDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacFInsRsltInputDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements KacFInsRsltInputDetailDAO
{
    
    public KacFInsRsltInputDetailDTO findDetail(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                                                     ");
        query.append("    x.comp_no                                                                                            compNo            ");
        query.append("    ,x.flyinshdr_id                                                                                      flyinshdrid       ");
        query.append("    ,x.ins_date                                                                                          insDate           ");
        query.append("    ,x.flyins_type                                                                                       flyinsTypeId      ");
        query.append("    ,SFACODE_TO_DESC(x.flyins_type,'FLYINS_TYPE','USR',?,?)                                              flyinsTypeDesc    ");
        query.append("    ,y.equip_id                                                                                          equipId           ");
        query.append("    ,y.item_no || '/' || y.description                                                                   itemNoDesc        ");
        query.append("    ,(SELECT a.full_desc FROM taeqloc a where a.comp_no = y.comp_no AND a.eqloc_id = y.eqloc_id)         eqlocDesc         ");
        query.append("    ,x.remark                                                                                            remark            ");
        query.append("    ,(SELECT emp_name FROM taemp a where a.comp_no = x.comp_no AND a.emp_id = x.crt_by)                  crtByDesc         ");
        query.append("    ,x.crt_date                                                                                          crtDate           ");
        query.append("    ,(SELECT emp_name FROM taemp a where a.comp_no = x.comp_no AND a.emp_id = x.upd_by)                  updByDesc         ");
        query.append("    ,x.upd_date                                                                                          updDate           ");
        query.append("FROM tzflyinshdr x                                                                                                         ");
        query.append("LEFT OUTER JOIN taequipment y on 1=1                                                                                       ");
        query.append("  AND x.comp_no = y.comp_no                                                                                                ");
        query.append("  AND x.equip_id = y.equip_id                                                                                              ");
        query.append("WHERE  1=1                                                                                                                 ");
        query.append("AND x.comp_no         = ?                                                                                                  ");
        query.append("AND x.flyinshdr_id    = ?                                                                                                  ");

        Object[] objects = new Object[] {   
                user.getCompNo()
                ,user.getLangId()
                ,user.getCompNo()
                ,kacFInsRsltCommonDTO.getFlyinshdrId()
            };

        KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO = 
                (KacFInsRsltInputDetailDTO)getJdbcTemplate().query(query.toString(),objects ,new MwareExtractor(new KacFInsRsltInputDetailDTO()));
        
        
        return kacFInsRsltInputDetailDTO;
    }

    
    public int insertDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO tzflyinshdr (                                 ");
        query.append("    comp_no            ,flyinshdr_id         ,ins_date    ");
        query.append("    ,flyins_type       ,equip_id             ,remark      ");
        query.append("    ,crt_by            ,crt_date                          ");
        query.append("    ) VALUES (                                            ");
        query.append("    ?                  ,?                    ,?           ");
        query.append("    ,?                 ,?                    ,?           ");
        query.append("    ,?                 ,?                                 ");
        query.append(")                                                         ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,kacFInsRsltInputDetailDTO.getFlyinshdrId()
                ,kacFInsRsltInputDetailDTO.getInsDate()
                ,kacFInsRsltInputDetailDTO.getFlyinsTypeId()
                ,kacFInsRsltInputDetailDTO.getEquipId()
                ,kacFInsRsltInputDetailDTO.getRemark()
                ,user.getEmpId()
                ,DateUtil.getTimeStamp(user.getOffset(), "yyyyMMdd")
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertFlyinsType(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO tzflyinsdtl (                                         ");
        query.append("    comp_no          ,flyinsdtl_id               ,flyinshdr_id    ");
        query.append("    ,flyins_point    ,equip_id                   ,tx1             ");
        query.append("    ,tx2                                                          ");
        query.append("    )                                                             ");
        query.append("SELECT                                                            ");
        query.append("    ?                ,SQAFLYINSDTL_ID.nextval    ,?               ");
        query.append("    ,cdusrd_no       ,?                          ,''              ");
        query.append("    ,''                                                           ");
        query.append("FROM tacdusrd                                                     ");
        query.append("WHERE cdusrm_id = (SELECT cdusrm_id                               ");
        query.append("                    FROM tacdusrm                                 ");
        query.append("                    WHERE comp_no = ?                             ");
        query.append("                    AND dir_type = ?                              ");
        query.append("                )                                                 ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,kacFInsRsltInputDetailDTO.getFlyinshdrId()
                ,kacFInsRsltInputDetailDTO.getEquipId()
                ,user.getCompNo()
                ,kacFInsRsltInputDetailDTO.getFlyinsTypeId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updateDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE tzflyinshdr SET     ");
        query.append("    ins_date        = ?    ");
        query.append("    ,flyins_type    = ?    ");
        query.append("    ,equip_id       = ?    ");
        query.append("    ,remark         = ?    ");
        query.append("    ,upd_by         = ?    ");
        query.append("    ,upd_date       = ?    ");
        query.append("WHERE comp_no       = ?    ");
        query.append("AND flyinshdr_id    = ?    ");
        
        Object[] objects = new Object[] {
                kacFInsRsltInputDetailDTO.getInsDate()
                ,kacFInsRsltInputDetailDTO.getFlyinsTypeId()
                ,kacFInsRsltInputDetailDTO.getEquipId()
                ,kacFInsRsltInputDetailDTO.getRemark()
                ,user.getEmpId()
                ,DateUtil.getTimeStamp(user.getOffset(), "yyyyMMdd")
                ,user.getCompNo()
                ,kacFInsRsltInputDetailDTO.getFlyinshdrId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
}