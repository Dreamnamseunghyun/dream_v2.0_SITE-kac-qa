package enhance.kac.work.rpt.rinseditrpt.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 */
public interface KacRptRinsEditRptDAO extends BaseJdbcDaoSupportIntf
{
    public List find(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user);
    
    public String findTotalCount(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public int delete(String id, User user) throws Exception;
    
    public int insert(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public int update(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public int setStatus(AppReqDetailDTO appReqDetailDTO) ;
    
    public int complete(AppReqDetailDTO appReqDetailDTO) ;
    
    public List findPminsList(String objectId,User user);
    
    public List findPminsPoint(String zpminslistId,User user); 

	public int updatePminsList(RptRinsEditDTO rptRinsEditDTO,User user);
	
	public int updatePminspoint(InsResEditInsListDTO insResEditInsListDTO,User user);
}