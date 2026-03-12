package dream.req.work.service.spring;

import java.util.List;

import common.bean.User;
import common.util.DateUtil;
import dream.req.work.dao.MaWoReqResListDAO;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqResDetailDTO;
import dream.req.work.dto.MaWoReqResListDTO;
import dream.req.work.service.MaWoReqResDetailService;
import dream.req.work.service.MaWoReqResListService;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.service.MaWoResultMstrDetailService;

/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoReqResListServiceTarget"
 * @spring.txbn id="maWoReqResListService"
 * @spring.property name="maWoReqResListDAO" ref="maWoReqResListDAO"
 * @spring.property name="maWoResultMstrDetailService" ref="maWoResultMstrDetailService"
 * @spring.property name="maWoReqResDetailService" ref="maWoReqResDetailService"
 */
public class MaWoReqResListServiceImpl implements MaWoReqResListService
{
    private MaWoReqResListDAO maWoReqResListDAO = null;
    
    private MaWoResultMstrDetailService maWoResultMstrDetailService = null;
    
    private MaWoReqResDetailService maWoReqResDetailService = null;

    
	public MaWoReqResDetailService getMaWoReqResDetailService() {
		return maWoReqResDetailService;
	}

	public void setMaWoReqResDetailService(MaWoReqResDetailService maWoReqResDetailService) {
		this.maWoReqResDetailService = maWoReqResDetailService;
	}

	public MaWoResultMstrDetailService getMaWoResultMstrDetailService() {
		return maWoResultMstrDetailService;
	}

	public void setMaWoResultMstrDetailService(MaWoResultMstrDetailService maWoResultMstrDetailService) {
		this.maWoResultMstrDetailService = maWoResultMstrDetailService;
	}

	public MaWoReqResListDAO getMaWoReqResListDAO() {
		return maWoReqResListDAO;
	}

	public void setMaWoReqResListDAO(MaWoReqResListDAO maWoReqResListDAO) {
		this.maWoReqResListDAO = maWoReqResListDAO;
	}

	public List findList(MaWoReqCommonDTO maWoReqCommonDTO,MaWoReqResListDTO maWoReqResListDTO, User user)
    {      
        return maWoReqResListDAO.findList(maWoReqCommonDTO,maWoReqResListDTO,user);
    }

    public int deleteList(String[] deleteRows, String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoReqResListDAO.deleteList(id,compNo);
            }
        return result;
    }

	@Override
	public void linkWo(MaWoReqCommonDTO maWoReqCommonDTO, User user) throws Exception {

    	MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = new MaWoResultMstrCommonDTO();
    	maWoResultMstrCommonDTO.setWkOrId(maWoReqCommonDTO.getWkorId());
    	maWoResultMstrCommonDTO.setCompNo(user.getCompNo());
    	maWoResultMstrCommonDTO.setUserLang(user.getLangId());
        // 조회된 상세 부분
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailService.findDetail(maWoResultMstrCommonDTO);
      
    	MaWoReqResDetailDTO maWoReqResDetailDTO = new MaWoReqResDetailDTO();
    	maWoReqResDetailDTO.setWoReqResId(maWoReqResListDAO.getNextSequence("SQAWOREQRES_ID"));
    	maWoReqResDetailDTO.setResDate(DateUtil.getDateTime("yyyy-MM-dd"));
    	maWoReqResDetailDTO.setResStatusId("WRK"); //작업중
    	maWoReqResDetailDTO.setDeptId(maWoResultMstrDetailDTO.getDeptId());
    	maWoReqResDetailDTO.setEmpId(maWoResultMstrDetailDTO.getEmpId());
    	maWoReqResDetailDTO.setResponse(maWoResultMstrDetailDTO.getWkOrDesc());
    	maWoReqResDetailDTO.setWkorId(maWoResultMstrDetailDTO.getWkOrId());

    	maWoReqCommonDTO.setCompNo(maWoResultMstrCommonDTO.getCompNo());
    	
    	maWoReqResDetailService.insertDetail(maWoReqResDetailDTO, maWoReqCommonDTO);
	}


	public int insertEvent(MaWoReqResListDTO maWoReqResListDTO, User user)
	{
		maWoReqResListDTO.setWoReqResId(maWoReqResListDAO.getNextSequence("SQAWOREQRES_ID"));
		return maWoReqResListDAO.insertEvent(maWoReqResListDTO,user); 
	}
}