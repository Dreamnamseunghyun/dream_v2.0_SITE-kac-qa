package dream.consult.comp.cdsys.service.spring;

import dream.consult.comp.cdsys.dao.MaCdSysCodeDetailDAO;
import dream.consult.comp.cdsys.dto.MaCdSysCodeDetailDTO;
import dream.consult.comp.cdsys.dto.MaCdSysCodeListDTO;
import dream.consult.comp.cdsys.dto.MaCdSysCommonDTO;
import dream.consult.comp.cdsys.service.MaCdSysCodeDetailService;

/**
 * 시스템코드 - 분류
 * @author kim2107
 * @version $Id: MaCdSysCodeDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maCdSysCodeDetailServiceTarget"
 * @spring.txbn id="maCdSysCodeDetailService"
 * @spring.property name="maCdSysCodeDetailDAO" ref="maCdSysCodeDetailDAO"
 */
public class MaCdSysCodeDetailServiceImpl implements MaCdSysCodeDetailService
{
    private MaCdSysCodeDetailDAO maCdSysCodeDetailDAO = null;
    
    public MaCdSysCodeDetailDAO getMaCdSysCodeDetailDAO() {
		return maCdSysCodeDetailDAO;
	}

	public void setMaCdSysCodeDetailDAO(MaCdSysCodeDetailDAO maCdSysCodeDetailDAO) {
		this.maCdSysCodeDetailDAO = maCdSysCodeDetailDAO;
	}

	public MaCdSysCodeDetailDTO findDetail(String cdSysMId, String cdSysDId, String lang)throws Exception
    {
        return maCdSysCodeDetailDAO.findDetail(cdSysMId, cdSysDId, lang);
    }
    
	public int updateDetail(MaCdSysCodeDetailDTO maCdSysCodeDetailDTO, MaCdSysCommonDTO maCdSysCommonDTO) throws Exception
    {        
        return maCdSysCodeDetailDAO.updateDetail(maCdSysCodeDetailDTO, maCdSysCommonDTO);
    }
	public int insertDetail(MaCdSysCodeDetailDTO maCdSysCodeDetailDTO, MaCdSysCommonDTO maCdSysCommonDTO) throws Exception
    {        
        return maCdSysCodeDetailDAO.insertDetail( maCdSysCodeDetailDTO, maCdSysCommonDTO);
    }
}
