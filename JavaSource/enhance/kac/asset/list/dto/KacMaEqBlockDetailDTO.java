package enhance.kac.asset.list.dto;


import dream.asset.list.dto.MaEqMstrDetailDTO;

/**
 * 장애물 - 상세 DTO
 * @author  hyosung
 * @version $Id: KacMaEqBlockDetailDTO.java,v 1.0 hyosung Exp $
 * @since   1.0
 *
 */
public class KacMaEqBlockDetailDTO extends MaEqMstrDetailDTO
{
	
	
	/**상세위치 */
	private String eqLocDetail            ="";
	/** 장애물높이*/
	private String blockHeight          ="";
    /** 기초규격*/
	private String blockSpec            ="";
	/** 표지 및 조명*/
	private String flagLight          ="";
    public String getEqLocDetail()
    {
        return eqLocDetail;
    }
    public void setEqLocDetail(String eqLocDetail)
    {
        this.eqLocDetail = eqLocDetail;
    }
    public String getBlockHeight()
    {
        return blockHeight;
    }
    public void setBlockHeight(String blockHeight)
    {
        this.blockHeight = blockHeight;
    }
    public String getBlockSpec()
    {
        return blockSpec;
    }
    public void setBlockSpec(String blockSpec)
    {
        this.blockSpec = blockSpec;
    }
    public String getFlagLight()
    {
        return flagLight;
    }
    public void setFlagLight(String flagLight)
    {
        this.flagLight = flagLight;
    }
	
	
	

	
}
