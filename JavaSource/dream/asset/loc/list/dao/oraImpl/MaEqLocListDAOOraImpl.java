package dream.asset.loc.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.loc.list.dao.MaEqLocListDAO;
import dream.asset.loc.list.dto.MaEqLocCommonDTO;

/**
 * 설비위치 - 목록 
 * @author  kim21017
 * @version $Id: MaEqLocListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqLocListDAOTarget"
 * @spring.txbn id="maEqLocListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqLocListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqLocListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqLocListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqLocCommonDTO
     * @return List
     */
    public List findEqLocList(MaEqLocCommonDTO maEqLocCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqLocCommonDTO.getCompNo();
        
        query.append("SELECT                                                                ");
        query.append("      x.eqloc_id as id,                                               ");//TreeGrid 출력시 id 필수
        query.append("        '' isDelCheck,                                                ");
        query.append("        ''                            seqNo,                          ");
//        query.append("        x.description eqLocDesc,                                      ");
        query.append("        x.full_desc eqLocDesc,                                      ");
        query.append("      x.p_eqloc_id pEqlocId,                                          ");
        query.append("        x.eqloc_id eqLocId,                                           ");
        query.append("      level AS LVL,                                                                  ");
        query.append("      MIN(LEVEL) OVER( ORDER BY x.eqloc_id) as MINLVL                           ");
        query.append("FROM    TAEQLOC x                                                     ");
        query.append("WHERE 1=1                                                         	");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        if(maEqLocCommonDTO.getFilterAirPort() != null && !"".equals(maEqLocCommonDTO.getFilterAirPort()))
        {
            query.getStringEqualQuery("x.airport_code", maEqLocCommonDTO.getFilterAirPort());
        }
        else if(maEqLocCommonDTO.getFilterAirPortDesc() != null && !"".equals(maEqLocCommonDTO.getFilterAirPortDesc()))
        {
            query.append("AND x.airport_code IN (SELECT");
            query.append("                         aa.cdsysd.no");
            query.append("                   FROM  TACDSYSD aa");
            query.append("                   WHERE 1=1");
            query.append("                   AND   aa.list_type = 'AIRPORT_CODE'    ");
            query.append("                   AND   aa.is_use = 'Y'  ");
            query.getLikeQuery("aa.description", maEqLocCommonDTO.getFilterAirPortDesc());
            query.append("                  )   ");
        }
        
        if(maEqLocCommonDTO.getFilterEqLocDesc() != null && !"".equals(maEqLocCommonDTO.getFilterEqLocDesc()))
        {
            query.getLikeQuery("x.full_desc", maEqLocCommonDTO.getFilterEqLocDesc());
//            query.append("            START WITH UPPER(x.full_desc) LIKE UPPER('%' || '" + maEqLocCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
//            query.append("            CONNECT BY PRIOR x.eqloc_id = x.p_eqloc_id   ");
        }
        
        query.append(" START WITH x.p_eqloc_id = '0'                                      	");
        query.append(" CONNECT BY PRIOR x.eqloc_id = x.p_eqloc_id                           ");
        
//        query.append(" ) b                                                      			");
//        query.append("WHERE 1 = 1                                               			");
//        query.append("ORDER BY ordNo                                            			");
        
        query.append("ORDER BY x.lvl, x.ord_no");
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaEqLocListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqLocCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaEqLocCommonDTO maEqLocCommonDTO, User loginUser)
    {        
        QueryBuffer query = new QueryBuffer();
        
        
        
        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        /*
        if ("".equals(maEqLocCommonDTO.getEqLocId()))
        {
            query.getAndQuery("x.eqloc_id", maEqLocCommonDTO.getEqLocId());
            
            query.getLikeQuery("x.eqloc_no", maEqLocCommonDTO.getFilterEqLocNo());
            query.getLikeQuery("x.description", maEqLocCommonDTO.getFilterEqLocDesc());
            
            query.getSysCdQuery("x.eqloc_lvl_type", maEqLocCommonDTO.getFilterLevelType(), maEqLocCommonDTO.getFilterLevelTypeDesc(),
                    "EQLOC_LVL_TYPE",maEqLocCommonDTO.getCompNo(),loginUser.getLangId());
        }
        */
        
      //상위위치
//        query.getCodeLikeQuery("x.p_eqloc_id", "(SELECT a.full_desc FROM  TAEQLOC a WHERE a.eqloc_id = x.p_eqloc_id AND a.comp_no='"+maEqLocCommonDTO.getCompNo()+"')", 
//        		maEqLocCommonDTO.getFilterPEqLocId(), maEqLocCommonDTO.getFilterPEqLocDesc());
        
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqLocListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqLocCommonDTO
     * @return
     */
    public int deleteEqLoc(String id, MaEqLocCommonDTO maEqLocCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	String cdsysMId = id;
    	String compNo = maEqLocCommonDTO.getCompNo();
    	
    	query.append("DELETE FROM TAEQLOC				");
    	query.append("WHERE eqloc_id = '"+cdsysMId+"'	");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}