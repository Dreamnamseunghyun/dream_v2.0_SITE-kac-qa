package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqToolMstrCalListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;

/**
 * 검교정 이력등록 목록 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
 * @since   1.0
 * @spring.bean id="maEqToolMstrCalListDAOTarget"
 * @spring.txbn id="maEqToolMstrCalListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqToolMstrCalListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqToolMstrCalListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id: MaEqToolMstrCalListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqToolMstrCalListDTO
     * @param loginUser
     * @return List
     */
    public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrCalListDTO maEqToolMstrCalListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT														");
        query.append("'' 								AS IsDelCheck 				");
        query.append(",'' 								AS SeqNo,					");
        query.getDate("x.cal_date", "planCalDate"									);
        //query.append(", x.cal_date						AS planCalDate				");
        query.append(", x.cal_desc 						AS contents					");
        query.append(", x.cal_no 						AS caliNo					");
        query.append(", x.cal_vendor 					AS caliEnterprise			");
        query.append(", x.equip_id 						AS equipId					");
        query.append(",	x.remark 						AS remark					");
        query.append(", x.step_num 						AS stepNum					");
        query.append(", x.is_pass 						AS isPass					");
        query.append(", x.eqtoolhist_id 				AS eqToolHistId				");
        query.append("FROM TAEQTOOLHIST	x											");
        query.append("WHERE 1=1														");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqToolMstrCalListDTO,loginUser));
        query.append("ORDER BY LPAD(x.step_num, 8, '0') 							");
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author euna0207
     * @version $Id: MaEqToolMstrCalListDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEQTOOLHIST x						");
    	query.append("WHERE  x.eqtoolhist_id 		= '"+id+"'			");
    	query.append("  AND  x.comp_no				= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrCalListDTO maEqToolMstrCalListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        if (!"".equals(maEqToolMstrCalListDTO.getEqToolHistId()))
        {
            query.getAndQuery("x.eqtoolhist_id", maEqToolMstrCalListDTO.getEqToolHistId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}