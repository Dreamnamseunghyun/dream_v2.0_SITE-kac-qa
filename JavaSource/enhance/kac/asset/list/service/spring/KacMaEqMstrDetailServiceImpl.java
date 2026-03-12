package enhance.kac.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.form.MaEqMstrDetailForm;
import dream.asset.list.service.MaEqMstrDetailService;
import dream.asset.list.service.spring.AbstractMaEqMstrDetailService;
import enhance.kac.asset.list.dao.KacMaEqMstrDetailDAO;
import enhance.kac.asset.list.dto.KacMaEqBlockDetailDTO;
import enhance.kac.asset.list.dto.KacMaEqFreqDetailDTO;
import enhance.kac.asset.list.form.KacMaEqMstrDetailForm;


/**
 * @author  hyosung
 * @version $Id: KacMaEqFreqDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 hyosung Exp $
 * @since   1.0
 * @spring.bean id="kacmaEqMstrDetailServiceTarget"
 * @spring.txbn id="kacmaEqMstrDetailService"
 * @spring.property name="kacmaEqMstrDetailDAO" ref="kacmaEqMstrDetailDAO"
 */
public class KacMaEqMstrDetailServiceImpl extends AbstractMaEqMstrDetailService
{
    /**
     * @spring.constructor-arg ref="maEqMstrDetailService"
     */
    public KacMaEqMstrDetailServiceImpl(MaEqMstrDetailService maEqMstrDetailService) {
        super(maEqMstrDetailService);
    }
    
    /**KAC DAO */
    KacMaEqMstrDetailDAO kacmaEqMstrDetailDAO=null;

	public KacMaEqMstrDetailDAO getKacmaEqMstrDetailDAO() {
		return kacmaEqMstrDetailDAO;
	}
	public void setKacmaEqMstrDetailDAO(KacMaEqMstrDetailDAO kacmaEqMstrDetailDAO) {
		this.kacmaEqMstrDetailDAO = kacmaEqMstrDetailDAO;
	}
    @Override
    public KacMaEqMstrDetailForm findDetail(MaEqMstrDetailForm maEqMstrDetailForm,User user) throws Exception
    {
        
        KacMaEqMstrDetailForm rtnForm = (KacMaEqMstrDetailForm)maEqMstrDetailService.findDetail(maEqMstrDetailForm, user);
        
    	
        if("FQ".equals(maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId())&&maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId()!=null)
        {
            KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO = kacmaEqMstrDetailDAO.findFreqDetail(maEqMstrDetailForm.getMaEqMstrCommonDTO(), user);
            rtnForm.setKacMaEqFreqDetailDTO(kacMaEqFreqDetailDTO);
        }
        else if("BK".equals(maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId())&&maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId()!=null)
        {
            KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO=kacmaEqMstrDetailDAO.findBlockDetail(maEqMstrDetailForm.getMaEqMstrCommonDTO(), user);
            rtnForm.setKacMaEqBlockDetailDTO(kacMaEqBlockDetailDTO);
        }
    	
    	
        return rtnForm;
    }
    //Add on update
    @Override
    public int updateDetail(MaEqMstrDetailForm maEqMstrDetailForm,User user) throws Exception
    {
        int result=0;
        KacMaEqMstrDetailForm form = (KacMaEqMstrDetailForm)maEqMstrDetailForm;

        result += maEqMstrDetailService.updateDetail(maEqMstrDetailForm, user);
        
        if("FQ".equals(maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId())&&maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId()!=null)
        {
            KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO=form.getKacMaEqFreqDetailDTO();
            kacMaEqFreqDetailDTO.setEquipId(form.getMaEqMstrDetailDTO().getEquipId());
            result += kacmaEqMstrDetailDAO.updateFreqDetail(kacMaEqFreqDetailDTO, user);
        }
        else if("BK".equals(maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId())&&maEqMstrDetailForm.getMaEqMstrCommonDTO().getSelectedEqCtgTypeId()!=null)
        {
            KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO=form.getKacMaEqBlockDetailDTO();
            kacMaEqBlockDetailDTO.setEquipId(form.getMaEqMstrDetailDTO().getEquipId());
            result += kacmaEqMstrDetailDAO.updateBlockDetail(kacMaEqBlockDetailDTO, user);
        }
        
        return result;
    }

    
    
	public int insertDetail(MaEqMstrDetailForm maEqMstrDetailForm, User loginUser) throws Exception {
		// TODO Auto-generated method stub
		return maEqMstrDetailService.insertDetail(maEqMstrDetailForm, loginUser);
	}
	public List fileCopy(String objectId, String objectType) {
		// TODO Auto-generated method stub
		return maEqMstrDetailService.fileCopy(objectId, objectType);
	}
	public List findSlideImage(MaEqMstrCommonDTO maEqMstrCommonDTO, String compNo) {
		// TODO Auto-generated method stub
		return maEqMstrDetailService.findSlideImage(maEqMstrCommonDTO, compNo);
	}
	public List getReportView(MaEqMstrDetailDTO maEqMstrDetailDTO, User user) { 
		// TODO Auto-generated method stub
		return maEqMstrDetailService.getReportView(maEqMstrDetailDTO, user);
	}
	public int completeDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user) {
		// TODO Auto-generated method stub
		return maEqMstrDetailService.completeDetail(maEqMstrCommonDTO, maEqMstrDetailDTO, user);
	}
	@Override
	public String reloadDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception {
		return maEqMstrDetailService.reloadDetail(maEqMstrCommonDTO, user);
	}

}
