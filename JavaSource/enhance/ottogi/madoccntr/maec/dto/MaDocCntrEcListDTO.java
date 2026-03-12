package enhance.ottogi.madoccntr.maec.dto;

import common.bean.BaseDTO;

/**
 * 동종기계정보 List DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaDocCntrEcListDTO extends BaseDTO
{
    /** 자료 Id */
    private String docCntrId                = "";

    public String getDocCntrId()
    {
        return docCntrId;
    }

    public void setDocCntrId(String docCntrId)
    {
        this.docCntrId = docCntrId;
    }
   
    
}
