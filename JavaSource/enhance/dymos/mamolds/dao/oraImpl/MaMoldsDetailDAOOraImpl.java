package enhance.dymos.mamolds.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.dymos.mamolds.dao.MaMoldsDetailDAO;
import enhance.dymos.mamolds.dto.MaMoldsDetailDTO;

/**
 * 금형관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maMoldsDetailDAOTarget"
 * @spring.txbn id="maMoldsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMoldsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMoldsDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param equipId
     * @return
     */
    public MaMoldsDetailDTO findDetail(User user, String equipId)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo = user.getCompNo();
        
        query.append("SELECT								                    ");
        query.append("       x.equip_id                             equipId,  	");
        query.append("       x.item_no                              itemNo,  	");
        query.append("       x.description||' '||x.old_eq_no        equipDesc,	");
        query.append("       y.eqstrloc_no                          moldsNo,   	");
        query.append("       SFACODE_TO_DESC(y.eqstrloc_no, 'EQSTRLOC_NO', 'USR', x.comp_no,'"+user.getLangId()+"')  moldsDesc ");
        query.append("FROM   TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id                                     ");
        query.append("WHERE  1=1                                                ");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.getStringEqualQuery("x.eqctg_type", "MD");
        query.getAndNumKeyQuery("x.equip_id", equipId);
    
        MaMoldsDetailDTO maMoldsDetailDTO = 
        		(MaMoldsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaMoldsDetailDTO()));
        
        return maMoldsDetailDTO;
    }

    /**
     * 히스토리에 남김 (설정된 위치로 자리를 옮김) 
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsDetailDTO
     * @return
     */
    public int updateAfterHistory(MaMoldsDetailDTO  maMoldsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAEQSTRLOCHIST 											");
    	query.append("	(comp_no,eqstrlochist_id,equip_id,upd_date,							");
    	query.append("	oeqstrloc_no,neqstrloc_no,remark									");
    	query.append("	)																	");
    	query.append("SELECT x.comp_no,SQAEQSTRLOCHIST_ID.nextval,x.equip_id,to_char(sysdate,'yyyymmdd'),");
    	query.append("	y.eqstrloc_no,		'"+maMoldsDetailDTO.getMoldsNo()+"',		''	");
    	query.append("FROM TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id						");
    	query.append("WHERE 1=1																");
    	query.getStringEqualQuery("x.comp_no", maMoldsDetailDTO.getCompNo());
        query.getStringEqualQuery("x.eqctg_type", "MD");
        query.getAndNumKeyQuery("x.equip_id", maMoldsDetailDTO.getEquipId());

    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    /**
     * 해당 설비를 moldsNo 자리로 저장
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsDetailDTO
     * @return
     */
    public int updateAfterDetail(MaMoldsDetailDTO  maMoldsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAEQMOLD										");
    	query.append("SET eqstrloc_no = '"+maMoldsDetailDTO.getMoldsNo()+"'		");
    	query.append("WHERE 1=1													");
    	query.getStringEqualQuery("comp_no", maMoldsDetailDTO.getCompNo());
        query.getAndNumKeyQuery("equip_id", maMoldsDetailDTO.getEquipId());
    
        rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    

    public void SP_RESET_MOLDEQ_PMWRK(User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("begin                                                            ");
        query.append("SP_RESET_MOLDEQ_PMWRK('"+user.getCompNo()+"','"+user.getUserNo()+"'); ");
        query.append("end;                                                             ");
        
        this.getJdbcTemplate().execute(query.toString());
    }
    
}