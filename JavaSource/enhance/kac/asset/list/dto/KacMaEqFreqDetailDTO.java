package enhance.kac.asset.list.dto;


import common.util.CommonUtil;
import dream.asset.list.dto.MaEqMstrDetailDTO;

/**
 * 무선설비DTO - 상세 DTO
 * @author  hyosung
 * @version $Id: KacMaEqFreqDetailDTO.java,v 1.0 hyosung Exp $
 * @since   1.0
 *
 */
public class KacMaEqFreqDetailDTO extends MaEqMstrDetailDTO
{
	
	
	/**무선국허가번호 */
	private String permitNo            ="";
	/** 허가일자*/
	private String permitDate          ="";
    /** 무선국형식*/
	private String freqForm            ="";
	/** 안테나형식*/
	private String antenaForm          ="";
	/** 주파수*/
	private String frequence           ="";
	/** 출력(W)*/
	private String outPut              ="";
	/** 무선국종Id */
	private String freqType            ="";
	/** 무선국종 */
	private String freqTypeDesc        ="";
	/** 호출부호*/
	private String callSign            ="";
	/** 연번*/
	private String yearNo              ="";
	/** 좌표(E)*/
	private String latitude            ="";
	/** 좌표(N)*/
	private String longigude           ="";
	/** 거리(TH)*/
	private String distanceTh          ="";
	/** 거리(CL)*/
	private String distanceCl           ="";
	
	public String getPermitNo()
    {
        return permitNo;
    }

    public void setPermitNo(String permitNo)
    {
        this.permitNo = permitNo;
    }

    public String getPermitDate()
    {
        return permitDate;
    }

    public void setPermitDate(String permitDate)
    {
        this.permitDate = CommonUtil.convertDate(permitDate);
    }

    public String getFreqForm()
    {
        return freqForm;
    }

    public void setFreqForm(String freqForm)
    {
        this.freqForm = freqForm;
    }

    public String getAntenaForm()
    {
        return antenaForm;
    }

    public void setAntenaForm(String antenaForm)
    {
        this.antenaForm = antenaForm;
    }

    public String getFrequence()
    {
        return frequence;
    }

    public void setFrequence(String frequence)
    {
        this.frequence = frequence;
    }

    public String getOutPut()
    {
        return outPut;
    }

    public void setOutPut(String outPut)
    {
        this.outPut = outPut;
    }

    public String getFreqType()
    {
        return freqType;
    }

    public void setFreqType(String freqType)
    {
        this.freqType = freqType;
    }
    
    

    public String getFreqTypeDesc()
    {
        return freqTypeDesc;
    }

    public void setFreqTypeDesc(String freqTypeDesc)
    {
        this.freqTypeDesc = freqTypeDesc;
    }

    public String getCallSign()
    {
        return callSign;
    }

    public void setCallSign(String callSign)
    {
        this.callSign = callSign;
    }

    public String getYearNo()
    {
        return yearNo;
    }

    public void setYearNo(String yearNo)
    {
        this.yearNo = yearNo;
    }

    public String getLatitude()
    {
        return latitude;
    }

    public void setLatitude(String latitude)
    {
        this.latitude = latitude;
    }

    public String getLongigude()
    {
        return longigude;
    }

    public void setLongigude(String longigude)
    {
        this.longigude = longigude;
    }

    public String getDistanceTh()
    {
        return distanceTh;
    }

    public void setDistanceTh(String distanceTh)
    {
        this.distanceTh = distanceTh;
    }

    public String getDistanceCl()
    {
        return distanceCl;
    }

    public void setDistanceCl(String distanceCl)
    {
        this.distanceCl = distanceCl;
    }


	
}
