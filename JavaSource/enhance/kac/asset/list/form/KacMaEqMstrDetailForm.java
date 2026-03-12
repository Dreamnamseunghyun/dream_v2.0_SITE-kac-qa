package enhance.kac.asset.list.form;

import dream.asset.list.form.MaEqMstrDetailForm;
import enhance.kac.asset.list.dto.KacMaEqBlockDetailDTO;
import enhance.kac.asset.list.dto.KacMaEqFreqDetailDTO;

/**
 * 푸가공통설비- 상세 Form
 * @author  hyosung
 * @version $Id: KacMaEqFreqDetailForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="kacMaEqMstrDetailForm"
 */
public class KacMaEqMstrDetailForm extends MaEqMstrDetailForm
{
    /** 설비MSTR 상속받아서 기존DTO를 사용 */
    /** 무선설비 DTO*/
   private KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO = new  KacMaEqFreqDetailDTO();
   /** 장애물 DTO*/
   private KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO= new KacMaEqBlockDetailDTO();
    
   public KacMaEqFreqDetailDTO getKacMaEqFreqDetailDTO()
    {
        return kacMaEqFreqDetailDTO;
    }

    public void setKacMaEqFreqDetailDTO(KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO)
    {
        this.kacMaEqFreqDetailDTO = kacMaEqFreqDetailDTO;
    }

    public KacMaEqBlockDetailDTO getKacMaEqBlockDetailDTO()
    {
        return kacMaEqBlockDetailDTO;
    }

    public void setKacMaEqBlockDetailDTO(
            KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO)
    {
        this.kacMaEqBlockDetailDTO = kacMaEqBlockDetailDTO;
    }
   
   
    
    
	
}
