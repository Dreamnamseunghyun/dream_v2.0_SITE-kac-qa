package enhance.ottogi.mawo.manst.service.spring;

import common.bean.User;
import enhance.ottogi.mawo.manst.dao.MaNstGoalDetailDAO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalDetailDTO;
import enhance.ottogi.mawo.manst.service.MaNstGoalDetailService;

/**
 * 무정지목표율 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaNstGoalDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maNstGoalDetailServiceTarget"
 * @spring.txbn id="maNstGoalDetailService"
 * @spring.property name="maNstGoalDetailDAO" ref="maNstGoalDetailDAO"
 */
public class MaNstGoalDetailServiceImpl implements MaNstGoalDetailService
{
    private MaNstGoalDetailDAO maNstGoalDetailDAO = null;
    
    public MaNstGoalDetailDAO getMaNstGoalDetailDAO() {
		return maNstGoalDetailDAO;
	}

	public void setMaNstGoalDetailDAO(MaNstGoalDetailDAO maNstGoalDetailDAO) {
		this.maNstGoalDetailDAO = maNstGoalDetailDAO;
	}

	public MaNstGoalDetailDTO findDetail(MaNstGoalCommonDTO maNstGoalCommonDTO, User loginUser)throws Exception
    {
        return maNstGoalDetailDAO.findDetail(maNstGoalCommonDTO,loginUser);
    }
	
	public int insertDetail(MaNstGoalDetailDTO maNstGoalDetailDTO) throws Exception
    {        
        return maNstGoalDetailDAO.insertDetail(maNstGoalDetailDTO);
    }
	
	public int updateDetail(MaNstGoalDetailDTO maNstGoalDetailDTO) throws Exception
    {
	    int dataCnt = maNstGoalDetailDAO.checkData(maNstGoalDetailDTO);
	    if(dataCnt== 0)
	    {
	        maNstGoalDetailDAO.copyPopLine(maNstGoalDetailDTO);
	    }
		maNstGoalDetailDAO.plantUpdate(maNstGoalDetailDTO);
		maNstGoalDetailDAO.gwUpdate(maNstGoalDetailDTO);
		maNstGoalDetailDAO.lineUpdate(maNstGoalDetailDTO);
        return maNstGoalDetailDAO.updateDetail(maNstGoalDetailDTO);
    }
}
