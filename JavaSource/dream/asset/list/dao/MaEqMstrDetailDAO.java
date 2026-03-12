package dream.asset.list.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqBuildMstrDetailDTO;
import dream.asset.list.dto.MaEqDeviceMstrDetailDTO;
import dream.asset.list.dto.MaEqMoldMstrDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.dto.MaEqNaviMstrDetailDTO;
import dream.asset.list.dto.MaEqToolMstrDetailDTO;

/**
 * 설비마스터 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaEqMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface MaEqMstrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param compNo
     * @return
     */
    public MaEqMstrDetailDTO findDetail(String equipId, User user);
    
    public MaEqMoldMstrDetailDTO findMoldDetail(String equipId, User user);
    public MaEqToolMstrDetailDTO findToolDetail(String equipId, User user);
    public MaEqBuildMstrDetailDTO findBuildDetail(String equipId, User user);
       
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertDetail(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    public int mergeMoldDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO, User user);
    public int mergeToolDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqToolMstrDetailDTO maEqToolMstrDetailDTO, User user);
    public int mergeBuildDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO, User user);
    
    /**
     * 설비변경이력 insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqHist(MaEqMstrDetailDTO maEqMstrDetailDTO);
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqAsmb(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    public int insertEqPart(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    public int updateEqAsmb(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    public int updateEqPart(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updateDetail(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int updatePmLst(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int updatePmEquip(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int updateWkor(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    /**
     * 예방점검 시행여부 N으로 변경
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updatePmActive(MaEqMstrDetailDTO maEqMstrDetailDTO);

    /**
     * 오늘날짜 이후 wo미발행 스케쥴 삭제
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int deletePmSched(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int deletePmInsSched(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int deletePmInsList(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int deletePmInsPoint(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int deletePmInsDSched(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int deletePmInsDList(MaEqMstrDetailDTO maEqMstrDetailDTO);
    public int deletePmInsDPoint(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportEquipDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, User user);
    
    /**
     * 리포트 설비부품
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPartDetail(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    /**
     * 리포트 수리 및 교체내역
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoRepDetail(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    /**
     * 리포트 주유현황
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoOilDetail(MaEqMstrDetailDTO maEqMstrDetailDTO);
    
    public List findReportWoImgDetail(String objectId, String objectType);
    public void SP_IF_UPD_TXEQUIPMENT(String equipId, User loginUser) throws Exception;
    
    public String findEqPlant(MaEqMstrDetailDTO maEqMstrDetailDTO);

	/**
	 * 자산부품목록
	 * @param maEqMstrCommonDTO
	 * @param user
	 * @return
	 */
	public MaEqDeviceMstrDetailDTO findDeviceDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user);

	public int mergeDeviceDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO,
			User loginUser);
	public int updateIsLastVersion(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user);
	public int updateRevisionHist(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user);
	public int updateBeforeIsLastVersion(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user);

	/**
	 * 항행시설설비
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param equipId
	 * @param user
	 * @return
	 */
	public MaEqNaviMstrDetailDTO findNaviDetail(String equipId, User user);

	/**
	 * 항행시설데이터 Merge
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maEqMstrDetailDTO
	 * @param maEqNaviMstrDetailDTO
	 * @param loginUser
	 */
	public void mergeNaviDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO,
			User loginUser);
	
	public String findEqLocLvl(MaEqMstrDetailDTO maEqMstrDetailDTO);	
	public int updateEqMngUser(MaEqMstrDetailDTO maEqMstrDetailDTO);
	public String reloadDetail(String equipId, User user);
}