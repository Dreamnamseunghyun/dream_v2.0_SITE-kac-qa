package dream.req.work.service.spring;

import common.bean.User;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;
import dream.req.work.dao.ReqWorkDetailDAO;
import dream.req.work.dto.ReqWorkCommonDTO;
import dream.req.work.dto.ReqWorkDetailDTO;
import dream.req.work.service.ReqWorkDetailService;

/**
 * 작업요청서 - 상세 serviceimpl
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="reqWorkDetailServiceTarget"
 * @spring.txbn id="reqWorkDetailService"
 * @spring.property name="reqWorkDetailDAO" ref="reqWorkDetailDAO"
 */
public class ReqWorkDetailServiceImpl implements ReqWorkDetailService
{
    private ReqWorkDetailDAO reqWorkDetailDAO = null;

    public ReqWorkDetailDAO getReqWorkDetailDAO()
    {
		return reqWorkDetailDAO;
	}

	public void setReqWorkDetailDAO(ReqWorkDetailDAO reqWorkDetailDAO)
	{
		this.reqWorkDetailDAO = reqWorkDetailDAO;
	}

	public ReqWorkDetailDTO findDetail(ReqWorkCommonDTO reqWorkCommonDTO,RadioIntrReqListDTO radioIntrReqListDTO, User loginUser)throws Exception
    {

		
		if(!"".equals(radioIntrReqListDTO.getWoreqId())||radioIntrReqListDTO.getWoreqId()!="")
		{
        	reqWorkCommonDTO.setWoReqId(radioIntrReqListDTO.getWoreqId());
		}
        return reqWorkDetailDAO.findDetail(reqWorkCommonDTO, loginUser);
    }

	public int updateDetail(ReqWorkDetailDTO reqWorkDetailDTO, User user) throws Exception
    {
	    int resultCnt = 0;
	    resultCnt = reqWorkDetailDAO.updateDetail(reqWorkDetailDTO,user);
        return resultCnt;
    }
	public int insertDetail(ReqWorkDetailDTO reqWorkDetailDTO, User user) throws Exception
    {
	    int resultCnt = 0;
	    if("RADIOREQ".equals(reqWorkDetailDTO.getObjectType()))
	    {
	    	resultCnt = reqWorkDetailDAO.insertRadioReqDetail(reqWorkDetailDTO, user);
	    }
	    resultCnt =resultCnt+reqWorkDetailDAO.insertDetail(reqWorkDetailDTO,user);
        return resultCnt;
    }

    @Override
    public int updateStatus(ReqWorkDetailDTO reqWorkDetailDTO, User user) throws Exception
    {
        int resultCnt = 0;
        resultCnt = reqWorkDetailDAO.updateStatus(reqWorkDetailDTO, user);
        return resultCnt;
    }
}
