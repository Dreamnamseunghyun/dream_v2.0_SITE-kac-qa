package dream.work.mng.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngPerListDAO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngPerListDTO;

/**
 * 성능검사 목록 dao
 * @author  kim21017
 * @version $Id: WorkMngPerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngPerListDAOTarget"
 * @spring.txbn id="workMngPerListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngPerListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngPerListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMngPerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngPerListDTO
     * @param loginUser
     * @return List
     */
    public List findList(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngPerListDTO workMngPerListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT                                                        ");
        query.append("       ''                              isDelCheck             ");
        query.append("       ,''                             seqNo                  ");
        query.append("       ,x.comp_no                      comp_no                ");
        query.append("       ,x.mnginslst_id                 mnginslstId            ");
        query.append("       ,x.mnginsequip_id               mnginsequipId          ");
        query.append("       ,x.equip_id                     equipId                ");
        query.append("       ,aploc_id                       aplocId                ");
        query.append("       ,fdloc_id                       fdlocId                ");
        query.append("       ,x.pminssched_id                pminsschedId           ");
        query.append("       ,y.equip_id                     equipId                ");
        query.append("       ,(SELECT a.description                                 ");
        query.append("       FROM TAEQUIPMENT a                                     ");
        query.append("       WHERE 1=1                                              ");
        query.append("       AND a.comp_no=y.comp_no                                ");
        query.append("       AND a.equip_id=y.equip_id)      equipDesc              ");
        query.append("       ,y.PMSCHED_STATUS               PmschedStatus          ");
        query.append("       ,y.sched_date                   inspectDate            ");
        query.append("       ,SFACODE_TO_DESC(y.PMSCHED_STATUS,'PMSCHED_STATUS','SYS','','"+loginUser.getLangId()+"')   pmschedstatusdesc        ");
        query.append("       ,(SELECT a.description                                 ");
        query.append("       FROM TAPMLST a                                         ");
        query.append("       WHERE a.comp_no=y.comp_no                              ");
        query.append("       AND a.pm_id=y.pm_id)            pmiDesc                ");
        query.append("FROM TAMNGINSEQUIP x INNER JOIN TAPMINSSCHED y ON x.comp_no =y.comp_no AND x.pminssched_id=y.pminssched_id        ");
        query.append("WHERE 1=1     ");

        query.getAndQuery("x.mnginslst_id", workMngFieldDetailDTO.getMnginslstId());
        query.getAndQuery("x.aploc_id", workMngFieldDetailDTO.getAplocId());
        query.getAndQuery("x.fdloc_id", workMngFieldDetailDTO.getFdlocId());
        
        query.append(this.getWhere(workMngFieldDetailDTO,workMngPerListDTO,loginUser));
        query.getOrderByQuery("x.mnginsequip_id DESC", workMngFieldDetailDTO.getOrderBy(), workMngFieldDetailDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMngPerListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TAMNGINSEQUIP          ");
    	query.append("WHERE 1=1                    ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("mnginsequip_id", id);

    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngPerListDTO workMngPerListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if(!"".equals(workMngPerListDTO.getMnginsequipId())&&workMngPerListDTO.getMnginsequipId()!=null){
    	query.getAndQuery("x.mnginsequip_id", workMngPerListDTO.getMnginsequipId());
    	}
    	
    	return query.toString();
    }
}