package enhance.kac.comm.revision.service.spring;

import common.bean.User;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.comm.revision.form.CommRevForm;
import dream.comm.revision.service.CommRevService;
import dream.comm.revision.service.spring.AbstractCommRevService;
import enhance.kac.comm.revision.dao.KacCommRevDAO;

/**
 * 개정,제정 서비스 
 * @author  hyosung
 * @version $Id: KacCommRevServiceImpl.java,v 1.0 2015/12/02 09:12:51 hyosung Exp $
 * @since   1.0
 * @spring.bean id="kaccommRevServiceTarget"
 * @spring.txbn id="kaccommRevService"
 * @spring.property name="kacCommRevDAO" ref="kacCommRevDAO"
 */
public class KacCommRevServiceImpl extends AbstractCommRevService
{
    /**
     * @spring.constructor-arg ref="commRevService"
     */
    public KacCommRevServiceImpl(CommRevService commRevService) {
        super(commRevService);
    }
    //추가 되는 DAO는 이 곳에서 처리해주면 된다.
    KacCommRevDAO kacCommRevDAO=null;
    public KacCommRevDAO getKacCommRevDAO()
    {
        return kacCommRevDAO;
    }
    public void setKacCommRevDAO(KacCommRevDAO kacCommRevDAO)
    {
        this.kacCommRevDAO = kacCommRevDAO;
    }

    //기본 find 
    @Override
    public CommRevForm findDetail(CommRevForm commRevForm, User user)
            throws Exception
    {
        //기본find
        CommRevForm resultForm= commRevService.findDetail(commRevForm, user);
        commRevForm.setCommRevCommonDTO(resultForm.getCommRevCommonDTO());
        return commRevForm;
    }

    @Override
    public int insertRegislate(CommRevForm commRevForm, User user) throws Exception
    {
        int result=0;
        //기본 Regislate
        result=commRevService.insertRegislate(commRevForm, user);
        if("ASSET".equals(commRevForm.getCommRevCommonDTO().getRevisionObjType()))
        {
            if("FQ".equals(commRevForm.getCommRevCommonDTO().getEqCtgTypeId()))
            {
                //ASSET일 때 제정Freq
                result+=kacCommRevDAO.insertFreq(commRevForm.getCommRevCommonDTO());
            }
            else if("BK".equals(commRevForm.getCommRevCommonDTO().getEqCtgTypeId()))
            {
                //ASSET일 때 제정Freq
                result+=kacCommRevDAO.insertBlock(commRevForm.getCommRevCommonDTO());
            }
        }
        return result;
    }

    @Override
    public int insertRevision(CommRevForm commRevForm, User user) throws Exception
    {
        //제개정을 위한 변수 셋팅
        String newSeq = commRevForm.getCommRevCommonDTO().getObjectId();
        String id = commRevForm.getCommRevCommonDTO().getOldObjectId();
        int result=0;
        //데코레이터 패턴으로 먼저 기본을 처리하고 나와서 ASSET일때 copy 
        result=commRevService.insertRevision(commRevForm, user);
        if("ASSET".equals(commRevForm.getCommRevCommonDTO().getRevisionObjType()))
        {
            result+=kacCommRevDAO.insertCopyEqFreq(newSeq, id, user);
            result+=kacCommRevDAO.insertCopyEqBlock(newSeq, id, user);
        }
        
        return result;
    }

    
    //밑에 4개는 CommRevAction에서 서비스 받을 때 request를 주지 않아서 이쪽으로 들어오지 않음.
    //공통으로 TAEQUIPMENT 쪽을 관리하는 부분들이라 따로 추가 시킬 것잉 없음.
    public int completeRegislate(CommRevForm commRevForm, User user) throws Exception
    {
        return commRevService.completeRegislate(commRevForm, user);
    }
    public int completeRevision(CommRevForm commRevForm, User user) throws Exception
    {
        return commRevService.completeRevision(commRevForm, user);
    }
    public String validRevNo(CommRevForm commRevForm, User user)
    {
       return commRevService.validRevNo(commRevForm, user);
    }
    public String validObjectNo(CommRevForm commRevForm, User user)
    {
       return commRevService.validObjectNo(commRevForm, user);
    }
	public String selectCustomObjectNo(CommRevForm commRevForm, User user) {
		CommRevCommonDTO commRevCommonDTO = commRevForm.getCommRevCommonDTO();
        
		return commRevCommonDTO.getObjectId();
	}
	@Override
	public String chedkPendSched(CommRevForm commRevForm, User user) {
		// TODO Auto-generated method stub
		return commRevService.chedkPendSched(commRevForm, user);
	}
}
