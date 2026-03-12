package dream.req.work.service.spring;

import common.bean.User;
import dream.req.work.dao.MaWoReqDetailDAO;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqDetailDTO;
import dream.req.work.service.MaWoReqDetailService;

/**
 * 작업요청서 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoReqDetailServiceTarget"
 * @spring.txbn id="maWoReqDetailService"
 * @spring.property name="maWoReqDetailDAO" ref="maWoReqDetailDAO"
 */
public class MaWoReqDetailServiceImpl implements MaWoReqDetailService
{
    private MaWoReqDetailDAO maWoReqDetailDAO = null;
    
    public MaWoReqDetailDAO getMaWoReqDetailDAO() 
    {
		return maWoReqDetailDAO;
	}

	public void setMaWoReqDetailDAO(MaWoReqDetailDAO maWoReqDetailDAO) 
	{
		this.maWoReqDetailDAO = maWoReqDetailDAO;
	}

	public MaWoReqDetailDTO findDetail(MaWoReqCommonDTO maWoReqCommonDTO, User loginUser)throws Exception
    {

        return maWoReqDetailDAO.findDetail(maWoReqCommonDTO, loginUser);
    }
	
	public int updateDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user) throws Exception
    {   
	    int resultCnt = 0;
	    resultCnt = maWoReqDetailDAO.updateDetail(maWoReqDetailDTO,user);
        return resultCnt;
    }
	public int insertDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user) throws Exception
    {   
	    int resultCnt = 0;
	    resultCnt = maWoReqDetailDAO.insertDetail(maWoReqDetailDTO,user);
        return resultCnt;
    }

    @Override
    public int updateStatus(MaWoReqDetailDTO maWoReqDetailDTO, User user) throws Exception
    {
        int resultCnt = 0;
        resultCnt = maWoReqDetailDAO.updateStatus(maWoReqDetailDTO,user);
        return resultCnt;
    }
}
