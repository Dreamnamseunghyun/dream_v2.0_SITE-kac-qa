package dream.work.pm.list.service;

import common.bean.User;
import dream.comm.revision.form.CommRevForm;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.dto.WorkPmListFinfoDetailDTO;
import dream.work.pm.list.form.MaPmMstrPointDetailForm;

/**
 * 검사항목 상세
 * @author  kim210117
 * @version $Id: MaPmMstrPointDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaPmMstrPointDetailService
{    
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param pmPointId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaPmMstrPointDetailDTO findDetail(String wkOrId, String pmPointId,User user)throws Exception;
    /**
     * detail update
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO) throws Exception;
	/**
	 * Find 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param pmId
	 * @param pmPointId
	 * @param user
	 * @return
	 */
	public WorkPmListFinfoDetailDTO findFinfoDetail(String pmId, String pmPointId, User user);
	/**
	 * Update
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param workPmListFinfoDetailDTO
	 * @param maPmMstrMstrCommonDTO
	 */
	public void updateFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO, User user);
	public void insertFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO, MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, User user);
	
	/**
	 * Validation Arith Calculate
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param workPmListFinfoDetailDTO
	 * @param maPmMstrMstrCommonDTO
	 */
	public String[][] validArith(MaPmMstrPointDetailForm maPmMstrPointDetailForm, User user);
}
