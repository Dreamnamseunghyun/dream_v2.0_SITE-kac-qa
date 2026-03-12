package enhance.kac.edu.trainrecord.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.trainrecord.dto.LovEduTrainRecordListDTO;

/**
 * LOV 개인자격증 및 근무이력 form
 * @author  hyosung
 * @version $Id: LovEduTrainRecordListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduTrainRecordListForm"
 */
public class LovEduTrainRecordListForm extends MaFinderAcForm
{    
    private LovEduTrainRecordListDTO lovEduTrainRecordListDTO=new LovEduTrainRecordListDTO();

    public LovEduTrainRecordListDTO getLovEduTrainRecordListDTO()
    {
        return lovEduTrainRecordListDTO;
    }

    public void setLovEduTrainRecordListDTO(LovEduTrainRecordListDTO lovEduTrainRecordListDTO)
    {
        this.lovEduTrainRecordListDTO = lovEduTrainRecordListDTO;
    }
}
