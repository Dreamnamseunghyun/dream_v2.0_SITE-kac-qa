package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.form.MaEqMstrDetailForm;

/**
 * 설비마스터 - 상세 service
 * 
 * @author kim21017
 * @version $Id: MaEqMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface MaEqMstrDetailService
{    

	

    /**
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailForm
     * @param user
     * @return
     * @throws Exception
     */
    public MaEqMstrDetailForm findDetail(MaEqMstrDetailForm maEqMstrDetailForm,User user)throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqMstrDetailForm maEqMstrDetailForm, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqMstrDetailForm maEqMstrDetailForm, User loginUser) throws Exception;
    
    public List fileCopy(String objectId, String objectType);
    
    /**
     * Find Images For Image Slide
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param compNo
     * @return
     */
    public List findSlideImage(MaEqMstrCommonDTO maEqMstrCommonDTO, String compNo);

    /**
     * report
     * @author kim21017
     * @version $Id: MaEqMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List getReportView(MaEqMstrDetailDTO maEqMstrDetailDTO, User user);
    
	public int completeDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user);
	
    public String reloadDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception;
    
}
