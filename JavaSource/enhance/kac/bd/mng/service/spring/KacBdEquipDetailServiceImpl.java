package enhance.kac.bd.mng.service.spring;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.bd.mng.dao.KacBdEquipDetailDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;
import enhance.kac.bd.mng.dto.KacBdEquipDetailDTO;
import enhance.kac.bd.mng.service.KacBdEquipDetailService;

/**
 * 예방설비
 * @author kim21017
 * @version $Id: KacBdEquipDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="kacBdEquipDetailServiceTarget"
 * @spring.txbn id="kacBdEquipDetailService"
 * @spring.property name="kacBdEquipDetailDAO" ref="kacBdEquipDetailDAO"
 */
public class KacBdEquipDetailServiceImpl implements KacBdEquipDetailService
{
    private KacBdEquipDetailDAO kacBdEquipDetailDAO = null;
    
    public KacBdEquipDetailDAO getKacBdEquipDetailDAO() {
		return kacBdEquipDetailDAO;
	}

	public void setKacBdEquipDetailDAO(KacBdEquipDetailDAO kacBdEquipDetailDAO) {
		this.kacBdEquipDetailDAO = kacBdEquipDetailDAO;
	}

	public KacBdEquipDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, KacBdDetailDTO kacBdDetailDTO, User loginUser)throws Exception
    {
		if (CommonUtil.isNullCheck(kacBdCommonDTO.getBdlstId()))
		{
			kacBdCommonDTO.setBdlstId(kacBdDetailDTO.getBdlstId());
		}
        return kacBdEquipDetailDAO.findDetail(kacBdCommonDTO, loginUser);
    }
    
	public int updateDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO, KacBdDetailDTO kacBdDetailDTO) throws Exception
    {      
		if (CommonUtil.isNullCheck(kacBdCommonDTO.getBdlstId()))
		{
			kacBdCommonDTO.setBdlstId(kacBdDetailDTO.getBdlstId());
		}
        return kacBdEquipDetailDAO.updateDetail(kacBdEquipDetailDTO, kacBdCommonDTO);
    }
	public int insertDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO, KacBdDetailDTO kacBdDetailDTO) throws Exception
    {   
		if (CommonUtil.isNullCheck(kacBdCommonDTO.getBdlstId()))
		{
			kacBdCommonDTO.setBdlstId(kacBdDetailDTO.getBdlstId());
		}
        return kacBdEquipDetailDAO.insertDetail( kacBdEquipDetailDTO, kacBdCommonDTO);
    }
}
