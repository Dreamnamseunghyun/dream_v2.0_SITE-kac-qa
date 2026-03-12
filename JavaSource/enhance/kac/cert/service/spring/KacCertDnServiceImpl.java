package enhance.kac.cert.service.spring;

import java.util.List;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.cert.dao.KacCertDnDAO;
import enhance.kac.cert.dto.KacCertDnDTO;
import enhance.kac.cert.service.KacCertDnService;


/**
 * 자격인증훈련고시  serviceimpl
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacCertDnServiceTarget"
 * @spring.txbn id="kacCertDnService"
 * @spring.property name="kacCertDnDAO" ref="kacCertDnDAO"
 */
public class KacCertDnServiceImpl implements KacCertDnService
{
    private KacCertDnDAO kacCertDnDAO = null;

    public KacCertDnDAO getKacCertDnDAO() {
		return kacCertDnDAO;
	}

	public void setKacCertDnDAO(KacCertDnDAO kacCertDnDAO) {
		this.kacCertDnDAO = kacCertDnDAO;
	}
	
	public List findList(KacCertDnDTO kacCertDnDTO, User user)
    {      
        return kacCertDnDAO.findList(kacCertDnDTO, user);
    }

	public String findTotalCount(KacCertDnDTO kacCertDnDTO, User user) throws Exception 
	{
		return kacCertDnDAO.findTotalCount(kacCertDnDTO, user);
	}

    public int deleteList( String[] deleteRows, User user) throws Exception
	{
	    int result = 0;
	    
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + kacCertDnDAO.deleteList(id, user);
            }
        return result;
    }
    
    public int insertDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception
    {
        return kacCertDnDAO.insertDetail(kacCertDnDTO, user);
    }
    
    public int updateDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception
    {
        return kacCertDnDAO.updateDetail(kacCertDnDTO, user);
    }

	@Override
	public KacCertDnDTO findDetail(KacCertDnDTO kacCertDnDTO, User user) {
		return (KacCertDnDTO)CommonUtil.makeDetailFromList(kacCertDnDAO.findList(kacCertDnDTO, user), kacCertDnDTO);
	}

    @Override
    public String valCheck(KacCertDnDTO kacCertDnDTO, User user) throws Exception
    {
        String rtnMsg = "-1";
        String cnt = "0";
        
        KacCertDnDTO checkDTO = new KacCertDnDTO();

        checkDTO.setFilterCertDnNo(kacCertDnDTO.getCertDnNo());
        List rsltList = kacCertDnDAO.findList(checkDTO, user);        
        KacCertDnDTO rsltDTO = (KacCertDnDTO) CommonUtil.makeDetailFromList(rsltList, new KacCertDnDTO());        
        cnt = Integer.toString(rsltList.size());
        
        // 고지번호 중복 불가
        // key_id 가 다르면서 동일한 no의 갯수가 0이 아니면 중복
        if(!kacCertDnDTO.getCertDnId().equals(rsltDTO.getCertDnId()) && !"0".equals(cnt) )
            rtnMsg = "고지번호가 중복되었습니다.";
        
        /*
         * 개정일자: 데이타 중에서 만료일자보다 작거나 같을 수 없음.
         */
        checkDTO = new KacCertDnDTO();
        checkDTO.setExpireDate(CommonUtil.getRowDateToNum(kacCertDnDTO.getRevisionDate()));
        List revDateCheckList = kacCertDnDAO.findList(checkDTO, user);
        KacCertDnDTO revDateCheckDTO = (KacCertDnDTO) CommonUtil.makeDetailFromList(revDateCheckList, new KacCertDnDTO());
        String revDateCheckCnt = Integer.toString(revDateCheckList.size());
        
        if(!kacCertDnDTO.getCertDnId().equals(revDateCheckDTO.getCertDnId()) && !"0".equals(revDateCheckCnt) )
            rtnMsg = "개정일자는 등록되어있는 만료일자보다 작거나 같을 수 없습니다.";
        
        /*
         * 만료일자: 이후 데이타 중에서 개정일자보다 크거나 같을 수 없음.
         */
        checkDTO = new KacCertDnDTO();
        checkDTO.setRevisionDate(CommonUtil.getRowDateToNum(kacCertDnDTO.getExpireDate()));
        List expDateCheckList = kacCertDnDAO.findList(checkDTO, user);
        KacCertDnDTO expDateCheckDTO = (KacCertDnDTO) CommonUtil.makeDetailFromList(expDateCheckList, new KacCertDnDTO());
        String expDateCheckCnt = Integer.toString(expDateCheckList.size());
        
        if(!kacCertDnDTO.getCertDnId().equals(expDateCheckDTO.getCertDnId()) && !"0".equals(expDateCheckCnt) )
            rtnMsg = "만료일자는 등록되어있는 개정일자보다 크거나 같을 수 없습니다.";
        
        return rtnMsg;
    }
}