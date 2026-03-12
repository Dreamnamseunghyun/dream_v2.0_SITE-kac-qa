package enhance.dymos.mamolds.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.dymos.mamolds.dao.MaMoldsListDAO;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;

/**
 * 금형관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maMoldsListDAOTarget"
 * @spring.txbn id="maMoldsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMoldsListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMoldsListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsCommonDTO
     * @return List
     */
    public List findList(MaMoldsCommonDTO maMoldsCommonDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT ''                                       seqNo,       		");
        query.append("       x.equip_id                               equipId,      	");
        query.append("       x.item_no                                itemNo,   		");
        query.append("       x.description||' '||x.old_eq_no          equipDesc,    	");
        query.append("       y.eqstrloc_no                            moldsNo,   		");
        query.append("       SFACODE_TO_DESC(y.eqstrloc_no, 'EQSTRLOC_NO', 'USR', x.comp_no,'"+user.getLangId()+"')    moldsDesc,  ");
        query.append("       SFACODE_TO_DESC(y.eqmold_atype, 'EQMOLD_ATYPE', 'SYS', x.comp_no,'"+user.getLangId()+"')  eqMoldAtype,");
        query.append("       SFACODE_TO_DESC(y.eqmold_btype, 'EQMOLD_BTYPE', 'SYS', x.comp_no,'"+user.getLangId()+"')  eqMoldBtype ");
        query.append("FROM   TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id                              ");
    	query.append("WHERE  1=1								");
    	query.getStringEqualQuery("x.eqctg_type", "MD");
        query.append(this.getWhere(maMoldsCommonDTO,user));
        query.getOrderByQuery("x.ord_no DESC", maMoldsCommonDTO.getOrderBy(), maMoldsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maMoldsCommonDTO.getIsLoadMaxCount(), maMoldsCommonDTO.getFirstRow()));
    } 
    
    
    public String  findTotalCount(MaMoldsCommonDTO maMoldsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maMoldsCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id                              ");
        query.append("WHERE  1=1                                ");
        query.getStringEqualQuery("x.eqctg_type", "MD");
        query.append(this.getWhere(maMoldsCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMoldsCommonDTO maMoldsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(maMoldsCommonDTO.getEquipId()))
        {
            query.getAndQuery("x.equip_id", maMoldsCommonDTO.getEquipId());
            return query.toString();
        }
        query.getStringEqualQuery("x.comp_no", maMoldsCommonDTO.getCompNo());
        query.getLikeQuery("x.item_no", maMoldsCommonDTO.getFilterItemNo());
        query.getLikeQuery("x.description", maMoldsCommonDTO.getFilterEquipDesc());
        query.getUsrCdQuery("x.eqstrloc_no", maMoldsCommonDTO.getFilterMoldsNo(), maMoldsCommonDTO.getFilterMoldsDesc(), "EQSTRLOC_NO", maMoldsCommonDTO.getCompNo(),user.getLangId());
        query.getSysCdQuery("y.eqmold_atype", maMoldsCommonDTO.getFilterEqMoldAtype(), maMoldsCommonDTO.getFilterEqMoldAtypeDesc(), "EQMOLD_ATYPE", maMoldsCommonDTO.getCompNo(),user.getLangId());
        query.getSysCdQuery("y.eqmold_btype", maMoldsCommonDTO.getFilterEqMoldBtype(), maMoldsCommonDTO.getFilterEqMoldBtypeDesc(), "EQMOLD_BTYPE", maMoldsCommonDTO.getCompNo(),user.getLangId());
        
        return query.toString();
    }
    
}